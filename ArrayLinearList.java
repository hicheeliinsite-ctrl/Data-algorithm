import java.util.Arrays;
public class ArrayLinearList {
    int[] too={10,21,3040};
    int max(){
        int max=too[0];
        for(int i=1;i<too.length;i++)if(too[i]>max)max=too[i];
        return max;
    }
    int min(){
        int min=too[0];
        for(int i=1;i<too.length;i++)if(too[i]<min)min=too[i];
        return min;
    }
    int sum(){
        int sum=0;
        for(int x:too)sum+=x;
        return sum;
    }
    double average(){
        return too.length==0?0.0:(double)sum()/too.length;
    }
    void removeOdd(){
        int count=0;
        for(int x:too)if(x%2==0)count++;
        int[] tmp=new int[count];
        int j=0;
        for(int x:too)if(x%2==0)tmp[j++]=x;
        too=tmp;
    }
    void sort(){
        Arrays.sort(too);
    }
    void print(){
        System.out.println(Arrays.toString(too));
    }
    public static void main(String[] args){
        ArrayLinearList list=new ArrayLinearList();
        System.out.println("ehknii list:");list.print();
        System.out.println("MAX:"+list.max());
        System.out.println("MIN:"+list.min());
        System.out.println("SUM:"+list.sum());
        System.out.println("AVG:"+list.average());
        list.removeOdd();
        System.out.println("removeOdd:");list.print();
        list.sort();
        System.out.println("Sorted:");list.print();
        assert list.max()==3040:"max aldaa";
        assert list.min()==10:"min aldaa";
        assert list.sum()==3071:"sum aldaa";
        assert list.average()==1023:"average aldaa";
        list=new ArrayLinearList();
        list.removeOdd();
        assert Arrays.equals(list.too,new int[]{10,3040}):"removeOdd aldaa";
        list.sort();
        assert Arrays.equals(list.too,new int[]{10,21,3040}):"sort aldaa";
        System.out.println("unit test aldaagui");
    }
}