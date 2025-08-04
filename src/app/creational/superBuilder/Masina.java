package app.creational.superBuilder;


public class Masina {
    private final String marca;
    private final String model;
    private final int numarLocuri;
    private final boolean merge;

    private Masina(Builder builder) {
        this.marca = builder.marca;
        this.model = builder.model;
        this.numarLocuri = builder.numarLocuri;
        this.merge = builder.merge;
    }

    public String getMarca() { return marca; }
    public String getModel() { return model; }
    public int getNumarLocuri() { return numarLocuri; }
    public boolean isMerge() { return merge; }

    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {
        private String marca;
        private String model;
        private int numarLocuri;
        private boolean merge;

        public Builder marca(String marca) { this.marca = marca; return this; }
        public Builder model(String model) { this.model = model; return this; }
        public Builder numarLocuri(int numarLocuri) { this.numarLocuri = numarLocuri; return this; }
        public Builder merge(boolean merge) { this.merge = merge; return this; }

        public Masina build() {
            return new Masina(this);
        }
    }
}
