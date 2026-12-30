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
            System.out.println("아이스/핫 : 아이스");
        }else {
            System.out.println("아이스/핫 : 핫");
        }
        System.out.println("사이즈 : " + this.getSize());
        System.out.println("가격 : " + calcPrice());
    }

}
