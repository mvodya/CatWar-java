package com.gentelmen.catwar;

import com.badlogic.gdx.Application;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Net;
import com.badlogic.gdx.net.HttpRequestBuilder;

public class OnlineManager {
    private static String sessionKey;
    private static boolean onlineStatus = false;
    private static boolean loadComplete = false;

    // Регистрация и получение сессии
    public static void registerSession() {
        // Начало регистрации сессии
        loadComplete = false;

        // Если Online режим выключен
        if (!GameConfig.onlineMode) {
            onlineStatus = false;
            loadComplete = true;
            return;
        }

        // Создаем запрос
        HttpRequestBuilder requestBuilder = new HttpRequestBuilder();
        int platform = Gdx.app.getType() == Application.ApplicationType.Desktop ? 1 : 0;
        // Генерируем запрос
        String query = "query=sessionreg&version="+ GameConfig.gameVersion +"&commit="+ GameConfig.gameGitInfo +"&platform=" + platform + "";
        Net.HttpRequest httpRequest = requestBuilder.newRequest().method(Net.HttpMethods.GET).url(GameConfig.onlineServiceURL).content(query).build();
        // Делаем запрос
        Gdx.net.sendHttpRequest(httpRequest, new Net.HttpResponseListener() {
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
                loadComplete = true;
            }

            @Override
            public void failed(Throwable t) {
                Gdx.app.log("ONLINE", "Session register failed. " + t.getMessage());
                loadComplete = true;
            }

            @Override
            public void cancelled() {
                Gdx.app.log("ONLINE", "Session register cancelled.");
                loadComplete = true;
            }
        });
    }

    // Получение ключа сессии
    public static String getSessionKey() {
        if (onlineStatus)
            return sessionKey;
        else
            return "offline";
    }

    // Проверка статуса online
    public static boolean getOnlineStatus() {
        return onlineStatus;
    }

    // Проверка состояния готовности регистрации сессии
    public static boolean isLoadComplete() { return loadComplete; }
}
