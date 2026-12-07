package chess.v1;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 * <pre>
 * ProgressService: learning progress, ratings and the user's own data.
 * </pre>
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.69.1)",
    comments = "Source: chess/v1/chess.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class ProgressServiceGrpc {

  private ProgressServiceGrpc() {}

  public static final java.lang.String SERVICE_NAME = "chess.v1.ProgressService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<chess.v1.Chess.GetLearnProgressRequest,
      chess.v1.Chess.GetLearnProgressResponse> getGetLearnProgressMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetLearnProgress",
      requestType = chess.v1.Chess.GetLearnProgressRequest.class,
      responseType = chess.v1.Chess.GetLearnProgressResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<chess.v1.Chess.GetLearnProgressRequest,
      chess.v1.Chess.GetLearnProgressResponse> getGetLearnProgressMethod() {
    io.grpc.MethodDescriptor<chess.v1.Chess.GetLearnProgressRequest, chess.v1.Chess.GetLearnProgressResponse> getGetLearnProgressMethod;
    if ((getGetLearnProgressMethod = ProgressServiceGrpc.getGetLearnProgressMethod) == null) {
      synchronized (ProgressServiceGrpc.class) {
        if ((getGetLearnProgressMethod = ProgressServiceGrpc.getGetLearnProgressMethod) == null) {
          ProgressServiceGrpc.getGetLearnProgressMethod = getGetLearnProgressMethod =
              io.grpc.MethodDescriptor.<chess.v1.Chess.GetLearnProgressRequest, chess.v1.Chess.GetLearnProgressResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetLearnProgress"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Chess.GetLearnProgressRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Chess.GetLearnProgressResponse.getDefaultInstance()))
              .setSchemaDescriptor(new ProgressServiceMethodDescriptorSupplier("GetLearnProgress"))
              .build();
        }
      }
    }
    return getGetLearnProgressMethod;
  }

  private static volatile io.grpc.MethodDescriptor<chess.v1.Chess.CompleteLessonRequest,
      chess.v1.Chess.CompleteLessonResponse> getCompleteLessonMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CompleteLesson",
      requestType = chess.v1.Chess.CompleteLessonRequest.class,
      responseType = chess.v1.Chess.CompleteLessonResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<chess.v1.Chess.CompleteLessonRequest,
      chess.v1.Chess.CompleteLessonResponse> getCompleteLessonMethod() {
    io.grpc.MethodDescriptor<chess.v1.Chess.CompleteLessonRequest, chess.v1.Chess.CompleteLessonResponse> getCompleteLessonMethod;
    if ((getCompleteLessonMethod = ProgressServiceGrpc.getCompleteLessonMethod) == null) {
      synchronized (ProgressServiceGrpc.class) {
        if ((getCompleteLessonMethod = ProgressServiceGrpc.getCompleteLessonMethod) == null) {
          ProgressServiceGrpc.getCompleteLessonMethod = getCompleteLessonMethod =
              io.grpc.MethodDescriptor.<chess.v1.Chess.CompleteLessonRequest, chess.v1.Chess.CompleteLessonResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CompleteLesson"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Chess.CompleteLessonRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Chess.CompleteLessonResponse.getDefaultInstance()))
              .setSchemaDescriptor(new ProgressServiceMethodDescriptorSupplier("CompleteLesson"))
              .build();
        }
      }
    }
    return getCompleteLessonMethod;
  }

  private static volatile io.grpc.MethodDescriptor<chess.v1.Chess.GetRatingsRequest,
      chess.v1.Chess.GetRatingsResponse> getGetRatingsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetRatings",
      requestType = chess.v1.Chess.GetRatingsRequest.class,
      responseType = chess.v1.Chess.GetRatingsResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<chess.v1.Chess.GetRatingsRequest,
      chess.v1.Chess.GetRatingsResponse> getGetRatingsMethod() {
    io.grpc.MethodDescriptor<chess.v1.Chess.GetRatingsRequest, chess.v1.Chess.GetRatingsResponse> getGetRatingsMethod;
    if ((getGetRatingsMethod = ProgressServiceGrpc.getGetRatingsMethod) == null) {
      synchronized (ProgressServiceGrpc.class) {
        if ((getGetRatingsMethod = ProgressServiceGrpc.getGetRatingsMethod) == null) {
          ProgressServiceGrpc.getGetRatingsMethod = getGetRatingsMethod =
              io.grpc.MethodDescriptor.<chess.v1.Chess.GetRatingsRequest, chess.v1.Chess.GetRatingsResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetRatings"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Chess.GetRatingsRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Chess.GetRatingsResponse.getDefaultInstance()))
              .setSchemaDescriptor(new ProgressServiceMethodDescriptorSupplier("GetRatings"))
              .build();
        }
      }
    }
    return getGetRatingsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<chess.v1.Chess.GetStatsRequest,
      chess.v1.Chess.GetStatsResponse> getGetStatsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetStats",
      requestType = chess.v1.Chess.GetStatsRequest.class,
      responseType = chess.v1.Chess.GetStatsResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<chess.v1.Chess.GetStatsRequest,
      chess.v1.Chess.GetStatsResponse> getGetStatsMethod() {
    io.grpc.MethodDescriptor<chess.v1.Chess.GetStatsRequest, chess.v1.Chess.GetStatsResponse> getGetStatsMethod;
    if ((getGetStatsMethod = ProgressServiceGrpc.getGetStatsMethod) == null) {
      synchronized (ProgressServiceGrpc.class) {
        if ((getGetStatsMethod = ProgressServiceGrpc.getGetStatsMethod) == null) {
          ProgressServiceGrpc.getGetStatsMethod = getGetStatsMethod =
              io.grpc.MethodDescriptor.<chess.v1.Chess.GetStatsRequest, chess.v1.Chess.GetStatsResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetStats"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Chess.GetStatsRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Chess.GetStatsResponse.getDefaultInstance()))
              .setSchemaDescriptor(new ProgressServiceMethodDescriptorSupplier("GetStats"))
              .build();
        }
      }
    }
    return getGetStatsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<chess.v1.Chess.ExportMyDataRequest,
      chess.v1.Chess.ExportMyDataResponse> getExportMyDataMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ExportMyData",
      requestType = chess.v1.Chess.ExportMyDataRequest.class,
      responseType = chess.v1.Chess.ExportMyDataResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<chess.v1.Chess.ExportMyDataRequest,
      chess.v1.Chess.ExportMyDataResponse> getExportMyDataMethod() {
    io.grpc.MethodDescriptor<chess.v1.Chess.ExportMyDataRequest, chess.v1.Chess.ExportMyDataResponse> getExportMyDataMethod;
    if ((getExportMyDataMethod = ProgressServiceGrpc.getExportMyDataMethod) == null) {
      synchronized (ProgressServiceGrpc.class) {
        if ((getExportMyDataMethod = ProgressServiceGrpc.getExportMyDataMethod) == null) {
          ProgressServiceGrpc.getExportMyDataMethod = getExportMyDataMethod =
              io.grpc.MethodDescriptor.<chess.v1.Chess.ExportMyDataRequest, chess.v1.Chess.ExportMyDataResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ExportMyData"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Chess.ExportMyDataRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Chess.ExportMyDataResponse.getDefaultInstance()))
              .setSchemaDescriptor(new ProgressServiceMethodDescriptorSupplier("ExportMyData"))
              .build();
        }
      }
    }
    return getExportMyDataMethod;
  }

  private static volatile io.grpc.MethodDescriptor<chess.v1.Chess.EraseMyDataRequest,
      chess.v1.Chess.EraseMyDataResponse> getEraseMyDataMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "EraseMyData",
      requestType = chess.v1.Chess.EraseMyDataRequest.class,
      responseType = chess.v1.Chess.EraseMyDataResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<chess.v1.Chess.EraseMyDataRequest,
      chess.v1.Chess.EraseMyDataResponse> getEraseMyDataMethod() {
    io.grpc.MethodDescriptor<chess.v1.Chess.EraseMyDataRequest, chess.v1.Chess.EraseMyDataResponse> getEraseMyDataMethod;
    if ((getEraseMyDataMethod = ProgressServiceGrpc.getEraseMyDataMethod) == null) {
      synchronized (ProgressServiceGrpc.class) {
        if ((getEraseMyDataMethod = ProgressServiceGrpc.getEraseMyDataMethod) == null) {
          ProgressServiceGrpc.getEraseMyDataMethod = getEraseMyDataMethod =
              io.grpc.MethodDescriptor.<chess.v1.Chess.EraseMyDataRequest, chess.v1.Chess.EraseMyDataResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "EraseMyData"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Chess.EraseMyDataRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Chess.EraseMyDataResponse.getDefaultInstance()))
              .setSchemaDescriptor(new ProgressServiceMethodDescriptorSupplier("EraseMyData"))
              .build();
        }
      }
    }
    return getEraseMyDataMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static ProgressServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<ProgressServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<ProgressServiceStub>() {
        @java.lang.Override
        public ProgressServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new ProgressServiceStub(channel, callOptions);
        }
      };
    return ProgressServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static ProgressServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<ProgressServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<ProgressServiceBlockingStub>() {
        @java.lang.Override
        public ProgressServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new ProgressServiceBlockingStub(channel, callOptions);
        }
      };
    return ProgressServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static ProgressServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<ProgressServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<ProgressServiceFutureStub>() {
        @java.lang.Override
        public ProgressServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new ProgressServiceFutureStub(channel, callOptions);
        }
      };
    return ProgressServiceFutureStub.newStub(factory, channel);
  }

  /**
   * <pre>
   * ProgressService: learning progress, ratings and the user's own data.
   * </pre>
   */
  public interface AsyncService {

    /**
     */
    default void getLearnProgress(chess.v1.Chess.GetLearnProgressRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Chess.GetLearnProgressResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetLearnProgressMethod(), responseObserver);
    }

    /**
     */
    default void completeLesson(chess.v1.Chess.CompleteLessonRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Chess.CompleteLessonResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCompleteLessonMethod(), responseObserver);
    }

    /**
     */
    default void getRatings(chess.v1.Chess.GetRatingsRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Chess.GetRatingsResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetRatingsMethod(), responseObserver);
    }

    /**
     * <pre>
     * GetStats is the progress page: results, rating history, weak themes, activity and badges (the account itself, not a kid).
     * </pre>
     */
    default void getStats(chess.v1.Chess.GetStatsRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Chess.GetStatsResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetStatsMethod(), responseObserver);
    }

    /**
     * <pre>
     * ExportMyData returns everything kept about the user as JSON.
     * </pre>
     */
    default void exportMyData(chess.v1.Chess.ExportMyDataRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Chess.ExportMyDataResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getExportMyDataMethod(), responseObserver);
    }

    /**
     * <pre>
     * EraseMyData deletes the user's chess data (idempotent). Games with another player are anonymised for the opponent.
     * </pre>
     */
    default void eraseMyData(chess.v1.Chess.EraseMyDataRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Chess.EraseMyDataResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getEraseMyDataMethod(), responseObserver);
    }
  }

  /**
   * Base class for the server implementation of the service ProgressService.
   * <pre>
   * ProgressService: learning progress, ratings and the user's own data.
   * </pre>
   */
  public static abstract class ProgressServiceImplBase
      implements io.grpc.BindableService, AsyncService {

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return ProgressServiceGrpc.bindService(this);
    }
  }

  /**
   * A stub to allow clients to do asynchronous rpc calls to service ProgressService.
   * <pre>
   * ProgressService: learning progress, ratings and the user's own data.
   * </pre>
   */
  public static final class ProgressServiceStub
      extends io.grpc.stub.AbstractAsyncStub<ProgressServiceStub> {
    private ProgressServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ProgressServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new ProgressServiceStub(channel, callOptions);
    }

    /**
     */
    public void getLearnProgress(chess.v1.Chess.GetLearnProgressRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Chess.GetLearnProgressResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetLearnProgressMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void completeLesson(chess.v1.Chess.CompleteLessonRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Chess.CompleteLessonResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCompleteLessonMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void getRatings(chess.v1.Chess.GetRatingsRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Chess.GetRatingsResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetRatingsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * GetStats is the progress page: results, rating history, weak themes, activity and badges (the account itself, not a kid).
     * </pre>
     */
    public void getStats(chess.v1.Chess.GetStatsRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Chess.GetStatsResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetStatsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * ExportMyData returns everything kept about the user as JSON.
     * </pre>
     */
    public void exportMyData(chess.v1.Chess.ExportMyDataRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Chess.ExportMyDataResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getExportMyDataMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * EraseMyData deletes the user's chess data (idempotent). Games with another player are anonymised for the opponent.
     * </pre>
     */
    public void eraseMyData(chess.v1.Chess.EraseMyDataRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Chess.EraseMyDataResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getEraseMyDataMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   * A stub to allow clients to do synchronous rpc calls to service ProgressService.
   * <pre>
   * ProgressService: learning progress, ratings and the user's own data.
   * </pre>
   */
  public static final class ProgressServiceBlockingStub
      extends io.grpc.stub.AbstractBlockingStub<ProgressServiceBlockingStub> {
    private ProgressServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ProgressServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new ProgressServiceBlockingStub(channel, callOptions);
    }

    /**
     */
    public chess.v1.Chess.GetLearnProgressResponse getLearnProgress(chess.v1.Chess.GetLearnProgressRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetLearnProgressMethod(), getCallOptions(), request);
    }

    /**
     */
    public chess.v1.Chess.CompleteLessonResponse completeLesson(chess.v1.Chess.CompleteLessonRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCompleteLessonMethod(), getCallOptions(), request);
    }

    /**
     */
    public chess.v1.Chess.GetRatingsResponse getRatings(chess.v1.Chess.GetRatingsRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetRatingsMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * GetStats is the progress page: results, rating history, weak themes, activity and badges (the account itself, not a kid).
     * </pre>
     */
    public chess.v1.Chess.GetStatsResponse getStats(chess.v1.Chess.GetStatsRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetStatsMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * ExportMyData returns everything kept about the user as JSON.
     * </pre>
     */
    public chess.v1.Chess.ExportMyDataResponse exportMyData(chess.v1.Chess.ExportMyDataRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getExportMyDataMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * EraseMyData deletes the user's chess data (idempotent). Games with another player are anonymised for the opponent.
     * </pre>
     */
    public chess.v1.Chess.EraseMyDataResponse eraseMyData(chess.v1.Chess.EraseMyDataRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getEraseMyDataMethod(), getCallOptions(), request);
    }
  }

  /**
   * A stub to allow clients to do ListenableFuture-style rpc calls to service ProgressService.
   * <pre>
   * ProgressService: learning progress, ratings and the user's own data.
   * </pre>
   */
  public static final class ProgressServiceFutureStub
      extends io.grpc.stub.AbstractFutureStub<ProgressServiceFutureStub> {
    private ProgressServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ProgressServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new ProgressServiceFutureStub(channel, callOptions);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<chess.v1.Chess.GetLearnProgressResponse> getLearnProgress(
        chess.v1.Chess.GetLearnProgressRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetLearnProgressMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<chess.v1.Chess.CompleteLessonResponse> completeLesson(
        chess.v1.Chess.CompleteLessonRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCompleteLessonMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<chess.v1.Chess.GetRatingsResponse> getRatings(
        chess.v1.Chess.GetRatingsRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetRatingsMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * GetStats is the progress page: results, rating history, weak themes, activity and badges (the account itself, not a kid).
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<chess.v1.Chess.GetStatsResponse> getStats(
        chess.v1.Chess.GetStatsRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetStatsMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * ExportMyData returns everything kept about the user as JSON.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<chess.v1.Chess.ExportMyDataResponse> exportMyData(
        chess.v1.Chess.ExportMyDataRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getExportMyDataMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * EraseMyData deletes the user's chess data (idempotent). Games with another player are anonymised for the opponent.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<chess.v1.Chess.EraseMyDataResponse> eraseMyData(
        chess.v1.Chess.EraseMyDataRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getEraseMyDataMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_GET_LEARN_PROGRESS = 0;
  private static final int METHODID_COMPLETE_LESSON = 1;
  private static final int METHODID_GET_RATINGS = 2;
  private static final int METHODID_GET_STATS = 3;
  private static final int METHODID_EXPORT_MY_DATA = 4;
  private static final int METHODID_ERASE_MY_DATA = 5;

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
        case METHODID_GET_LEARN_PROGRESS:
          serviceImpl.getLearnProgress((chess.v1.Chess.GetLearnProgressRequest) request,
              (io.grpc.stub.StreamObserver<chess.v1.Chess.GetLearnProgressResponse>) responseObserver);
          break;
        case METHODID_COMPLETE_LESSON:
          serviceImpl.completeLesson((chess.v1.Chess.CompleteLessonRequest) request,
              (io.grpc.stub.StreamObserver<chess.v1.Chess.CompleteLessonResponse>) responseObserver);
          break;
        case METHODID_GET_RATINGS:
          serviceImpl.getRatings((chess.v1.Chess.GetRatingsRequest) request,
              (io.grpc.stub.StreamObserver<chess.v1.Chess.GetRatingsResponse>) responseObserver);
          break;
        case METHODID_GET_STATS:
          serviceImpl.getStats((chess.v1.Chess.GetStatsRequest) request,
              (io.grpc.stub.StreamObserver<chess.v1.Chess.GetStatsResponse>) responseObserver);
          break;
        case METHODID_EXPORT_MY_DATA:
          serviceImpl.exportMyData((chess.v1.Chess.ExportMyDataRequest) request,
              (io.grpc.stub.StreamObserver<chess.v1.Chess.ExportMyDataResponse>) responseObserver);
          break;
        case METHODID_ERASE_MY_DATA:
          serviceImpl.eraseMyData((chess.v1.Chess.EraseMyDataRequest) request,
              (io.grpc.stub.StreamObserver<chess.v1.Chess.EraseMyDataResponse>) responseObserver);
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
          getGetLearnProgressMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              chess.v1.Chess.GetLearnProgressRequest,
              chess.v1.Chess.GetLearnProgressResponse>(
                service, METHODID_GET_LEARN_PROGRESS)))
        .addMethod(
          getCompleteLessonMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              chess.v1.Chess.CompleteLessonRequest,
              chess.v1.Chess.CompleteLessonResponse>(
                service, METHODID_COMPLETE_LESSON)))
        .addMethod(
          getGetRatingsMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              chess.v1.Chess.GetRatingsRequest,
              chess.v1.Chess.GetRatingsResponse>(
                service, METHODID_GET_RATINGS)))
        .addMethod(
          getGetStatsMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              chess.v1.Chess.GetStatsRequest,
              chess.v1.Chess.GetStatsResponse>(
                service, METHODID_GET_STATS)))
        .addMethod(
          getExportMyDataMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              chess.v1.Chess.ExportMyDataRequest,
              chess.v1.Chess.ExportMyDataResponse>(
                service, METHODID_EXPORT_MY_DATA)))
        .addMethod(
          getEraseMyDataMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              chess.v1.Chess.EraseMyDataRequest,
              chess.v1.Chess.EraseMyDataResponse>(
                service, METHODID_ERASE_MY_DATA)))
        .build();
  }

  private static abstract class ProgressServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    ProgressServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return chess.v1.Chess.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("ProgressService");
    }
  }

  private static final class ProgressServiceFileDescriptorSupplier
      extends ProgressServiceBaseDescriptorSupplier {
    ProgressServiceFileDescriptorSupplier() {}
  }

  private static final class ProgressServiceMethodDescriptorSupplier
      extends ProgressServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final java.lang.String methodName;

    ProgressServiceMethodDescriptorSupplier(java.lang.String methodName) {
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
      synchronized (ProgressServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new ProgressServiceFileDescriptorSupplier())
              .addMethod(getGetLearnProgressMethod())
              .addMethod(getCompleteLessonMethod())
              .addMethod(getGetRatingsMethod())
              .addMethod(getGetStatsMethod())
              .addMethod(getExportMyDataMethod())
              .addMethod(getEraseMyDataMethod())
              .build();
        }
      }
    }
    return result;
  }
}
