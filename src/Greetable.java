
public interface Greetable {

	void greed();
}

class EnglishGreeter implements Greetable {
	
	@Override
	public void greed() {
		System.out.println("Hello!");
	}

}

class JapaneseGreeter implements Greetable {

	@Override
	public void greed() {
		System.out.println("こんにちは！");
	}

}