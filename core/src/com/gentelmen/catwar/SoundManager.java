package com.gentelmen.catwar;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.assets.loaders.SoundLoader;
import com.badlogic.gdx.audio.Music;
import com.badlogic.gdx.audio.Sound;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Vector3;

public class SoundManager {
    Sound sound;
    public Sound sound_fire;
    public Music sound_menu0;
    public Music sound_menu1;
    public Music sound_menu2;
    public Music anthem;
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

    public enum Sounds{
        SFX_FIRE, SOUND_MENU0, SOUND_MENU1, SOUND_MENU2;
    }


    public void Play(long id, float volume, Vector3 position){

    }

    public long Play(Sound sound, Vector3 position, Vector3 player_position){
        long id;
        float pitch, pan, volume;
        float distance = (float)Math.sqrt(Math.pow(player_position.x - position.x, 2) +
                Math.pow(player_position.y - position.y, 2) +
                Math.pow(player_position.z - position.z, 2));
        // Какая-нибудь формула расчета volume, pitch и pan из distance
        //id = sound.play(volume, pitch, pan);
        return 1;
    }

    public void PlayMainMenu(){
        sound_menu0.setVolume(0.1f);
        sound_menu1.setVolume(0.1f);
        sound_menu1.setVolume(0.1f);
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
