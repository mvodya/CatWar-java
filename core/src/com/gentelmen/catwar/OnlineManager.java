package com.gentelmen.catwar;

import com.badlogic.gdx.Application;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Net;
import com.badlogic.gdx.net.HttpRequestBuilder;

public class OnlineManager {
    private static String sessionKey;
    private static boolean onlineStatus = false;

    // Регистрация и получение сессии
    public static void registerSession() {
        // Если Online режим выключен
        if (!GameConfig.onlineMode) {
            onlineStatus = false;
            return;
        }

        // Создаем запрос
        HttpRequestBuilder requestBuilder = new HttpRequestBuilder();
        int platform = Gdx.app.getType() == Application.ApplicationType.Desktop ? 1 : 0;
        // Генерируем запрос
        String query = "query=sessionreg&version="+ GameConfig.gameVersion +"&commit="+ GameConfig.gameGitInfo +"&platform=" + platform + "";
        Net.HttpRequest httpRequest = requestBuilder.newRequest().method(Net.HttpMethods.GET).url(GameConfig.onlineServiceURL).content(query).timeout(4000).build();
        // Обработчик запроса
        Net.HttpResponseListener listener = new Net.HttpResponseListener() {
            @Override
            public void handleHttpResponse(Net.HttpResponse httpResponse) {
                sessionKey = httpResponse.getResultAsString();
                // В результате должен быть ключ сессии
                if (!sessionKey.equals("fail")) {
                    // Успешно
                    Gdx.app.log("ONLINE", "Session: [" + sessionKey + "]");
                    onlineStatus = true;
                } else {
                    // Увы, не успешно
                    Gdx.app.log("ONLINE", "Session register failed by service.");
                }
            }

            @Override
            public void failed(Throwable t) {
                Gdx.app.log("ONLINE", "Session register failed. " + t.getMessage());
            }

            @Override
            public void cancelled() {
                Gdx.app.log("ONLINE", "Session register cancelled.");
            }
        };

        // Делаем запрос
        Gdx.net.sendHttpRequest(httpRequest, listener);
    }

    // Регистрация рекорда
    public static void registerRecord(String name, int score, int cat_kills, int triship_kills, int time, int difficult, int shots) {
        // Если Online режим выключен
        if (!GameConfig.onlineMode) {
            onlineStatus = false;
            return;
        }

        // Создаем запрос
        HttpRequestBuilder requestBuilder = new HttpRequestBuilder();
        // Генерируем запрос
        String query = "query=recordreg&name=" + name + "&session=" + sessionKey + "&score=" + score + "&cat_kills="+ cat_kills + "&triship_kills=" + triship_kills + "&time=" + time + "&difficult=" + difficult + "&shots=" + shots;
        String sum = score + name + sessionKey + score + cat_kills + triship_kills + sessionKey + time + difficult + shots + time;
        Gdx.app.log("TEST", hashing(sum));
        Net.HttpRequest httpRequest = requestBuilder.newRequest().method(Net.HttpMethods.GET).url(GameConfig.onlineServiceURL).content(query).timeout(4000).build();
        // Обработчик запроса
        Net.HttpResponseListener listener = new Net.HttpResponseListener() {
            @Override
            public void handleHttpResponse(Net.HttpResponse httpResponse) { Gdx.app.log("ONLINE", "Sent record to online service"); }

            @Override
            public void failed(Throwable t) { Gdx.app.log("ONLINE", "Sent record to online service failed. " + t.getMessage()); }

            @Override
            public void cancelled() {
                Gdx.app.log("ONLINE", "Sent record to online cancelled");
            }
        };

        // Делаем запрос
        Gdx.net.sendHttpRequest(httpRequest, listener);
    }

    // Получение ключа сессии
    public static String getSessionKey() {
        if (onlineStatus)
            return sessionKey;
        else
            return "offline";
    }

    public static String hashing(String text) {
        return new StringBuilder(MD5(text)).reverse().toString();
    }

    public static String MD5(String md5) {
        try {
            java.security.MessageDigest md = java.security.MessageDigest.getInstance("MD5");
            byte[] array = md.digest(md5.getBytes());
            StringBuffer sb = new StringBuffer();
            for (int i = 0; i < array.length; ++i) {
                sb.append(Integer.toHexString((array[i] & 0xFF) | 0x100).substring(1,3));
            }
            return sb.toString();
        } catch (java.security.NoSuchAlgorithmException e) {
        }
        return null;
    }

    // Проверка статуса online
    public static boolean getOnlineStatus() {
        return onlineStatus;
    }
}
