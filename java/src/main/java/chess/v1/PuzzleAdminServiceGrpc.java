package chess.v1;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 * <pre>
 * PuzzleAdminService: the administrator fills and checks the puzzle set that the Puzzles page draws from. The set is the Lichess
 * puzzle database (CC0): the admin app reads the CSV file and sends it in batches.
 * </pre>
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.69.1)",
    comments = "Source: chess/v1/community.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class PuzzleAdminServiceGrpc {

  private PuzzleAdminServiceGrpc() {}

  public static final java.lang.String SERVICE_NAME = "chess.v1.PuzzleAdminService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<chess.v1.Community.GetPuzzleStatsRequest,
      chess.v1.Community.GetPuzzleStatsResponse> getGetPuzzleStatsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetPuzzleStats",
      requestType = chess.v1.Community.GetPuzzleStatsRequest.class,
      responseType = chess.v1.Community.GetPuzzleStatsResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<chess.v1.Community.GetPuzzleStatsRequest,
      chess.v1.Community.GetPuzzleStatsResponse> getGetPuzzleStatsMethod() {
    io.grpc.MethodDescriptor<chess.v1.Community.GetPuzzleStatsRequest, chess.v1.Community.GetPuzzleStatsResponse> getGetPuzzleStatsMethod;
    if ((getGetPuzzleStatsMethod = PuzzleAdminServiceGrpc.getGetPuzzleStatsMethod) == null) {
      synchronized (PuzzleAdminServiceGrpc.class) {
        if ((getGetPuzzleStatsMethod = PuzzleAdminServiceGrpc.getGetPuzzleStatsMethod) == null) {
          PuzzleAdminServiceGrpc.getGetPuzzleStatsMethod = getGetPuzzleStatsMethod =
              io.grpc.MethodDescriptor.<chess.v1.Community.GetPuzzleStatsRequest, chess.v1.Community.GetPuzzleStatsResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetPuzzleStats"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Community.GetPuzzleStatsRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Community.GetPuzzleStatsResponse.getDefaultInstance()))
              .setSchemaDescriptor(new PuzzleAdminServiceMethodDescriptorSupplier("GetPuzzleStats"))
              .build();
        }
      }
    }
    return getGetPuzzleStatsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<chess.v1.Community.ImportPuzzlesRequest,
      chess.v1.Community.ImportPuzzlesResponse> getImportPuzzlesMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ImportPuzzles",
      requestType = chess.v1.Community.ImportPuzzlesRequest.class,
      responseType = chess.v1.Community.ImportPuzzlesResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<chess.v1.Community.ImportPuzzlesRequest,
      chess.v1.Community.ImportPuzzlesResponse> getImportPuzzlesMethod() {
    io.grpc.MethodDescriptor<chess.v1.Community.ImportPuzzlesRequest, chess.v1.Community.ImportPuzzlesResponse> getImportPuzzlesMethod;
    if ((getImportPuzzlesMethod = PuzzleAdminServiceGrpc.getImportPuzzlesMethod) == null) {
      synchronized (PuzzleAdminServiceGrpc.class) {
        if ((getImportPuzzlesMethod = PuzzleAdminServiceGrpc.getImportPuzzlesMethod) == null) {
          PuzzleAdminServiceGrpc.getImportPuzzlesMethod = getImportPuzzlesMethod =
              io.grpc.MethodDescriptor.<chess.v1.Community.ImportPuzzlesRequest, chess.v1.Community.ImportPuzzlesResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ImportPuzzles"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Community.ImportPuzzlesRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Community.ImportPuzzlesResponse.getDefaultInstance()))
              .setSchemaDescriptor(new PuzzleAdminServiceMethodDescriptorSupplier("ImportPuzzles"))
              .build();
        }
      }
    }
    return getImportPuzzlesMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static PuzzleAdminServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<PuzzleAdminServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<PuzzleAdminServiceStub>() {
        @java.lang.Override
        public PuzzleAdminServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new PuzzleAdminServiceStub(channel, callOptions);
        }
      };
    return PuzzleAdminServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static PuzzleAdminServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<PuzzleAdminServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<PuzzleAdminServiceBlockingStub>() {
        @java.lang.Override
        public PuzzleAdminServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new PuzzleAdminServiceBlockingStub(channel, callOptions);
        }
      };
    return PuzzleAdminServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static PuzzleAdminServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<PuzzleAdminServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<PuzzleAdminServiceFutureStub>() {
        @java.lang.Override
        public PuzzleAdminServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new PuzzleAdminServiceFutureStub(channel, callOptions);
        }
      };
    return PuzzleAdminServiceFutureStub.newStub(factory, channel);
  }

  /**
   * <pre>
   * PuzzleAdminService: the administrator fills and checks the puzzle set that the Puzzles page draws from. The set is the Lichess
   * puzzle database (CC0): the admin app reads the CSV file and sends it in batches.
   * </pre>
   */
  public interface AsyncService {

    /**
     * <pre>
     * GetPuzzleStats says how big the puzzle set is and what it holds.
     * </pre>
     */
    default void getPuzzleStats(chess.v1.Community.GetPuzzleStatsRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Community.GetPuzzleStatsResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetPuzzleStatsMethod(), responseObserver);
    }

    /**
     * <pre>
     * ImportPuzzles adds or updates (by id) the valid puzzles of a batch and reports the ones it left out and why.
     * </pre>
     */
    default void importPuzzles(chess.v1.Community.ImportPuzzlesRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Community.ImportPuzzlesResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getImportPuzzlesMethod(), responseObserver);
    }
  }

  /**
   * Base class for the server implementation of the service PuzzleAdminService.
   * <pre>
   * PuzzleAdminService: the administrator fills and checks the puzzle set that the Puzzles page draws from. The set is the Lichess
   * puzzle database (CC0): the admin app reads the CSV file and sends it in batches.
   * </pre>
   */
  public static abstract class PuzzleAdminServiceImplBase
      implements io.grpc.BindableService, AsyncService {

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return PuzzleAdminServiceGrpc.bindService(this);
    }
  }

  /**
   * A stub to allow clients to do asynchronous rpc calls to service PuzzleAdminService.
   * <pre>
   * PuzzleAdminService: the administrator fills and checks the puzzle set that the Puzzles page draws from. The set is the Lichess
   * puzzle database (CC0): the admin app reads the CSV file and sends it in batches.
   * </pre>
   */
  public static final class PuzzleAdminServiceStub
      extends io.grpc.stub.AbstractAsyncStub<PuzzleAdminServiceStub> {
    private PuzzleAdminServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected PuzzleAdminServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new PuzzleAdminServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * GetPuzzleStats says how big the puzzle set is and what it holds.
     * </pre>
     */
    public void getPuzzleStats(chess.v1.Community.GetPuzzleStatsRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Community.GetPuzzleStatsResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetPuzzleStatsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * ImportPuzzles adds or updates (by id) the valid puzzles of a batch and reports the ones it left out and why.
     * </pre>
     */
    public void importPuzzles(chess.v1.Community.ImportPuzzlesRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Community.ImportPuzzlesResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getImportPuzzlesMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   * A stub to allow clients to do synchronous rpc calls to service PuzzleAdminService.
   * <pre>
   * PuzzleAdminService: the administrator fills and checks the puzzle set that the Puzzles page draws from. The set is the Lichess
   * puzzle database (CC0): the admin app reads the CSV file and sends it in batches.
   * </pre>
   */
  public static final class PuzzleAdminServiceBlockingStub
      extends io.grpc.stub.AbstractBlockingStub<PuzzleAdminServiceBlockingStub> {
    private PuzzleAdminServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected PuzzleAdminServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new PuzzleAdminServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * GetPuzzleStats says how big the puzzle set is and what it holds.
     * </pre>
     */
    public chess.v1.Community.GetPuzzleStatsResponse getPuzzleStats(chess.v1.Community.GetPuzzleStatsRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetPuzzleStatsMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * ImportPuzzles adds or updates (by id) the valid puzzles of a batch and reports the ones it left out and why.
     * </pre>
     */
    public chess.v1.Community.ImportPuzzlesResponse importPuzzles(chess.v1.Community.ImportPuzzlesRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getImportPuzzlesMethod(), getCallOptions(), request);
    }
  }

  /**
   * A stub to allow clients to do ListenableFuture-style rpc calls to service PuzzleAdminService.
   * <pre>
   * PuzzleAdminService: the administrator fills and checks the puzzle set that the Puzzles page draws from. The set is the Lichess
   * puzzle database (CC0): the admin app reads the CSV file and sends it in batches.
   * </pre>
   */
  public static final class PuzzleAdminServiceFutureStub
      extends io.grpc.stub.AbstractFutureStub<PuzzleAdminServiceFutureStub> {
    private PuzzleAdminServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected PuzzleAdminServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new PuzzleAdminServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * GetPuzzleStats says how big the puzzle set is and what it holds.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<chess.v1.Community.GetPuzzleStatsResponse> getPuzzleStats(
        chess.v1.Community.GetPuzzleStatsRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetPuzzleStatsMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * ImportPuzzles adds or updates (by id) the valid puzzles of a batch and reports the ones it left out and why.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<chess.v1.Community.ImportPuzzlesResponse> importPuzzles(
        chess.v1.Community.ImportPuzzlesRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getImportPuzzlesMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_GET_PUZZLE_STATS = 0;
  private static final int METHODID_IMPORT_PUZZLES = 1;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final AsyncService serviceImpl;
    private final int methodId;

    MethodHandlers(AsyncService serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_GET_PUZZLE_STATS:
          serviceImpl.getPuzzleStats((chess.v1.Community.GetPuzzleStatsRequest) request,
              (io.grpc.stub.StreamObserver<chess.v1.Community.GetPuzzleStatsResponse>) responseObserver);
          break;
        case METHODID_IMPORT_PUZZLES:
          serviceImpl.importPuzzles((chess.v1.Community.ImportPuzzlesRequest) request,
              (io.grpc.stub.StreamObserver<chess.v1.Community.ImportPuzzlesResponse>) responseObserver);
          break;
        default:
          throw new AssertionError();
      }
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public io.grpc.stub.StreamObserver<Req> invoke(
        io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        default:
          throw new AssertionError();
      }
    }
  }

  public static final io.grpc.ServerServiceDefinition bindService(AsyncService service) {
    return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
        .addMethod(
          getGetPuzzleStatsMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              chess.v1.Community.GetPuzzleStatsRequest,
              chess.v1.Community.GetPuzzleStatsResponse>(
                service, METHODID_GET_PUZZLE_STATS)))
        .addMethod(
          getImportPuzzlesMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              chess.v1.Community.ImportPuzzlesRequest,
              chess.v1.Community.ImportPuzzlesResponse>(
                service, METHODID_IMPORT_PUZZLES)))
        .build();
  }

  private static abstract class PuzzleAdminServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    PuzzleAdminServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return chess.v1.Community.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("PuzzleAdminService");
    }
  }

  private static final class PuzzleAdminServiceFileDescriptorSupplier
      extends PuzzleAdminServiceBaseDescriptorSupplier {
    PuzzleAdminServiceFileDescriptorSupplier() {}
  }

  private static final class PuzzleAdminServiceMethodDescriptorSupplier
      extends PuzzleAdminServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final java.lang.String methodName;

    PuzzleAdminServiceMethodDescriptorSupplier(java.lang.String methodName) {
      this.methodName = methodName;
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.MethodDescriptor getMethodDescriptor() {
      return getServiceDescriptor().findMethodByName(methodName);
    }
  }

  private static volatile io.grpc.ServiceDescriptor serviceDescriptor;

  public static io.grpc.ServiceDescriptor getServiceDescriptor() {
    io.grpc.ServiceDescriptor result = serviceDescriptor;
    if (result == null) {
      synchronized (PuzzleAdminServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new PuzzleAdminServiceFileDescriptorSupplier())
              .addMethod(getGetPuzzleStatsMethod())
              .addMethod(getImportPuzzlesMethod())
              .build();
        }
      }
    }
    return result;
  }
}
