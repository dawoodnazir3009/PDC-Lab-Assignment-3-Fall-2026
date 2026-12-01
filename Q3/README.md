# Question 3 Two Rank Ping Pong

## MPI lifecycle and routines



| Stage | Routine | Role |
| --- | --- | --- |
| Initialize | `MPI_INIT` / `MPI.Init(args)` | Starts the MPI environment. |
| Identify ranks | `MPI_COMM_SIZE` / `MPI.COMM_WORLD.Size()` | Gives the number of ranks in the communicator. This program requires exactly two. |
| Identify ranks | `MPI_COMM_RANK` / `MPI.COMM_WORLD.Rank()` | Gives the current rank's index in the communicator. |
| Exchange data | `MPI_SEND` / `MPI.COMM_WORLD.Send(...)` | Sends a message to a specified destination rank. |
| Exchange data | `MPI_RECV` / `MPI.COMM_WORLD.Recv(...)` | Receives a matching message from a source rank. |
| Exit | `MPI_FINALIZE` / `MPI.Finalize()` | Shuts down MPI after communication is complete. |

Point-to-point communication involves a sender and receiver. A collective operation such as broadcast involves every rank in its communicator, and all of them must participate in the expected order.





- `MPI_COMM_WORLD` contains all ranks started for the job.
- `MPI_COMM_SELF` contains only the calling rank.
- `MPI_COMM_NULL` is the null communicator handle. It has no usable group of ranks.

## Implement the exchange



Use `HelloWorld.java` from Q1 as a reference for initialization, rank, size, and finalization. Write your own `Q3/src/PingPong.java` with a `PingPong` class and a `main` method.


1. Initialize MPI and check that the world size is 2. If it differs, have rank 0 print a message and let all ranks finalize without exchanging messages.


2. Allocate an `int[1]` on each rank. Rank 0 starts with value 0. For both methods, use buffer offset 0, element count 1, and type `MPI.INT`. Use a fixed tag for each direction, such as 0 for the ping and 1 for the reply.
3. Rank 0 sends the current value to rank 1, receives the reply, and prints it. Repeat until the reply is 10.
4. Rank 1 receives from rank 0, increments the value, and sends it back. Exit the loop **after sending** the value 10. Rank 0 needs that last reply to stop.
5. Both ranks call `MPI.Finalize()`. Keep the receive and send order complementary so each receive has a matching send.




The first exchange sends 0 and returns 1. The last exchange sends 9 and returns 10. If rank 0 prints each reply, you should see 1 through 10.


## Run and capture evidence

For Eclipse, create a Q3 Java project with `mpj.jar` on the build path and use a two-rank `multicore` launch configuration with `PingPong` as the main class. To run from PowerShell instead, start in the assignment folder after creating the Java file.



```powershell
javac -cp "$env:MPJ_HOME\lib\mpj.jar" -d .\Q3\bin .\Q3\src\PingPong.java
Set-Location .\Q3\bin
mpjrun.bat -np 2 -dev multicore PingPong
```