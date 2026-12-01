# Cluster Runtime and Daemon Administration

## Machines file and Windows run

The `machines` file is plain text, with one reachable hostname or IP address per line. Your test used `localhost` in `Q2\bin\machines`. For multiple nodes, list each participating host.

From `Q2\bin`, where you compiled `HelloWorld.class`, the sequence is:
```powershell
mpjdaemon.bat -boot
mpjdaemon.bat -status
mpjrun.bat -np 2 -dev niodev -machinesfile machines -Xms64m -Xmx256m HelloWorld q2-demo
mpjdaemon.bat -halt
```




The Windows daemon script operates on the local host. On a Windows cluster, run the daemon commands on each participating host. The application's shutdown messages refer to the ranks. The daemon stays available until halted.



## Unix cluster commands

| Command | Action on the hosts listed in the file |
| --- | --- |
| `mpjboot machines` | Starts the daemons through SSH. |
| `mpjstatus machines` | Reports daemon status. |
| `mpjclean machines` | Cleans Java processes and can affect other Java jobs on those hosts. |
| `mpjhalt machines` | Stops the daemons. |

## JVM settings and application arguments
`-Xms64m` sets the initial Java heap and `-Xmx256m` sets the maximum. Put JVM options before the main class name. Put application arguments such as `q2-demo` after it. Save the array returned by `MPI.Init(args)` to read those arguments in Java. Your current `HelloWorld` discards that array, so the terminal output confirms rank execution only.




## Logging


In `C:\mpj\conf\mpjexpress.conf`, the default settings are `OFF`. Set the relevant property to `DEBUG` on the hosts running that component.



| Property | Component |
| --- | --- |
| `mpjexpress.mpjrun.loglevel` | Job launcher |
| `mpjexpress.mpi.loglevel` | Core MPI library |
| `mpjexpress.mpjdaemon.loglevel` | Background daemon |




Restart the daemon after changing its logging setting, launch a new job, and inspect the MPJ Express `logs` directory.



