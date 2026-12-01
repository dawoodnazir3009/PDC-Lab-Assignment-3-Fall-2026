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
            if (rank == 0) 
            {
                do 
                {
                    MPI.COMM_WORLD.Send(counter, 0, 1, MPI.INT, 1, pingTag);
                    MPI.COMM_WORLD.Recv(counter, 0, 1, MPI.INT, 1, replyTag);
                    System.out.println("Rank 0 received " + counter[0]);
                }
                while (counter[0] < limit);
            }
            else
            {
                do {
                    MPI.COMM_WORLD.Recv(counter, 0, 1, MPI.INT, 0, pingTag);
                    counter[0]++;
                    MPI.COMM_WORLD.Send(counter, 0, 1, MPI.INT, 0, replyTag);
                } while (counter[0] < limit);

            }
        } 
        
        finally 
        {
            MPI.Finalize();
        }
    }

}
