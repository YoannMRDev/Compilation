    public class Symbole {
        private String type;  // "entier" ou "booleen"

        public Symbole(String type) {
            this.type = type;
        }

        public String getType() {
            return type;
        }

        @Override
        public String toString() {
            return type;  // pour générer le code source
        }
    }