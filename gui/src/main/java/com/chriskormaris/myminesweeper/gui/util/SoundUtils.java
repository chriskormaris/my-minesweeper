package com.chriskormaris.myminesweeper.gui.util;

// import java.io.File;

import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;

import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import java.net.URL;


@RequiredArgsConstructor(access = AccessLevel.PRIVATE)
public class SoundUtils {

	public static synchronized void playSound(final String path) {
		try {
			URL defaultSound = SoundUtils.class.getResource("/sounds/" + path);

			// File soundFile = new File(defaultSound.toURI());
			// System.out.println("soundFile: " + soundFile);  // check the URL!

			AudioInputStream audioInputStream = AudioSystem.getAudioInputStream(defaultSound);
			Clip clip = AudioSystem.getClip();
			clip.open(audioInputStream);
			clip.start();
		} catch (Exception ex) {
            System.err.println("There was an error using sounds. Please disable sounds from settings.");
		}
	}

}
