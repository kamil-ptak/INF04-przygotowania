public enum Specjalizacja {
    INF02,
    INF03,
    INF04;

    public String getSformatowanaNazwa(){
        switch(this){
            case INF02:
                return "INF02";
            case INF03:
                return "INF03";
            case INF04:
                return "INF04";
            default:
                return "";
        }
    }
}
