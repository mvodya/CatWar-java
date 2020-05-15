package com.gentelmen.catwar;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.assets.loaders.SoundLoader;
import com.badlogic.gdx.audio.Music;
import com.badlogic.gdx.audio.Sound;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Vector3;

public class SoundManager {
    public Sound sound_fire;
    public Music sound_menu0;
    public Music sound_menu1;
    public Music sound_menu2;
    public Music anthem;
    public float volume, pitch, pan;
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

    public SoundManager(){
        sound_fire = Gdx.audio.newSound(Gdx.files.internal("sounds/blaster.mp3"));
        sound_menu0 = Gdx.audio.newMusic(Gdx.files.internal("sounds/mainmenu0.mp3"));
        sound_menu1 = Gdx.audio.newMusic(Gdx.files.internal("sounds/mainmenu1.mp3"));
        sound_menu2 = Gdx.audio.newMusic(Gdx.files.internal("sounds/mainmenu2.mp3"));
        anthem = Gdx.audio.newMusic(Gdx.files.internal("sounds/anthem.mp3"));
    }

    public enum Sounds {
        SFX_FIRE(CatWarGame.gameScreen.soundManager.sound_fire);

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

    public void Play(Sounds sounds, float volume, float pitch, float pan){
        sounds.getSound().play(volume, pitch, pan);
    }

    public void Play(Sounds sounds, Vector3 position){
        float distance = (float)Math.sqrt(Math.pow(CatWarGame.gameScreen.player.getPosition().x - position.x, 2) +
                Math.pow(CatWarGame.gameScreen.player.getPosition().y - position.y, 2) +
                Math.pow(CatWarGame.gameScreen.player.getPosition().z - position.z, 2));
        // Какая-нибудь формула расчета volume, pitch и pan из distance
        volume-= distance/2;
        sounds.getSound().play(volume, 0.8f, 0.2f);
    }

    public long Play(Sound sound, Vector3 position){
        long id;
        pitch = 1f;
        pan = 1f;
        volume = 1f;
        float distance = (float)Math.sqrt(Math.pow(CatWarGame.gameScreen.player.getPosition().x - position.x, 2) +
                Math.pow(CatWarGame.gameScreen.player.getPosition().y - position.y, 2) +
                Math.pow(CatWarGame.gameScreen.player.getPosition().z - position.z, 2));
        // Какая-нибудь формула расчета volume, pitch и pan из distance
        volume-= distance/2;
        //id = sound.play(volume, pitch, pan);
        return 1;
    }

    public void PlayMainMenu(){
        sound_menu0.setVolume(0.1f);
        sound_menu1.setVolume(0.1f);
        sound_menu2.setVolume(0.1f);
        sound_menu0.play();
        sound_menu0.setOnCompletionListener(mainmenu_list);
    }

    public void StopMenuMusics(){
        sound_menu0.dispose();
        sound_menu1.dispose();
        sound_menu2.dispose();
    }

    public void PlayAnthem() {
        anthem.play();
    }
}
