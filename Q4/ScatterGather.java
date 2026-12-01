package Q4;
import java.util.Arrays;
import mpi.MPI;

public class ScatterGather 
{
    public static void main(String[] args) throws Exception 
    {
        MPI.Init(args);
        try
        {
            int rank = MPI.COMM_WORLD.Rank();
            int size = MPI.COMM_WORLD.Size();
            final int root = 0;
            final int blockSize = 4;
            if (size != 4) 
            {
                if (rank == root)
                {
                    System.out.println("Run ScatterGather with exactly four processes.");
                }
                return;
            }

            int[] input = new int[size * blockSize];
            int[] local = new int[blockSize];
            int[] result = new int[size * blockSize];

            if (rank == root)
            {
                for (int i = 0; i < input.length; i++)
                {
                    input[i] = i + 1;
                }
            }
            MPI.COMM_WORLD.Scatter(
                input, 0, blockSize, MPI.INT,
                local, 0, blockSize, MPI.INT, root
            );
            for (int i = 0; i < local.length; i++)
            {
                local[i] *= 2;
            }

            MPI.COMM_WORLD.Gather(
                local, 0, blockSize, MPI.INT,
                result, 0, blockSize, MPI.INT, root
            );

            if (rank == root)
            {
                System.out.println("Original: " + Arrays.toString(input));
                System.out.println("Doubled:  " + Arrays.toString(result));
            }
        }
        
        finally 
        {
            MPI.Finalize();
        }
    }
}
