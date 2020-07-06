package com.gentelmen.catwar;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.audio.Music;
import com.badlogic.gdx.audio.Sound;
import com.badlogic.gdx.math.Vector3;

public class SoundManager {

    // Звуки и музыка
    public Sound sound_fire;
    public Sound sound_enemy_fire;
    public Sound sound_cat_fire;
    public Sound sound_boot;
    public Sound sound_gameover;
    public Music sound_menu0;
    public Music sound_menu1;
    public Music sound_menu2;
    public Music anthem;
    // Настройки звуков
    public float volume, pitch, pan;
    boolean[] music_play = new boolean[3];
    int id_stop = -1;

    // Список зацикливания для главного меню
    Music.OnCompletionListener mainmenu_list = new Music.OnCompletionListener() {
        @Override
        public void onCompletion(Music music) {
            sound_menu1.play();
            sound_menu1.setOnCompletionListener(new Music.OnCompletionListener() {
                @Override
                public void onCompletion(Music music) {
                    sound_menu2.play();
                    sound_menu2.setOnCompletionListener(new Music.OnCompletionListener() {
                        @Override
                        public void onCompletion(Music music) {
                            sound_menu0.play();
                            sound_menu0.setOnCompletionListener(mainmenu_list);
                        }
                    });
                }
            });
        }
    };

    // Подгрузка файлов
    public SoundManager(){
        sound_fire = Gdx.audio.newSound(Gdx.files.internal("sounds/blaster.mp3"));
        sound_enemy_fire = Gdx.audio.newSound(Gdx.files.internal("sounds/enemy_blaster.mp3"));
        sound_cat_fire = Gdx.audio.newSound(Gdx.files.internal("sounds/cat_blaster.mp3"));
        sound_boot = Gdx.audio.newSound(Gdx.files.internal("sounds/ps1_logo.mp3"));
        sound_gameover = Gdx.audio.newSound(Gdx.files.internal("sounds/gameover.mp3"));
        sound_menu0 = Gdx.audio.newMusic(Gdx.files.internal("sounds/mainmenu0.mp3"));
        sound_menu1 = Gdx.audio.newMusic(Gdx.files.internal("sounds/mainmenu1.mp3"));
        sound_menu2 = Gdx.audio.newMusic(Gdx.files.internal("sounds/mainmenu2.mp3"));
        anthem = Gdx.audio.newMusic(Gdx.files.internal("sounds/anthem.mp3"));
    }

    public enum Sounds {
        SFX_FIRE(CatWarGame.gameScreen.soundManager.sound_fire),
        BOOT(CatWarGame.gameScreen.soundManager.sound_boot),
        SFX_ENEMY_FIRE(CatWarGame.gameScreen.soundManager.sound_enemy_fire),
        SFX_CAT_FIRE(CatWarGame.gameScreen.soundManager.sound_cat_fire);
        Sounds(Sound sound) {
            this.sound = sound;
        }
        private Sound sound;
        public Sound getSound() {
            return sound;
        }
        public static String getClassName() {
            return Sounds.class.getName();
        }
    }

    public enum Musics {
        MAIN_MUSIC0(CatWarGame.gameScreen.soundManager.sound_menu0), MAIN_MUSIC1(CatWarGame.gameScreen.soundManager.sound_menu1), MAIN_MUSIC2(CatWarGame.gameScreen.soundManager.sound_menu2);
        Musics(Music music) {
            this.music = music;
        }
        private Music music;
        public Music getMusic() {
            return music;
        }
        public static String getClassName() {
            return Musics.class.getName();
        }
    }

    public void Play(Sounds sounds){
        sounds.getSound().play(0.2f, 0.8f, 0.2f);
    }

    // id возвращается, для того чтобы можно было восстановить звук по id(работает только с Sound)
    public long Play(Sounds sounds, float volume, float pitch, float pan){
        long id;
        id = sounds.getSound().play(volume, pitch, pan);
        return id;
    }

    public long Play(Sounds sounds, Vector3 position){
        long id;
        pitch = 1f;
        pan = 0.8f;
        volume = 0.015f;
        // Расчет громкости звука в зависимости от расстояния
        float distance = (float)Math.sqrt(Math.pow(CatWarGame.gameScreen.player.getPosition().x - position.x, 2) +
                Math.pow(CatWarGame.gameScreen.player.getPosition().y - position.y, 2) +
                Math.pow(CatWarGame.gameScreen.player.getPosition().z - position.z, 2));
        volume -= distance/10000;
        if (volume > 0.2) volume = 0.1f;
        if (volume <= 0) volume = 0;
        id = sounds.getSound().play(volume, pitch, pan);
        return 1;
    }

    // Музыка в главном меню
    public void PlayMainMenu(){
        for (int i = 0; i < Musics.values().length; i++){
            if (Musics.values()[i].music.isPlaying()) return;
        }
        if (id_stop != -1){
            Musics.values()[id_stop].music.play();
            return;
        }
        int random_play = (int)(Math.random() * (Musics.values().length));
        sound_menu0.setVolume(0.1f);
        sound_menu1.setVolume(0.1f);
        sound_menu2.setVolume(0.1f);
        Musics.values()[random_play].music.play();
        Musics.values()[random_play].music.setOnCompletionListener(mainmenu_list);
    }

    // Удаление всей фоновой музыки
    public void DeleteMenuMusics(){
        sound_menu0.dispose();
        sound_menu1.dispose();
        sound_menu2.dispose();
    }

    // Узнать какой файл проигрывется
    public void WhatsPlaying(){
        music_play[0] = sound_menu0.isPlaying();
        music_play[1] = sound_menu1.isPlaying();
        music_play[2] = sound_menu2.isPlaying();
    }

    public void StopMenuMusics(){
        WhatsPlaying();
        for (int i = 0; i < Musics.values().length; i++){
            if (music_play[i]) {
                Musics.values()[i].music.stop();
                id_stop = i;
            }
        }
    }

    public void PlayAnthem() {
        anthem.play();
    }
}
