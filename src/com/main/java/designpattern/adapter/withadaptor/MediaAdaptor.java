package com.main.java.designpattern.adapter.withadaptor;

public class MediaAdaptor implements MediaPlayer {

	private VideoPlayer videoPlayer;

	public MediaAdaptor(VideoPlayer videoPlayer) {
		this.videoPlayer = videoPlayer;

	}

	@Override
	public void play(String fileName) {
		videoPlayer.play(fileName);

	}

}
