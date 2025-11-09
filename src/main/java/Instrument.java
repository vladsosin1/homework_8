public class Instrument {

    public enum StringCount {
        GUITAR_STRINGS(7),      // Гитара
        PIANO_STRINGS(230);     // Пианино

        private final int count;
        StringCount(int count) {
            this.count = count;
        }

        public int getCount() {
            return count;
        }
    }
}
