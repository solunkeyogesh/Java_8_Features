package com.main.java.designpattern.adapter.withadaptor;

public class VideoPlayer implements MediaPlayer {

	@Override
	public void play(String fileName) {
		System.out.println("Playing Video " + fileName);

	}

}
