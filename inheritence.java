class first {
    void show(){
        System.out.println("Show");
    }
}
class second{
    void disp(){
        System.out.println("Display");
    }
}

class main{
    Public Static void main (String str[]){
        second obj = new second();
        obj.show();
        obj.disp();
    }
}