package beverage;

public class Tea extends Beverage {
    private boolean iced;

    public Tea(String name, int price) {
        setName(name);
        setPrice(price);
    }

    public void setIced(boolean iced) {
        this.iced = iced;
    }

    public void bill(){
        System.out.println("===================================");
        System.out.println("<주문하신 매뉴 영수증입니다>");
        System.out.println("매뉴명 : " + this.getName());
        if(this.iced){
            System.out.println("ICE/HOT : ICE");
        }else {
            System.out.println("ICE/HOT : HOT");
        }
        System.out.println("사이즈 : " + this.getSize());
        System.out.println("가격 : " + calcPrice() + "원");
    }

}
