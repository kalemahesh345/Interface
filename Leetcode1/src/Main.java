public class Main {

    public static int[] TwoSum(int[] nums, int target)
    {
          int i,j;
          int[] result = new int[2];
          for(i=0;i<nums.length;i++)
          {
              for(j=i+1;j<nums.length;j++)
              {
                  if(nums[i] + nums[j] == target)
                  {
                      result[0] = i;
                      result[1] = j;
                      return result;
                  }
              }
          }
          return null;
    }

    public static void main(String [] args)
    {
        int[] a = {2,7,5,6};
        int target = 11;
        int[] b = TwoSum(a, target);
        for(int i =0;i<b.length;i++)
        {
            System.out.print(b[i] + " ");
        }

    }

}
