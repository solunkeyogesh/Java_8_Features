package com.main.basic.oops.solid.lsp.badpractise;

class Bird {
	public void fly() {
		System.out.println("Bird is flying");
	}
}

class Sparrow extends Bird {
	@Override
	public void fly() {
		System.out.println("Sparrow flies high");
	}
}

class Ostrich extends Bird {
	@Override
	public void fly() {
		throw new UnsupportedOperationException("Ostrich can't fly");
	}
}
