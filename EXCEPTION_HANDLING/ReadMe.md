                        java.lang.Object
                              │
                      java.lang.Throwable
                     ╱                 ╲
           java.lang.Error         java.lang.Exception
            ╱           ╲           ╱         │          ╲
OutOfMemoryError  StackOverflowError  │   IOException   SQLException
                                      │        │
                              RuntimeException │
                                 ╱     │     FileNotFoundException
                                ╱      │
                     NullPointerException   IllegalArgumentException
                           │                      │
                     (other NPEs)        NumberFormatException