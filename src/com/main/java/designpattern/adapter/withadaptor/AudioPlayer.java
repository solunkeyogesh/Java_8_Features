package com.main.java.designpattern.adapter.withadaptor;

public class AudioPlayer implements MediaPlayer {
	@Override
	public void play(String fileName) {

		if (fileName.equalsIgnoreCase(".mp3")) {
			System.out.println("Playing MP3 file: " + fileName);
		}
		if (fileName.equalsIgnoreCase(".mp4")) {
			MediaPlayer video = new MediaAdaptor(new VideoPlayer());
			video.play(fileName);
		}

	}

}