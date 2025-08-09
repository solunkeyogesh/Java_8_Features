package com.main.java.designpattern.adapter.legacy;

public class AudioPlayer implements MediaPlayer {
	@Override
	public void play(String fileName) {
		System.out.println("Playing MP3 file: " + fileName);
	}

	public static void main(String[] args) {
		AudioPlayer audio = new AudioPlayer();
		audio.play("ABC");
	}
}