import mpi.MPI;

public class PingPong 
{
    public static void main(String[] args) throws Exception
    {
        MPI.Init(args);
        try 
        {
            int rank = MPI.COMM_WORLD.Rank();
            int size = MPI.COMM_WORLD.Size();

            if (size != 2) 
            {
                if (rank == 0) 
                {
                    System.out.println("Run PingPong with exactly two processes.");
                }
                return;
            }

            final int limit = 10;
            final int pingTag = 0;
            final int replyTag = 1;
            int[] counter = {0};



    }

    
}
