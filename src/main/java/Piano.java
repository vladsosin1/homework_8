public class Piano implements Playable {

    public void play(Instrument.StringCount stringCount) {
        System.out.println("Пианино играет мелодию, использует " +
                stringCount.getCount() + " струн");
    }
}

