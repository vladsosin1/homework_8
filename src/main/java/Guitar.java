public class Guitar implements Playable {

    public void play(Instrument.StringCount stringCount) {
        System.out.println("Гитара играет аккорды, использует " +
                stringCount.getCount() + " струн");
    }
}