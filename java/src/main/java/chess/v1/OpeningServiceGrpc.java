package chess.v1;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 * <pre>
 * OpeningService: the opening trainer, a repertoire of main lines with spaced repetition.
 * </pre>
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.69.1)",
    comments = "Source: chess/v1/community.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class OpeningServiceGrpc {

  private OpeningServiceGrpc() {}

  public static final java.lang.String SERVICE_NAME = "chess.v1.OpeningService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<chess.v1.Community.ListOpeningsRequest,
      chess.v1.Community.ListOpeningsResponse> getListOpeningsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListOpenings",
      requestType = chess.v1.Community.ListOpeningsRequest.class,
      responseType = chess.v1.Community.ListOpeningsResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<chess.v1.Community.ListOpeningsRequest,
      chess.v1.Community.ListOpeningsResponse> getListOpeningsMethod() {
    io.grpc.MethodDescriptor<chess.v1.Community.ListOpeningsRequest, chess.v1.Community.ListOpeningsResponse> getListOpeningsMethod;
    if ((getListOpeningsMethod = OpeningServiceGrpc.getListOpeningsMethod) == null) {
      synchronized (OpeningServiceGrpc.class) {
        if ((getListOpeningsMethod = OpeningServiceGrpc.getListOpeningsMethod) == null) {
          OpeningServiceGrpc.getListOpeningsMethod = getListOpeningsMethod =
              io.grpc.MethodDescriptor.<chess.v1.Community.ListOpeningsRequest, chess.v1.Community.ListOpeningsResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListOpenings"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Community.ListOpeningsRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Community.ListOpeningsResponse.getDefaultInstance()))
              .setSchemaDescriptor(new OpeningServiceMethodDescriptorSupplier("ListOpenings"))
              .build();
        }
      }
    }
    return getListOpeningsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<chess.v1.Community.ReviewOpeningRequest,
      chess.v1.Community.ReviewOpeningResponse> getReviewOpeningMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ReviewOpening",
      requestType = chess.v1.Community.ReviewOpeningRequest.class,
      responseType = chess.v1.Community.ReviewOpeningResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<chess.v1.Community.ReviewOpeningRequest,
      chess.v1.Community.ReviewOpeningResponse> getReviewOpeningMethod() {
    io.grpc.MethodDescriptor<chess.v1.Community.ReviewOpeningRequest, chess.v1.Community.ReviewOpeningResponse> getReviewOpeningMethod;
    if ((getReviewOpeningMethod = OpeningServiceGrpc.getReviewOpeningMethod) == null) {
      synchronized (OpeningServiceGrpc.class) {
        if ((getReviewOpeningMethod = OpeningServiceGrpc.getReviewOpeningMethod) == null) {
          OpeningServiceGrpc.getReviewOpeningMethod = getReviewOpeningMethod =
              io.grpc.MethodDescriptor.<chess.v1.Community.ReviewOpeningRequest, chess.v1.Community.ReviewOpeningResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ReviewOpening"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Community.ReviewOpeningRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Community.ReviewOpeningResponse.getDefaultInstance()))
              .setSchemaDescriptor(new OpeningServiceMethodDescriptorSupplier("ReviewOpening"))
              .build();
        }
      }
    }
    return getReviewOpeningMethod;
  }

  private static volatile io.grpc.MethodDescriptor<chess.v1.Community.GetRepertoireRequest,
      chess.v1.Community.GetRepertoireResponse> getGetRepertoireMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetRepertoire",
      requestType = chess.v1.Community.GetRepertoireRequest.class,
      responseType = chess.v1.Community.GetRepertoireResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<chess.v1.Community.GetRepertoireRequest,
      chess.v1.Community.GetRepertoireResponse> getGetRepertoireMethod() {
    io.grpc.MethodDescriptor<chess.v1.Community.GetRepertoireRequest, chess.v1.Community.GetRepertoireResponse> getGetRepertoireMethod;
    if ((getGetRepertoireMethod = OpeningServiceGrpc.getGetRepertoireMethod) == null) {
      synchronized (OpeningServiceGrpc.class) {
        if ((getGetRepertoireMethod = OpeningServiceGrpc.getGetRepertoireMethod) == null) {
          OpeningServiceGrpc.getGetRepertoireMethod = getGetRepertoireMethod =
              io.grpc.MethodDescriptor.<chess.v1.Community.GetRepertoireRequest, chess.v1.Community.GetRepertoireResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetRepertoire"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Community.GetRepertoireRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Community.GetRepertoireResponse.getDefaultInstance()))
              .setSchemaDescriptor(new OpeningServiceMethodDescriptorSupplier("GetRepertoire"))
              .build();
        }
      }
    }
    return getGetRepertoireMethod;
  }

  private static volatile io.grpc.MethodDescriptor<chess.v1.Community.SetRepertoireLineRequest,
      chess.v1.Community.SetRepertoireLineResponse> getSetRepertoireLineMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "SetRepertoireLine",
      requestType = chess.v1.Community.SetRepertoireLineRequest.class,
      responseType = chess.v1.Community.SetRepertoireLineResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<chess.v1.Community.SetRepertoireLineRequest,
      chess.v1.Community.SetRepertoireLineResponse> getSetRepertoireLineMethod() {
    io.grpc.MethodDescriptor<chess.v1.Community.SetRepertoireLineRequest, chess.v1.Community.SetRepertoireLineResponse> getSetRepertoireLineMethod;
    if ((getSetRepertoireLineMethod = OpeningServiceGrpc.getSetRepertoireLineMethod) == null) {
      synchronized (OpeningServiceGrpc.class) {
        if ((getSetRepertoireLineMethod = OpeningServiceGrpc.getSetRepertoireLineMethod) == null) {
          OpeningServiceGrpc.getSetRepertoireLineMethod = getSetRepertoireLineMethod =
              io.grpc.MethodDescriptor.<chess.v1.Community.SetRepertoireLineRequest, chess.v1.Community.SetRepertoireLineResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "SetRepertoireLine"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Community.SetRepertoireLineRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Community.SetRepertoireLineResponse.getDefaultInstance()))
              .setSchemaDescriptor(new OpeningServiceMethodDescriptorSupplier("SetRepertoireLine"))
              .build();
        }
      }
    }
    return getSetRepertoireLineMethod;
  }

  private static volatile io.grpc.MethodDescriptor<chess.v1.Community.SetMoveNoteRequest,
      chess.v1.Community.SetMoveNoteResponse> getSetMoveNoteMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "SetMoveNote",
      requestType = chess.v1.Community.SetMoveNoteRequest.class,
      responseType = chess.v1.Community.SetMoveNoteResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<chess.v1.Community.SetMoveNoteRequest,
      chess.v1.Community.SetMoveNoteResponse> getSetMoveNoteMethod() {
    io.grpc.MethodDescriptor<chess.v1.Community.SetMoveNoteRequest, chess.v1.Community.SetMoveNoteResponse> getSetMoveNoteMethod;
    if ((getSetMoveNoteMethod = OpeningServiceGrpc.getSetMoveNoteMethod) == null) {
      synchronized (OpeningServiceGrpc.class) {
        if ((getSetMoveNoteMethod = OpeningServiceGrpc.getSetMoveNoteMethod) == null) {
          OpeningServiceGrpc.getSetMoveNoteMethod = getSetMoveNoteMethod =
              io.grpc.MethodDescriptor.<chess.v1.Community.SetMoveNoteRequest, chess.v1.Community.SetMoveNoteResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "SetMoveNote"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Community.SetMoveNoteRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Community.SetMoveNoteResponse.getDefaultInstance()))
              .setSchemaDescriptor(new OpeningServiceMethodDescriptorSupplier("SetMoveNote"))
              .build();
        }
      }
    }
    return getSetMoveNoteMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static OpeningServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<OpeningServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<OpeningServiceStub>() {
        @java.lang.Override
        public OpeningServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new OpeningServiceStub(channel, callOptions);
        }
      };
    return OpeningServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static OpeningServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<OpeningServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<OpeningServiceBlockingStub>() {
        @java.lang.Override
        public OpeningServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new OpeningServiceBlockingStub(channel, callOptions);
        }
      };
    return OpeningServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static OpeningServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<OpeningServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<OpeningServiceFutureStub>() {
        @java.lang.Override
        public OpeningServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new OpeningServiceFutureStub(channel, callOptions);
        }
      };
    return OpeningServiceFutureStub.newStub(factory, channel);
  }

  /**
   * <pre>
   * OpeningService: the opening trainer, a repertoire of main lines with spaced repetition.
   * </pre>
   */
  public interface AsyncService {

    /**
     * <pre>
     * ListOpenings returns the repertoire with the progress of the active profile.
     * </pre>
     */
    default void listOpenings(chess.v1.Community.ListOpeningsRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Community.ListOpeningsResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListOpeningsMethod(), responseObserver);
    }

    /**
     * <pre>
     * ReviewOpening records one run of a line (perfect = no mistake) and schedules the next review.
     * </pre>
     */
    default void reviewOpening(chess.v1.Community.ReviewOpeningRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Community.ReviewOpeningResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getReviewOpeningMethod(), responseObserver);
    }

    /**
     * <pre>
     * GetRepertoire returns My Repertoire: the lines the learner kept, each with its progress, its two statuses, its notes,
     * and the summary the progress ring shows.
     * </pre>
     */
    default void getRepertoire(chess.v1.Community.GetRepertoireRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Community.GetRepertoireResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetRepertoireMethod(), responseObserver);
    }

    /**
     * <pre>
     * SetRepertoireLine adds a line to My Repertoire, removes it (its notes go with it) or stars it; it answers with the
     * whole repertoire.
     * </pre>
     */
    default void setRepertoireLine(chess.v1.Community.SetRepertoireLineRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Community.SetRepertoireLineResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getSetRepertoireLineMethod(), responseObserver);
    }

    /**
     * <pre>
     * SetMoveNote writes the note and the mark of one move of a line; an empty note and mark deletes them.
     * </pre>
     */
    default void setMoveNote(chess.v1.Community.SetMoveNoteRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Community.SetMoveNoteResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getSetMoveNoteMethod(), responseObserver);
    }
  }

  /**
   * Base class for the server implementation of the service OpeningService.
   * <pre>
   * OpeningService: the opening trainer, a repertoire of main lines with spaced repetition.
   * </pre>
   */
  public static abstract class OpeningServiceImplBase
      implements io.grpc.BindableService, AsyncService {

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return OpeningServiceGrpc.bindService(this);
    }
  }

  /**
   * A stub to allow clients to do asynchronous rpc calls to service OpeningService.
   * <pre>
   * OpeningService: the opening trainer, a repertoire of main lines with spaced repetition.
   * </pre>
   */
  public static final class OpeningServiceStub
      extends io.grpc.stub.AbstractAsyncStub<OpeningServiceStub> {
    private OpeningServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected OpeningServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new OpeningServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * ListOpenings returns the repertoire with the progress of the active profile.
     * </pre>
     */
    public void listOpenings(chess.v1.Community.ListOpeningsRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Community.ListOpeningsResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListOpeningsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * ReviewOpening records one run of a line (perfect = no mistake) and schedules the next review.
     * </pre>
     */
    public void reviewOpening(chess.v1.Community.ReviewOpeningRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Community.ReviewOpeningResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getReviewOpeningMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * GetRepertoire returns My Repertoire: the lines the learner kept, each with its progress, its two statuses, its notes,
     * and the summary the progress ring shows.
     * </pre>
     */
    public void getRepertoire(chess.v1.Community.GetRepertoireRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Community.GetRepertoireResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetRepertoireMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * SetRepertoireLine adds a line to My Repertoire, removes it (its notes go with it) or stars it; it answers with the
     * whole repertoire.
     * </pre>
     */
    public void setRepertoireLine(chess.v1.Community.SetRepertoireLineRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Community.SetRepertoireLineResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getSetRepertoireLineMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * SetMoveNote writes the note and the mark of one move of a line; an empty note and mark deletes them.
     * </pre>
     */
    public void setMoveNote(chess.v1.Community.SetMoveNoteRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Community.SetMoveNoteResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getSetMoveNoteMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   * A stub to allow clients to do synchronous rpc calls to service OpeningService.
   * <pre>
   * OpeningService: the opening trainer, a repertoire of main lines with spaced repetition.
   * </pre>
   */
  public static final class OpeningServiceBlockingStub
      extends io.grpc.stub.AbstractBlockingStub<OpeningServiceBlockingStub> {
    private OpeningServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected OpeningServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new OpeningServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * ListOpenings returns the repertoire with the progress of the active profile.
     * </pre>
     */
    public chess.v1.Community.ListOpeningsResponse listOpenings(chess.v1.Community.ListOpeningsRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListOpeningsMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * ReviewOpening records one run of a line (perfect = no mistake) and schedules the next review.
     * </pre>
     */
    public chess.v1.Community.ReviewOpeningResponse reviewOpening(chess.v1.Community.ReviewOpeningRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getReviewOpeningMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * GetRepertoire returns My Repertoire: the lines the learner kept, each with its progress, its two statuses, its notes,
     * and the summary the progress ring shows.
     * </pre>
     */
    public chess.v1.Community.GetRepertoireResponse getRepertoire(chess.v1.Community.GetRepertoireRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetRepertoireMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * SetRepertoireLine adds a line to My Repertoire, removes it (its notes go with it) or stars it; it answers with the
     * whole repertoire.
     * </pre>
     */
    public chess.v1.Community.SetRepertoireLineResponse setRepertoireLine(chess.v1.Community.SetRepertoireLineRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getSetRepertoireLineMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * SetMoveNote writes the note and the mark of one move of a line; an empty note and mark deletes them.
     * </pre>
     */
    public chess.v1.Community.SetMoveNoteResponse setMoveNote(chess.v1.Community.SetMoveNoteRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getSetMoveNoteMethod(), getCallOptions(), request);
    }
  }

  /**
   * A stub to allow clients to do ListenableFuture-style rpc calls to service OpeningService.
   * <pre>
   * OpeningService: the opening trainer, a repertoire of main lines with spaced repetition.
   * </pre>
   */
  public static final class OpeningServiceFutureStub
      extends io.grpc.stub.AbstractFutureStub<OpeningServiceFutureStub> {
    private OpeningServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected OpeningServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new OpeningServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * ListOpenings returns the repertoire with the progress of the active profile.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<chess.v1.Community.ListOpeningsResponse> listOpenings(
        chess.v1.Community.ListOpeningsRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListOpeningsMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * ReviewOpening records one run of a line (perfect = no mistake) and schedules the next review.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<chess.v1.Community.ReviewOpeningResponse> reviewOpening(
        chess.v1.Community.ReviewOpeningRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getReviewOpeningMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * GetRepertoire returns My Repertoire: the lines the learner kept, each with its progress, its two statuses, its notes,
     * and the summary the progress ring shows.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<chess.v1.Community.GetRepertoireResponse> getRepertoire(
        chess.v1.Community.GetRepertoireRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetRepertoireMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * SetRepertoireLine adds a line to My Repertoire, removes it (its notes go with it) or stars it; it answers with the
     * whole repertoire.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<chess.v1.Community.SetRepertoireLineResponse> setRepertoireLine(
        chess.v1.Community.SetRepertoireLineRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getSetRepertoireLineMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * SetMoveNote writes the note and the mark of one move of a line; an empty note and mark deletes them.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<chess.v1.Community.SetMoveNoteResponse> setMoveNote(
        chess.v1.Community.SetMoveNoteRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getSetMoveNoteMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_LIST_OPENINGS = 0;
  private static final int METHODID_REVIEW_OPENING = 1;
  private static final int METHODID_GET_REPERTOIRE = 2;
  private static final int METHODID_SET_REPERTOIRE_LINE = 3;
  private static final int METHODID_SET_MOVE_NOTE = 4;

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
        case METHODID_LIST_OPENINGS:
          serviceImpl.listOpenings((chess.v1.Community.ListOpeningsRequest) request,
              (io.grpc.stub.StreamObserver<chess.v1.Community.ListOpeningsResponse>) responseObserver);
          break;
        case METHODID_REVIEW_OPENING:
          serviceImpl.reviewOpening((chess.v1.Community.ReviewOpeningRequest) request,
              (io.grpc.stub.StreamObserver<chess.v1.Community.ReviewOpeningResponse>) responseObserver);
          break;
        case METHODID_GET_REPERTOIRE:
          serviceImpl.getRepertoire((chess.v1.Community.GetRepertoireRequest) request,
              (io.grpc.stub.StreamObserver<chess.v1.Community.GetRepertoireResponse>) responseObserver);
          break;
        case METHODID_SET_REPERTOIRE_LINE:
          serviceImpl.setRepertoireLine((chess.v1.Community.SetRepertoireLineRequest) request,
              (io.grpc.stub.StreamObserver<chess.v1.Community.SetRepertoireLineResponse>) responseObserver);
          break;
        case METHODID_SET_MOVE_NOTE:
          serviceImpl.setMoveNote((chess.v1.Community.SetMoveNoteRequest) request,
              (io.grpc.stub.StreamObserver<chess.v1.Community.SetMoveNoteResponse>) responseObserver);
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
          getListOpeningsMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              chess.v1.Community.ListOpeningsRequest,
              chess.v1.Community.ListOpeningsResponse>(
                service, METHODID_LIST_OPENINGS)))
        .addMethod(
          getReviewOpeningMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              chess.v1.Community.ReviewOpeningRequest,
              chess.v1.Community.ReviewOpeningResponse>(
                service, METHODID_REVIEW_OPENING)))
        .addMethod(
          getGetRepertoireMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              chess.v1.Community.GetRepertoireRequest,
              chess.v1.Community.GetRepertoireResponse>(
                service, METHODID_GET_REPERTOIRE)))
        .addMethod(
          getSetRepertoireLineMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              chess.v1.Community.SetRepertoireLineRequest,
              chess.v1.Community.SetRepertoireLineResponse>(
                service, METHODID_SET_REPERTOIRE_LINE)))
        .addMethod(
          getSetMoveNoteMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              chess.v1.Community.SetMoveNoteRequest,
              chess.v1.Community.SetMoveNoteResponse>(
                service, METHODID_SET_MOVE_NOTE)))
        .build();
  }

  private static abstract class OpeningServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    OpeningServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return chess.v1.Community.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("OpeningService");
    }
  }

  private static final class OpeningServiceFileDescriptorSupplier
      extends OpeningServiceBaseDescriptorSupplier {
    OpeningServiceFileDescriptorSupplier() {}
  }

  private static final class OpeningServiceMethodDescriptorSupplier
      extends OpeningServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final java.lang.String methodName;

    OpeningServiceMethodDescriptorSupplier(java.lang.String methodName) {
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
      synchronized (OpeningServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new OpeningServiceFileDescriptorSupplier())
              .addMethod(getListOpeningsMethod())
              .addMethod(getReviewOpeningMethod())
              .addMethod(getGetRepertoireMethod())
              .addMethod(getSetRepertoireLineMethod())
              .addMethod(getSetMoveNoteMethod())
              .build();
        }
      }
    }
    return result;
  }
}
