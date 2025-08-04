//package app.creational.builder;
//
//public class User {
//    private String nume;
//    private String prenume;
//    private int varsta;
//
//    protected User
//
//    public static class Builder<C extends User>{
//        private String nume;
//        private String prenume;
//        private int varsta;
//
//        @SuppressWarnings("unchecked")
//        public C nume(String nume){
//            this.nume=nume;
//            return self;
//        }
//        public C prenume(String prenume){
//            this.prenume=prenume;
//            return self;
//        }
//        public C varsta(int varsta){
//            this.varsta=varsta;
//            return self;
//        }
//
//
//    }
//    public static class Builder extends User.Builder<Builder>{
//        protected Builder self(){
//            return this;
//        }
//    }
//
//
//}
