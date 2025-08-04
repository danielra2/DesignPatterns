//package app.creational.builder;
//
//public class Masina {
//    private String marca;
//    private String model;
//    private int numarLocuri;
//    private boolean merge;
//
//    private  Masina(Builder builder){
//        this.marca=builder.marca;
//        this.model= builder.model;
//        this.numarLocuri= builder.numarLocuri;
//        this.merge= builder.merge;
//    }
//
//    public static class  Builder{
//        private String marca;
//        private String model;
//        private int numarLocuri;
//        private boolean merge;
//
//        public Builder marca(String marca){
//            this.marca=marca;
//            return this;
//        }
//        public Builder model(String model){
//            this.model=model;
//            return this;
//        }
//        public Builder NumarLocuri(int numarLocuri){
//            this.numarLocuri=numarLocuri;
//            return this;
//        }
//        public Builder merge(boolean merge){
//            this.merge=merge;
//            return this;
//        }
//
//        public Masina builder(){
//            return  new Masina(this);
//        }
//    }
//    public String toString(){
//        return "Marca "+marca+" Model:"+model+ " Numar locuri "+numarLocuri+" marge?"+merge;
//    }
//    public void display(){
//        System.out.println(this);
//    }
//}
