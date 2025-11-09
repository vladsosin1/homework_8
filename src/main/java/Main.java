public class Main {
    public static void main(String[] args) {

        Playable guitar = new Guitar();
        Playable piano = new Piano();

        guitar.play(Instrument.StringCount.GUITAR_STRINGS);

        piano.play(Instrument.StringCount.PIANO_STRINGS);

    }
}