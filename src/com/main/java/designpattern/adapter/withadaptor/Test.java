package com.main.java.designpattern.adapter.withadaptor;

public class Test {
	public static void main(String[] args) {

		MediaPlayer player = new AudioPlayer();
		player.play(".mp3");
		player.play(".mp4");

	}

}
