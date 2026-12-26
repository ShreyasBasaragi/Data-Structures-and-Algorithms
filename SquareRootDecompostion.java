public class SquareRootDecompostion {
    int blockSize;
    int[] blocks;
    int[] nums;

    public SquareRootDecompostion(int[] nums){
        // we are dividing the nums arrays into chunks of root(n) 
        // there would be root(n) blocks with root(n) elements in each block
        // this helps us to bring the time complexity to root(n)
        blockSize = (int)Math.ceil(Math.sqrt(nums.length));
        blocks = new int[blockSize];
        this.nums = nums;

        // here we are working with sum of range
        for (int i = 0; i < nums.length; i++) {
            blocks[i/blockSize] += nums[i];
        }
    }

    public int queryRangeSum(int l, int r){
        // for finding range sum divide the range in 3 parts
        // left block sum --- (full middle block sum) --- right block sum

        int leftBlock = l/blockSize;
        int rightBlock = r/blockSize;

        // if left and right are in the same block then iterate on nums from left to right
        if (leftBlock == rightBlock) {
            int sum = 0;
            for (int i = l; i <= r; i++) {
                sum += nums[i];
            }
            return sum;
        }

        // for left sum you need to find the end of left block (--L---E)
        // the start of block is block_no*blockSize so end would be blockStart + blockSize - 1
        int leftEnd = leftBlock*blockSize + blockSize - 1;
        int leftBlockSum = 0;
        for (int i = l; i <= leftEnd; i++) {
            leftBlockSum += nums[i];
        }

        // for right sum you need to find the start of right block (S--R---)
        // the start of block is block_no*blockSize
        int rightStart = rightBlock*blockSize;
        int rightBlockSum = 0;
        for (int i = rightStart; i <= r; i++) {
            rightBlockSum += nums[i];
        }

        // for finding full middle block sum iterate on blocks arrays from leftBlock + 1 to rightBlock - 1
        // [---L--] [B1] [B2] [B3] [-R---]
        int blockSum = 0;
        // here we use the blocks array we made for finding sum
        for (int i = leftBlock + 1; i < rightBlock; i++) {
            blockSum += blocks[i];
        }

        return leftBlockSum + blockSum + rightBlockSum;
    }

    public void queryUpdate(int i, int val){
        // update the block sum of the ith index as : blockSum - nums[i] + val
        int block_i = i/blockSize;

        blocks[block_i] = blocks[block_i] - nums[i] + val;
        
        // now update the val in nums
        nums[i] = val;
    }
}
