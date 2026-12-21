package utilities.v1;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 * <pre>
 * UtilitiesService keeps what the small apps (Rubik first) remember for a signed-in user, so it follows the user to
 * another device. It is a generic store: a record is named by app, kind and key and carries a JSON payload the service
 * does not interpret. The user is always the one of the token. The client keeps its own copy (offline first): it
 * pushes what it changed and pulls what changed on the server since the version it last saw.
 * </pre>
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.69.1)",
    comments = "Source: utilities/v1/utilities.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class UtilitiesServiceGrpc {

  private UtilitiesServiceGrpc() {}

  public static final java.lang.String SERVICE_NAME = "utilities.v1.UtilitiesService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<utilities.v1.Utilities.PushRecordsRequest,
      utilities.v1.Utilities.PushRecordsResponse> getPushRecordsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "PushRecords",
      requestType = utilities.v1.Utilities.PushRecordsRequest.class,
      responseType = utilities.v1.Utilities.PushRecordsResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<utilities.v1.Utilities.PushRecordsRequest,
      utilities.v1.Utilities.PushRecordsResponse> getPushRecordsMethod() {
    io.grpc.MethodDescriptor<utilities.v1.Utilities.PushRecordsRequest, utilities.v1.Utilities.PushRecordsResponse> getPushRecordsMethod;
    if ((getPushRecordsMethod = UtilitiesServiceGrpc.getPushRecordsMethod) == null) {
      synchronized (UtilitiesServiceGrpc.class) {
        if ((getPushRecordsMethod = UtilitiesServiceGrpc.getPushRecordsMethod) == null) {
          UtilitiesServiceGrpc.getPushRecordsMethod = getPushRecordsMethod =
              io.grpc.MethodDescriptor.<utilities.v1.Utilities.PushRecordsRequest, utilities.v1.Utilities.PushRecordsResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "PushRecords"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  utilities.v1.Utilities.PushRecordsRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  utilities.v1.Utilities.PushRecordsResponse.getDefaultInstance()))
              .setSchemaDescriptor(new UtilitiesServiceMethodDescriptorSupplier("PushRecords"))
              .build();
        }
      }
    }
    return getPushRecordsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<utilities.v1.Utilities.PullRecordsRequest,
      utilities.v1.Utilities.PullRecordsResponse> getPullRecordsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "PullRecords",
      requestType = utilities.v1.Utilities.PullRecordsRequest.class,
      responseType = utilities.v1.Utilities.PullRecordsResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<utilities.v1.Utilities.PullRecordsRequest,
      utilities.v1.Utilities.PullRecordsResponse> getPullRecordsMethod() {
    io.grpc.MethodDescriptor<utilities.v1.Utilities.PullRecordsRequest, utilities.v1.Utilities.PullRecordsResponse> getPullRecordsMethod;
    if ((getPullRecordsMethod = UtilitiesServiceGrpc.getPullRecordsMethod) == null) {
      synchronized (UtilitiesServiceGrpc.class) {
        if ((getPullRecordsMethod = UtilitiesServiceGrpc.getPullRecordsMethod) == null) {
          UtilitiesServiceGrpc.getPullRecordsMethod = getPullRecordsMethod =
              io.grpc.MethodDescriptor.<utilities.v1.Utilities.PullRecordsRequest, utilities.v1.Utilities.PullRecordsResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "PullRecords"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  utilities.v1.Utilities.PullRecordsRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  utilities.v1.Utilities.PullRecordsResponse.getDefaultInstance()))
              .setSchemaDescriptor(new UtilitiesServiceMethodDescriptorSupplier("PullRecords"))
              .build();
        }
      }
    }
    return getPullRecordsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<utilities.v1.Utilities.GetSummaryRequest,
      utilities.v1.Utilities.GetSummaryResponse> getGetSummaryMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetSummary",
      requestType = utilities.v1.Utilities.GetSummaryRequest.class,
      responseType = utilities.v1.Utilities.GetSummaryResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<utilities.v1.Utilities.GetSummaryRequest,
      utilities.v1.Utilities.GetSummaryResponse> getGetSummaryMethod() {
    io.grpc.MethodDescriptor<utilities.v1.Utilities.GetSummaryRequest, utilities.v1.Utilities.GetSummaryResponse> getGetSummaryMethod;
    if ((getGetSummaryMethod = UtilitiesServiceGrpc.getGetSummaryMethod) == null) {
      synchronized (UtilitiesServiceGrpc.class) {
        if ((getGetSummaryMethod = UtilitiesServiceGrpc.getGetSummaryMethod) == null) {
          UtilitiesServiceGrpc.getGetSummaryMethod = getGetSummaryMethod =
              io.grpc.MethodDescriptor.<utilities.v1.Utilities.GetSummaryRequest, utilities.v1.Utilities.GetSummaryResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetSummary"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  utilities.v1.Utilities.GetSummaryRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  utilities.v1.Utilities.GetSummaryResponse.getDefaultInstance()))
              .setSchemaDescriptor(new UtilitiesServiceMethodDescriptorSupplier("GetSummary"))
              .build();
        }
      }
    }
    return getGetSummaryMethod;
  }

  private static volatile io.grpc.MethodDescriptor<utilities.v1.Utilities.DeleteAppDataRequest,
      utilities.v1.Utilities.DeleteAppDataResponse> getDeleteAppDataMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "DeleteAppData",
      requestType = utilities.v1.Utilities.DeleteAppDataRequest.class,
      responseType = utilities.v1.Utilities.DeleteAppDataResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<utilities.v1.Utilities.DeleteAppDataRequest,
      utilities.v1.Utilities.DeleteAppDataResponse> getDeleteAppDataMethod() {
    io.grpc.MethodDescriptor<utilities.v1.Utilities.DeleteAppDataRequest, utilities.v1.Utilities.DeleteAppDataResponse> getDeleteAppDataMethod;
    if ((getDeleteAppDataMethod = UtilitiesServiceGrpc.getDeleteAppDataMethod) == null) {
      synchronized (UtilitiesServiceGrpc.class) {
        if ((getDeleteAppDataMethod = UtilitiesServiceGrpc.getDeleteAppDataMethod) == null) {
          UtilitiesServiceGrpc.getDeleteAppDataMethod = getDeleteAppDataMethod =
              io.grpc.MethodDescriptor.<utilities.v1.Utilities.DeleteAppDataRequest, utilities.v1.Utilities.DeleteAppDataResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "DeleteAppData"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  utilities.v1.Utilities.DeleteAppDataRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  utilities.v1.Utilities.DeleteAppDataResponse.getDefaultInstance()))
              .setSchemaDescriptor(new UtilitiesServiceMethodDescriptorSupplier("DeleteAppData"))
              .build();
        }
      }
    }
    return getDeleteAppDataMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static UtilitiesServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<UtilitiesServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<UtilitiesServiceStub>() {
        @java.lang.Override
        public UtilitiesServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new UtilitiesServiceStub(channel, callOptions);
        }
      };
    return UtilitiesServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static UtilitiesServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<UtilitiesServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<UtilitiesServiceBlockingStub>() {
        @java.lang.Override
        public UtilitiesServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new UtilitiesServiceBlockingStub(channel, callOptions);
        }
      };
    return UtilitiesServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static UtilitiesServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<UtilitiesServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<UtilitiesServiceFutureStub>() {
        @java.lang.Override
        public UtilitiesServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new UtilitiesServiceFutureStub(channel, callOptions);
        }
      };
    return UtilitiesServiceFutureStub.newStub(factory, channel);
  }

  /**
   * <pre>
   * UtilitiesService keeps what the small apps (Rubik first) remember for a signed-in user, so it follows the user to
   * another device. It is a generic store: a record is named by app, kind and key and carries a JSON payload the service
   * does not interpret. The user is always the one of the token. The client keeps its own copy (offline first): it
   * pushes what it changed and pulls what changed on the server since the version it last saw.
   * </pre>
   */
  public interface AsyncService {

    /**
     * <pre>
     * PushRecords saves the records the client changed. A record whose updated_at_ms is older than the stored one is
     * not applied (last writer wins) and comes back in `rejected`. Permission: utilities:record:write.
     * </pre>
     */
    default void pushRecords(utilities.v1.Utilities.PushRecordsRequest request,
        io.grpc.stub.StreamObserver<utilities.v1.Utilities.PushRecordsResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getPushRecordsMethod(), responseObserver);
    }

    /**
     * <pre>
     * PullRecords lists the records of an app that changed after `since_version`, oldest change first, in pages.
     * Deleted records come with deleted = true. Permission: utilities:record:read.
     * </pre>
     */
    default void pullRecords(utilities.v1.Utilities.PullRecordsRequest request,
        io.grpc.stub.StreamObserver<utilities.v1.Utilities.PullRecordsResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getPullRecordsMethod(), responseObserver);
    }

    /**
     * <pre>
     * GetSummary counts the live records of an app by kind. Permission: utilities:record:read.
     * </pre>
     */
    default void getSummary(utilities.v1.Utilities.GetSummaryRequest request,
        io.grpc.stub.StreamObserver<utilities.v1.Utilities.GetSummaryResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetSummaryMethod(), responseObserver);
    }

    /**
     * <pre>
     * DeleteAppData erases every record of an app for the user. Permission: utilities:record:write.
     * </pre>
     */
    default void deleteAppData(utilities.v1.Utilities.DeleteAppDataRequest request,
        io.grpc.stub.StreamObserver<utilities.v1.Utilities.DeleteAppDataResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDeleteAppDataMethod(), responseObserver);
    }
  }

  /**
   * Base class for the server implementation of the service UtilitiesService.
   * <pre>
   * UtilitiesService keeps what the small apps (Rubik first) remember for a signed-in user, so it follows the user to
   * another device. It is a generic store: a record is named by app, kind and key and carries a JSON payload the service
   * does not interpret. The user is always the one of the token. The client keeps its own copy (offline first): it
   * pushes what it changed and pulls what changed on the server since the version it last saw.
   * </pre>
   */
  public static abstract class UtilitiesServiceImplBase
      implements io.grpc.BindableService, AsyncService {

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return UtilitiesServiceGrpc.bindService(this);
    }
  }

  /**
   * A stub to allow clients to do asynchronous rpc calls to service UtilitiesService.
   * <pre>
   * UtilitiesService keeps what the small apps (Rubik first) remember for a signed-in user, so it follows the user to
   * another device. It is a generic store: a record is named by app, kind and key and carries a JSON payload the service
   * does not interpret. The user is always the one of the token. The client keeps its own copy (offline first): it
   * pushes what it changed and pulls what changed on the server since the version it last saw.
   * </pre>
   */
  public static final class UtilitiesServiceStub
      extends io.grpc.stub.AbstractAsyncStub<UtilitiesServiceStub> {
    private UtilitiesServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected UtilitiesServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new UtilitiesServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * PushRecords saves the records the client changed. A record whose updated_at_ms is older than the stored one is
     * not applied (last writer wins) and comes back in `rejected`. Permission: utilities:record:write.
     * </pre>
     */
    public void pushRecords(utilities.v1.Utilities.PushRecordsRequest request,
        io.grpc.stub.StreamObserver<utilities.v1.Utilities.PushRecordsResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getPushRecordsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * PullRecords lists the records of an app that changed after `since_version`, oldest change first, in pages.
     * Deleted records come with deleted = true. Permission: utilities:record:read.
     * </pre>
     */
    public void pullRecords(utilities.v1.Utilities.PullRecordsRequest request,
        io.grpc.stub.StreamObserver<utilities.v1.Utilities.PullRecordsResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getPullRecordsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * GetSummary counts the live records of an app by kind. Permission: utilities:record:read.
     * </pre>
     */
    public void getSummary(utilities.v1.Utilities.GetSummaryRequest request,
        io.grpc.stub.StreamObserver<utilities.v1.Utilities.GetSummaryResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetSummaryMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * DeleteAppData erases every record of an app for the user. Permission: utilities:record:write.
     * </pre>
     */
    public void deleteAppData(utilities.v1.Utilities.DeleteAppDataRequest request,
        io.grpc.stub.StreamObserver<utilities.v1.Utilities.DeleteAppDataResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDeleteAppDataMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   * A stub to allow clients to do synchronous rpc calls to service UtilitiesService.
   * <pre>
   * UtilitiesService keeps what the small apps (Rubik first) remember for a signed-in user, so it follows the user to
   * another device. It is a generic store: a record is named by app, kind and key and carries a JSON payload the service
   * does not interpret. The user is always the one of the token. The client keeps its own copy (offline first): it
   * pushes what it changed and pulls what changed on the server since the version it last saw.
   * </pre>
   */
  public static final class UtilitiesServiceBlockingStub
      extends io.grpc.stub.AbstractBlockingStub<UtilitiesServiceBlockingStub> {
    private UtilitiesServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected UtilitiesServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new UtilitiesServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * PushRecords saves the records the client changed. A record whose updated_at_ms is older than the stored one is
     * not applied (last writer wins) and comes back in `rejected`. Permission: utilities:record:write.
     * </pre>
     */
    public utilities.v1.Utilities.PushRecordsResponse pushRecords(utilities.v1.Utilities.PushRecordsRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getPushRecordsMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * PullRecords lists the records of an app that changed after `since_version`, oldest change first, in pages.
     * Deleted records come with deleted = true. Permission: utilities:record:read.
     * </pre>
     */
    public utilities.v1.Utilities.PullRecordsResponse pullRecords(utilities.v1.Utilities.PullRecordsRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getPullRecordsMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * GetSummary counts the live records of an app by kind. Permission: utilities:record:read.
     * </pre>
     */
    public utilities.v1.Utilities.GetSummaryResponse getSummary(utilities.v1.Utilities.GetSummaryRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetSummaryMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * DeleteAppData erases every record of an app for the user. Permission: utilities:record:write.
     * </pre>
     */
    public utilities.v1.Utilities.DeleteAppDataResponse deleteAppData(utilities.v1.Utilities.DeleteAppDataRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDeleteAppDataMethod(), getCallOptions(), request);
    }
  }

  /**
   * A stub to allow clients to do ListenableFuture-style rpc calls to service UtilitiesService.
   * <pre>
   * UtilitiesService keeps what the small apps (Rubik first) remember for a signed-in user, so it follows the user to
   * another device. It is a generic store: a record is named by app, kind and key and carries a JSON payload the service
   * does not interpret. The user is always the one of the token. The client keeps its own copy (offline first): it
   * pushes what it changed and pulls what changed on the server since the version it last saw.
   * </pre>
   */
  public static final class UtilitiesServiceFutureStub
      extends io.grpc.stub.AbstractFutureStub<UtilitiesServiceFutureStub> {
    private UtilitiesServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected UtilitiesServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new UtilitiesServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * PushRecords saves the records the client changed. A record whose updated_at_ms is older than the stored one is
     * not applied (last writer wins) and comes back in `rejected`. Permission: utilities:record:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<utilities.v1.Utilities.PushRecordsResponse> pushRecords(
        utilities.v1.Utilities.PushRecordsRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getPushRecordsMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * PullRecords lists the records of an app that changed after `since_version`, oldest change first, in pages.
     * Deleted records come with deleted = true. Permission: utilities:record:read.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<utilities.v1.Utilities.PullRecordsResponse> pullRecords(
        utilities.v1.Utilities.PullRecordsRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getPullRecordsMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * GetSummary counts the live records of an app by kind. Permission: utilities:record:read.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<utilities.v1.Utilities.GetSummaryResponse> getSummary(
        utilities.v1.Utilities.GetSummaryRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetSummaryMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * DeleteAppData erases every record of an app for the user. Permission: utilities:record:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<utilities.v1.Utilities.DeleteAppDataResponse> deleteAppData(
        utilities.v1.Utilities.DeleteAppDataRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getDeleteAppDataMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_PUSH_RECORDS = 0;
  private static final int METHODID_PULL_RECORDS = 1;
  private static final int METHODID_GET_SUMMARY = 2;
  private static final int METHODID_DELETE_APP_DATA = 3;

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
        case METHODID_PUSH_RECORDS:
          serviceImpl.pushRecords((utilities.v1.Utilities.PushRecordsRequest) request,
              (io.grpc.stub.StreamObserver<utilities.v1.Utilities.PushRecordsResponse>) responseObserver);
          break;
        case METHODID_PULL_RECORDS:
          serviceImpl.pullRecords((utilities.v1.Utilities.PullRecordsRequest) request,
              (io.grpc.stub.StreamObserver<utilities.v1.Utilities.PullRecordsResponse>) responseObserver);
          break;
        case METHODID_GET_SUMMARY:
          serviceImpl.getSummary((utilities.v1.Utilities.GetSummaryRequest) request,
              (io.grpc.stub.StreamObserver<utilities.v1.Utilities.GetSummaryResponse>) responseObserver);
          break;
        case METHODID_DELETE_APP_DATA:
          serviceImpl.deleteAppData((utilities.v1.Utilities.DeleteAppDataRequest) request,
              (io.grpc.stub.StreamObserver<utilities.v1.Utilities.DeleteAppDataResponse>) responseObserver);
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
          getPushRecordsMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              utilities.v1.Utilities.PushRecordsRequest,
              utilities.v1.Utilities.PushRecordsResponse>(
                service, METHODID_PUSH_RECORDS)))
        .addMethod(
          getPullRecordsMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              utilities.v1.Utilities.PullRecordsRequest,
              utilities.v1.Utilities.PullRecordsResponse>(
                service, METHODID_PULL_RECORDS)))
        .addMethod(
          getGetSummaryMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              utilities.v1.Utilities.GetSummaryRequest,
              utilities.v1.Utilities.GetSummaryResponse>(
                service, METHODID_GET_SUMMARY)))
        .addMethod(
          getDeleteAppDataMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              utilities.v1.Utilities.DeleteAppDataRequest,
              utilities.v1.Utilities.DeleteAppDataResponse>(
                service, METHODID_DELETE_APP_DATA)))
        .build();
  }

  private static abstract class UtilitiesServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    UtilitiesServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return utilities.v1.Utilities.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("UtilitiesService");
    }
  }

  private static final class UtilitiesServiceFileDescriptorSupplier
      extends UtilitiesServiceBaseDescriptorSupplier {
    UtilitiesServiceFileDescriptorSupplier() {}
  }

  private static final class UtilitiesServiceMethodDescriptorSupplier
      extends UtilitiesServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final java.lang.String methodName;

    UtilitiesServiceMethodDescriptorSupplier(java.lang.String methodName) {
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
      synchronized (UtilitiesServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new UtilitiesServiceFileDescriptorSupplier())
              .addMethod(getPushRecordsMethod())
              .addMethod(getPullRecordsMethod())
              .addMethod(getGetSummaryMethod())
              .addMethod(getDeleteAppDataMethod())
              .build();
        }
      }
    }
    return result;
  }
}
