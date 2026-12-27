class Square{
    int side ;

    public int Area(){
        return side*side ;
    }

    public int perimeter(){
        return 4*side ;
    }
}

class Rectangle{
    int length , breadth ;

    public int Perimeter(){
        return 2*(length + breadth) ;
    }

    public int Area(){
        return length*breadth ;
    }
}

public class File12_oopsBasics2 {
    public static void main(String[] args){
        Square sq = new Square() ;
        sq.side = 5 ;
        System.out.println(sq.Area()) ;
        System.out.println(sq.perimeter()) ;

        Rectangle rec = new Rectangle() ;
        rec.length = 4 ;
        rec.breadth = 5 ;
        System.out.println(rec.Area()) ;
        System.out.println(rec.Perimeter()) ;

    }
}
