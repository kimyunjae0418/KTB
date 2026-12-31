package beverage;

public class Coffee extends Beverage {
    private boolean iced;
    private int addShot = 0;

    //생성자를 통해 초기화
    public Coffee(String name, int price) {
        setName(name);
        setPrice(price);
    }

    public void setAddShot(int addShot) {
        this.addShot = addShot;
    }


    public void setIced(boolean iced) {
        this.iced = iced;
    }

    @Override
    public int calcPrice(){
        if(getSize().equals("T")){
            return addShot * 500 + this.getPrice();
        } else if (getSize().equals("G")) {
            return addShot * 500 + this.getPrice() + 500;
        }else {
            return addShot * 500 + this.getPrice() + 1000;
        }

    }

    //최종 영수증 출력
    @Override
    public void bill(){
        System.out.println("===================================");
        System.out.println("<주문하신 매뉴 영수증입니다>");
        System.out.println("매뉴명 : " + this.getName());
        if(this.iced) {
            System.out.println("ICE/HOT : ICE");
        }else{
            System.out.println("ICE/HOT : HOT");
        }
        System.out.println("사이즈 : " + this.getSize());
        if(addShot > 0){
            System.out.println("추가 샷 횟수 : " + this.addShot);
        }
        System.out.println("가격 : " + calcPrice() + "원");
    }
}
