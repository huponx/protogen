package chess.v1;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 * <pre>
 * ContentService: what the Learn page teaches. Learners read the published documents; the administrator writes them.
 * A document is a lesson (steps), a topic (an ordered list of lessons) or a learning path (a level and an ordered list of
 * topics). Topics and paths refer to the others by id, so one lesson can be in many topics and one topic in many paths.
 * </pre>
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.69.1)",
    comments = "Source: chess/v1/community.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class ContentServiceGrpc {

  private ContentServiceGrpc() {}

  public static final java.lang.String SERVICE_NAME = "chess.v1.ContentService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<chess.v1.Community.ListContentRequest,
      chess.v1.Community.ListContentResponse> getListContentMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListContent",
      requestType = chess.v1.Community.ListContentRequest.class,
      responseType = chess.v1.Community.ListContentResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<chess.v1.Community.ListContentRequest,
      chess.v1.Community.ListContentResponse> getListContentMethod() {
    io.grpc.MethodDescriptor<chess.v1.Community.ListContentRequest, chess.v1.Community.ListContentResponse> getListContentMethod;
    if ((getListContentMethod = ContentServiceGrpc.getListContentMethod) == null) {
      synchronized (ContentServiceGrpc.class) {
        if ((getListContentMethod = ContentServiceGrpc.getListContentMethod) == null) {
          ContentServiceGrpc.getListContentMethod = getListContentMethod =
              io.grpc.MethodDescriptor.<chess.v1.Community.ListContentRequest, chess.v1.Community.ListContentResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListContent"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Community.ListContentRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Community.ListContentResponse.getDefaultInstance()))
              .setSchemaDescriptor(new ContentServiceMethodDescriptorSupplier("ListContent"))
              .build();
        }
      }
    }
    return getListContentMethod;
  }

  private static volatile io.grpc.MethodDescriptor<chess.v1.Community.ListContentAdminRequest,
      chess.v1.Community.ListContentAdminResponse> getListContentAdminMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListContentAdmin",
      requestType = chess.v1.Community.ListContentAdminRequest.class,
      responseType = chess.v1.Community.ListContentAdminResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<chess.v1.Community.ListContentAdminRequest,
      chess.v1.Community.ListContentAdminResponse> getListContentAdminMethod() {
    io.grpc.MethodDescriptor<chess.v1.Community.ListContentAdminRequest, chess.v1.Community.ListContentAdminResponse> getListContentAdminMethod;
    if ((getListContentAdminMethod = ContentServiceGrpc.getListContentAdminMethod) == null) {
      synchronized (ContentServiceGrpc.class) {
        if ((getListContentAdminMethod = ContentServiceGrpc.getListContentAdminMethod) == null) {
          ContentServiceGrpc.getListContentAdminMethod = getListContentAdminMethod =
              io.grpc.MethodDescriptor.<chess.v1.Community.ListContentAdminRequest, chess.v1.Community.ListContentAdminResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListContentAdmin"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Community.ListContentAdminRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Community.ListContentAdminResponse.getDefaultInstance()))
              .setSchemaDescriptor(new ContentServiceMethodDescriptorSupplier("ListContentAdmin"))
              .build();
        }
      }
    }
    return getListContentAdminMethod;
  }

  private static volatile io.grpc.MethodDescriptor<chess.v1.Community.ListBadgesRequest,
      chess.v1.Community.ListBadgesResponse> getListBadgesMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListBadges",
      requestType = chess.v1.Community.ListBadgesRequest.class,
      responseType = chess.v1.Community.ListBadgesResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<chess.v1.Community.ListBadgesRequest,
      chess.v1.Community.ListBadgesResponse> getListBadgesMethod() {
    io.grpc.MethodDescriptor<chess.v1.Community.ListBadgesRequest, chess.v1.Community.ListBadgesResponse> getListBadgesMethod;
    if ((getListBadgesMethod = ContentServiceGrpc.getListBadgesMethod) == null) {
      synchronized (ContentServiceGrpc.class) {
        if ((getListBadgesMethod = ContentServiceGrpc.getListBadgesMethod) == null) {
          ContentServiceGrpc.getListBadgesMethod = getListBadgesMethod =
              io.grpc.MethodDescriptor.<chess.v1.Community.ListBadgesRequest, chess.v1.Community.ListBadgesResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListBadges"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Community.ListBadgesRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Community.ListBadgesResponse.getDefaultInstance()))
              .setSchemaDescriptor(new ContentServiceMethodDescriptorSupplier("ListBadges"))
              .build();
        }
      }
    }
    return getListBadgesMethod;
  }

  private static volatile io.grpc.MethodDescriptor<chess.v1.Community.SaveBadgeRequest,
      chess.v1.Community.SaveBadgeResponse> getSaveBadgeMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "SaveBadge",
      requestType = chess.v1.Community.SaveBadgeRequest.class,
      responseType = chess.v1.Community.SaveBadgeResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<chess.v1.Community.SaveBadgeRequest,
      chess.v1.Community.SaveBadgeResponse> getSaveBadgeMethod() {
    io.grpc.MethodDescriptor<chess.v1.Community.SaveBadgeRequest, chess.v1.Community.SaveBadgeResponse> getSaveBadgeMethod;
    if ((getSaveBadgeMethod = ContentServiceGrpc.getSaveBadgeMethod) == null) {
      synchronized (ContentServiceGrpc.class) {
        if ((getSaveBadgeMethod = ContentServiceGrpc.getSaveBadgeMethod) == null) {
          ContentServiceGrpc.getSaveBadgeMethod = getSaveBadgeMethod =
              io.grpc.MethodDescriptor.<chess.v1.Community.SaveBadgeRequest, chess.v1.Community.SaveBadgeResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "SaveBadge"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Community.SaveBadgeRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Community.SaveBadgeResponse.getDefaultInstance()))
              .setSchemaDescriptor(new ContentServiceMethodDescriptorSupplier("SaveBadge"))
              .build();
        }
      }
    }
    return getSaveBadgeMethod;
  }

  private static volatile io.grpc.MethodDescriptor<chess.v1.Community.SaveContentRequest,
      chess.v1.Community.SaveContentResponse> getSaveContentMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "SaveContent",
      requestType = chess.v1.Community.SaveContentRequest.class,
      responseType = chess.v1.Community.SaveContentResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<chess.v1.Community.SaveContentRequest,
      chess.v1.Community.SaveContentResponse> getSaveContentMethod() {
    io.grpc.MethodDescriptor<chess.v1.Community.SaveContentRequest, chess.v1.Community.SaveContentResponse> getSaveContentMethod;
    if ((getSaveContentMethod = ContentServiceGrpc.getSaveContentMethod) == null) {
      synchronized (ContentServiceGrpc.class) {
        if ((getSaveContentMethod = ContentServiceGrpc.getSaveContentMethod) == null) {
          ContentServiceGrpc.getSaveContentMethod = getSaveContentMethod =
              io.grpc.MethodDescriptor.<chess.v1.Community.SaveContentRequest, chess.v1.Community.SaveContentResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "SaveContent"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Community.SaveContentRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Community.SaveContentResponse.getDefaultInstance()))
              .setSchemaDescriptor(new ContentServiceMethodDescriptorSupplier("SaveContent"))
              .build();
        }
      }
    }
    return getSaveContentMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static ContentServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<ContentServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<ContentServiceStub>() {
        @java.lang.Override
        public ContentServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new ContentServiceStub(channel, callOptions);
        }
      };
    return ContentServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static ContentServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<ContentServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<ContentServiceBlockingStub>() {
        @java.lang.Override
        public ContentServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new ContentServiceBlockingStub(channel, callOptions);
        }
      };
    return ContentServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static ContentServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<ContentServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<ContentServiceFutureStub>() {
        @java.lang.Override
        public ContentServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new ContentServiceFutureStub(channel, callOptions);
        }
      };
    return ContentServiceFutureStub.newStub(factory, channel);
  }

  /**
   * <pre>
   * ContentService: what the Learn page teaches. Learners read the published documents; the administrator writes them.
   * A document is a lesson (steps), a topic (an ordered list of lessons) or a learning path (a level and an ordered list of
   * topics). Topics and paths refer to the others by id, so one lesson can be in many topics and one topic in many paths.
   * </pre>
   */
  public interface AsyncService {

    /**
     * <pre>
     * ListContent returns the published (not archived) documents of every kind, in order.
     * </pre>
     */
    default void listContent(chess.v1.Community.ListContentRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Community.ListContentResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListContentMethod(), responseObserver);
    }

    /**
     * <pre>
     * ListContentAdmin returns every document, archived ones too.
     * </pre>
     */
    default void listContentAdmin(chess.v1.Community.ListContentAdminRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Community.ListContentAdminResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListContentAdminMethod(), responseObserver);
    }

    /**
     * <pre>
     * ListBadges returns the rules of every badge, retired ones too, and what the admin app may choose from.
     * </pre>
     */
    default void listBadges(chess.v1.Community.ListBadgesRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Community.ListBadgesResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListBadgesMethod(), responseObserver);
    }

    /**
     * <pre>
     * SaveBadge creates a badge (version 0) or replaces it (the version read, else the answer is a conflict).
     * </pre>
     */
    default void saveBadge(chess.v1.Community.SaveBadgeRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Community.SaveBadgeResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getSaveBadgeMethod(), responseObserver);
    }

    /**
     * <pre>
     * SaveContent creates a document (version 0) or replaces it (the version read, else the answer is a conflict).
     * </pre>
     */
    default void saveContent(chess.v1.Community.SaveContentRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Community.SaveContentResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getSaveContentMethod(), responseObserver);
    }
  }

  /**
   * Base class for the server implementation of the service ContentService.
   * <pre>
   * ContentService: what the Learn page teaches. Learners read the published documents; the administrator writes them.
   * A document is a lesson (steps), a topic (an ordered list of lessons) or a learning path (a level and an ordered list of
   * topics). Topics and paths refer to the others by id, so one lesson can be in many topics and one topic in many paths.
   * </pre>
   */
  public static abstract class ContentServiceImplBase
      implements io.grpc.BindableService, AsyncService {

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return ContentServiceGrpc.bindService(this);
    }
  }

  /**
   * A stub to allow clients to do asynchronous rpc calls to service ContentService.
   * <pre>
   * ContentService: what the Learn page teaches. Learners read the published documents; the administrator writes them.
   * A document is a lesson (steps), a topic (an ordered list of lessons) or a learning path (a level and an ordered list of
   * topics). Topics and paths refer to the others by id, so one lesson can be in many topics and one topic in many paths.
   * </pre>
   */
  public static final class ContentServiceStub
      extends io.grpc.stub.AbstractAsyncStub<ContentServiceStub> {
    private ContentServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ContentServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new ContentServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * ListContent returns the published (not archived) documents of every kind, in order.
     * </pre>
     */
    public void listContent(chess.v1.Community.ListContentRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Community.ListContentResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListContentMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * ListContentAdmin returns every document, archived ones too.
     * </pre>
     */
    public void listContentAdmin(chess.v1.Community.ListContentAdminRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Community.ListContentAdminResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListContentAdminMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * ListBadges returns the rules of every badge, retired ones too, and what the admin app may choose from.
     * </pre>
     */
    public void listBadges(chess.v1.Community.ListBadgesRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Community.ListBadgesResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListBadgesMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * SaveBadge creates a badge (version 0) or replaces it (the version read, else the answer is a conflict).
     * </pre>
     */
    public void saveBadge(chess.v1.Community.SaveBadgeRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Community.SaveBadgeResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getSaveBadgeMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * SaveContent creates a document (version 0) or replaces it (the version read, else the answer is a conflict).
     * </pre>
     */
    public void saveContent(chess.v1.Community.SaveContentRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Community.SaveContentResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getSaveContentMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   * A stub to allow clients to do synchronous rpc calls to service ContentService.
   * <pre>
   * ContentService: what the Learn page teaches. Learners read the published documents; the administrator writes them.
   * A document is a lesson (steps), a topic (an ordered list of lessons) or a learning path (a level and an ordered list of
   * topics). Topics and paths refer to the others by id, so one lesson can be in many topics and one topic in many paths.
   * </pre>
   */
  public static final class ContentServiceBlockingStub
      extends io.grpc.stub.AbstractBlockingStub<ContentServiceBlockingStub> {
    private ContentServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ContentServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new ContentServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * ListContent returns the published (not archived) documents of every kind, in order.
     * </pre>
     */
    public chess.v1.Community.ListContentResponse listContent(chess.v1.Community.ListContentRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListContentMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * ListContentAdmin returns every document, archived ones too.
     * </pre>
     */
    public chess.v1.Community.ListContentAdminResponse listContentAdmin(chess.v1.Community.ListContentAdminRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListContentAdminMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * ListBadges returns the rules of every badge, retired ones too, and what the admin app may choose from.
     * </pre>
     */
    public chess.v1.Community.ListBadgesResponse listBadges(chess.v1.Community.ListBadgesRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListBadgesMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * SaveBadge creates a badge (version 0) or replaces it (the version read, else the answer is a conflict).
     * </pre>
     */
    public chess.v1.Community.SaveBadgeResponse saveBadge(chess.v1.Community.SaveBadgeRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getSaveBadgeMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * SaveContent creates a document (version 0) or replaces it (the version read, else the answer is a conflict).
     * </pre>
     */
    public chess.v1.Community.SaveContentResponse saveContent(chess.v1.Community.SaveContentRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getSaveContentMethod(), getCallOptions(), request);
    }
  }

  /**
   * A stub to allow clients to do ListenableFuture-style rpc calls to service ContentService.
   * <pre>
   * ContentService: what the Learn page teaches. Learners read the published documents; the administrator writes them.
   * A document is a lesson (steps), a topic (an ordered list of lessons) or a learning path (a level and an ordered list of
   * topics). Topics and paths refer to the others by id, so one lesson can be in many topics and one topic in many paths.
   * </pre>
   */
  public static final class ContentServiceFutureStub
      extends io.grpc.stub.AbstractFutureStub<ContentServiceFutureStub> {
    private ContentServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ContentServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new ContentServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * ListContent returns the published (not archived) documents of every kind, in order.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<chess.v1.Community.ListContentResponse> listContent(
        chess.v1.Community.ListContentRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListContentMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * ListContentAdmin returns every document, archived ones too.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<chess.v1.Community.ListContentAdminResponse> listContentAdmin(
        chess.v1.Community.ListContentAdminRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListContentAdminMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * ListBadges returns the rules of every badge, retired ones too, and what the admin app may choose from.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<chess.v1.Community.ListBadgesResponse> listBadges(
        chess.v1.Community.ListBadgesRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListBadgesMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * SaveBadge creates a badge (version 0) or replaces it (the version read, else the answer is a conflict).
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<chess.v1.Community.SaveBadgeResponse> saveBadge(
        chess.v1.Community.SaveBadgeRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getSaveBadgeMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * SaveContent creates a document (version 0) or replaces it (the version read, else the answer is a conflict).
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<chess.v1.Community.SaveContentResponse> saveContent(
        chess.v1.Community.SaveContentRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getSaveContentMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_LIST_CONTENT = 0;
  private static final int METHODID_LIST_CONTENT_ADMIN = 1;
  private static final int METHODID_LIST_BADGES = 2;
  private static final int METHODID_SAVE_BADGE = 3;
  private static final int METHODID_SAVE_CONTENT = 4;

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
        case METHODID_LIST_CONTENT:
          serviceImpl.listContent((chess.v1.Community.ListContentRequest) request,
              (io.grpc.stub.StreamObserver<chess.v1.Community.ListContentResponse>) responseObserver);
          break;
        case METHODID_LIST_CONTENT_ADMIN:
          serviceImpl.listContentAdmin((chess.v1.Community.ListContentAdminRequest) request,
              (io.grpc.stub.StreamObserver<chess.v1.Community.ListContentAdminResponse>) responseObserver);
          break;
        case METHODID_LIST_BADGES:
          serviceImpl.listBadges((chess.v1.Community.ListBadgesRequest) request,
              (io.grpc.stub.StreamObserver<chess.v1.Community.ListBadgesResponse>) responseObserver);
          break;
        case METHODID_SAVE_BADGE:
          serviceImpl.saveBadge((chess.v1.Community.SaveBadgeRequest) request,
              (io.grpc.stub.StreamObserver<chess.v1.Community.SaveBadgeResponse>) responseObserver);
          break;
        case METHODID_SAVE_CONTENT:
          serviceImpl.saveContent((chess.v1.Community.SaveContentRequest) request,
              (io.grpc.stub.StreamObserver<chess.v1.Community.SaveContentResponse>) responseObserver);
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
          getListContentMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              chess.v1.Community.ListContentRequest,
              chess.v1.Community.ListContentResponse>(
                service, METHODID_LIST_CONTENT)))
        .addMethod(
          getListContentAdminMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              chess.v1.Community.ListContentAdminRequest,
              chess.v1.Community.ListContentAdminResponse>(
                service, METHODID_LIST_CONTENT_ADMIN)))
        .addMethod(
          getListBadgesMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              chess.v1.Community.ListBadgesRequest,
              chess.v1.Community.ListBadgesResponse>(
                service, METHODID_LIST_BADGES)))
        .addMethod(
          getSaveBadgeMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              chess.v1.Community.SaveBadgeRequest,
              chess.v1.Community.SaveBadgeResponse>(
                service, METHODID_SAVE_BADGE)))
        .addMethod(
          getSaveContentMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              chess.v1.Community.SaveContentRequest,
              chess.v1.Community.SaveContentResponse>(
                service, METHODID_SAVE_CONTENT)))
        .build();
  }

  private static abstract class ContentServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    ContentServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return chess.v1.Community.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("ContentService");
    }
  }

  private static final class ContentServiceFileDescriptorSupplier
      extends ContentServiceBaseDescriptorSupplier {
    ContentServiceFileDescriptorSupplier() {}
  }

  private static final class ContentServiceMethodDescriptorSupplier
      extends ContentServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final java.lang.String methodName;

    ContentServiceMethodDescriptorSupplier(java.lang.String methodName) {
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
      synchronized (ContentServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new ContentServiceFileDescriptorSupplier())
              .addMethod(getListContentMethod())
              .addMethod(getListContentAdminMethod())
              .addMethod(getListBadgesMethod())
              .addMethod(getSaveBadgeMethod())
              .addMethod(getSaveContentMethod())
              .build();
        }
      }
    }
    return result;
  }
}
