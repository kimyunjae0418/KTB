import beverage.Beverage;
import beverage.Coffee;
import beverage.Juice;
import beverage.Tea;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // 매뉴 삽입
        List<Beverage> beverages = new ArrayList<>();
        Beverage coffee1 = new Coffee("아메리카노", 4500);
        Beverage coffee2 = new Coffee("카페라떼", 5000);

        Beverage juice1 = new Juice("오렌지 쥬스", 3500);
        Beverage juice2 = new Juice("포도 쥬스", 4000);

        Beverage Tea1 = new Tea("자스민 티", 3500);
        Beverage Tea2 = new Tea("민트 티", 3000);

        //메뉴 기입
        beverages.add(coffee1);
        beverages.add(coffee2);
        beverages.add(juice1);
        beverages.add(juice2);
        beverages.add(Tea1);
        beverages.add(Tea2);

        // 실행 서비스
        System.out.println("========== 커피 주문 키오스크 ==========");
        System.out.println("숫자를 입력하여 메뉴를 선택해주세요");
        //1. 매뉴판 출력
        int index = 1;
        for (Beverage beverage : beverages) {
            System.out.println(index + ". " + beverage.getName());
            index++;
        }

        //2. 매뉴 선정
        boolean outOfBound = true;
        int chooseMenu = 0; // while 문에서 선언할 경우 지역 변수로 추가 토핑 선정에서 사용할 수 없어 외부에 선언
        while(outOfBound){ // 있는 매뉴가 나올 때까지 반복
            System.out.print("- 매뉴 : ");
            chooseMenu = sc.nextInt(); // 사용자가 번호를 입력하면 인덱스로 이용해 추출
            if(chooseMenu > beverages.size() || chooseMenu < 1){
                System.out.println("없는 매뉴입니다. 매뉴를 다시 입력해주세요");
                System.out.println();
                continue;
            }
            outOfBound= false;
        }

        Beverage selected = beverages.get(chooseMenu - 1);

        //3, 아이스인지 핫인지
        if(!(selected instanceof Juice)){
            System.out.println("===================================");
            System.out.println("ICE로 하시겠습니까, HOT으로 하시겠습니까?");
            System.out.print("- ICE or HOT : ");
            String temperature = sc.next();
            if(temperature.equals("ICE")){
                if(selected instanceof Coffee){
                    Coffee coffee = (Coffee) selected;
                    coffee.setIced(true);
                }
                else if(selected instanceof Tea){
                    Tea tea = (Tea) selected;
                    tea.setIced(true);
                }
            }
        }

        //4. 사이즈 선택
        System.out.println("===================================");
        System.out.println("사이즈를 선택해주세요 - Tall, Grande, Venti");
        System.out.print("- T or G or V : ");
        String size = sc.next();
        selected.setSize(size);

        //5. 옵션 선택
        //String menuType = beverages.get(chooseMenu-1).getClass().getSimpleName(); // .getClass().getSimpleName() 해당 인스턴스의 자료형을 String 자료형으로 받을 수 있는 메서드 형태 X => instanceof 사용하는게
        if(selected instanceof Coffee){ // 안에 클래스에 따라서 분기 하도록 할 것. 클래스 반환 메서드 찾을 것
            System.out.println("===================================");
            System.out.println("샷을 추가하시겠습니까?"); // Y, N 분기하고 여기서 Y 하면 몇 샷 넣을 건지 물어보고 영수증 정보 넣기
            System.out.print("- Y or N : ");
            String request = sc.next();

            if (request.equals("Y")){ // 만약 샷을 추가하겠다면
                System.out.println("===================================");
                System.out.println("샷을 얼마나 추가할지 횟수를 입력해주세요");
                System.out.print("- 횟수 : ");
                int shots = sc.nextInt();
                Coffee coffee = (Coffee) selected; // 명시적 형변환(다운캐스팅) / beverage.Beverage 형태로 배열에 삽입됐기 때문에 beverage.Coffee 만의 메서드는 외부에서 호출이 불가했음
                coffee.setAddShot(shots);
            }

        } else if (selected instanceof Juice) {
            System.out.println("===================================");
            System.out.println("과일을 추가하시겠습니까?");
            System.out.print("- Y or N : ");
            String request = sc.next();
            if (request.equals("Y")){ // 만약 과일을 추가하겠다면
                Juice juice = (Juice) selected; // 명시적 형변환(다운캐스팅) / beverage.Beverage 형태로 배열에 삽입됐기 때문에 beverage.Juice 만의 메서드는 외부에서 호출이 불가했음
                juice.setAddFruit(true);
            }

        }
        selected.bill();
    }
}
