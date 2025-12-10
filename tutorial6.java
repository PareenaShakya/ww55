
/**
 * Write a description of class tutorial6 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class tutorial6
{
    public static void main(String[] args)
    {
        /*
        int[] age; //declaring an array
        age=new int[5];//constructing an array
        System.out.println(age.length);
        age[0]=10;//initializing an array elements
        age[1]=20;
        age[2]=30;
        age[3]=40;
        age[4]=50;
        int firstElement=age[0];//accessing an array element
        System.out.println(firstElement);
        
        int lastElement=age[4];
        System.out.println(lastElement);
        
        int[] agr={10,20,30,40,50};
        int sum=0;
        for(int i=0;i<agr.length;i++)
        {
            sum=sum+agr[i];
        }
        System.out.println(sum);
        
        for(int i=0;i<agr.length;i++)
        {
            System.out.println(agr[i]);
        }
        
        for(int i=agr.length-1;i>=0;i--)
        {
            System.out.println(agr[i]);
        }
    */
        int[] agr={10,20,30,40,50};
        int[] revAgr=new int[agr.length];
        int j=0;
        for(int i=agr.length-1;i>=0;i--)
        {
          revAgr[j]=agr[i];
          j++;  
        }
        /*
        int[][] matrix={ {1,2,3}, {4,5,6} ,{7,8,9} };
        System.out.println(matrix[0][0]);
        for(int i=0; i<matrix.length;i++)
        {
            for(int j=0; j<matrix[i].length;j++)
            {
                System.out.print(matrix[i][j]);
            }
            System.out.println();
        }
        */
    }
}