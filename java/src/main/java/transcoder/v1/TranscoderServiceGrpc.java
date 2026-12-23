package transcoder.v1;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 * <pre>
 * TranscoderService turns a video somebody uploads into a small clip and a poster picture, or a recording into a small
 * AAC file (m4a). It is for other services
 * only, with a service token; a caller sees its own jobs and no other. It knows nothing of who may upload what, and it
 * holds no key of any bucket: the caller gives signed PUT links for the results.
 * A job: CreateJob answers a signed upload link for the browser of the user; the raw file is kept on the disk of the
 * node. PreparePreview (optional) makes a small copy a browser can play. StartJob says which part to cut (or, with
 * audio_put_url, that the file is audio) and where to write the results. GetJob tells how far it is. The raw file is removed when the job ends.
 * </pre>
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.69.1)",
    comments = "Source: transcoder/v1/transcoder.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class TranscoderServiceGrpc {

  private TranscoderServiceGrpc() {}

  public static final java.lang.String SERVICE_NAME = "transcoder.v1.TranscoderService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<transcoder.v1.Transcoder.CreateJobRequest,
      transcoder.v1.Transcoder.CreateJobResponse> getCreateJobMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CreateJob",
      requestType = transcoder.v1.Transcoder.CreateJobRequest.class,
      responseType = transcoder.v1.Transcoder.CreateJobResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<transcoder.v1.Transcoder.CreateJobRequest,
      transcoder.v1.Transcoder.CreateJobResponse> getCreateJobMethod() {
    io.grpc.MethodDescriptor<transcoder.v1.Transcoder.CreateJobRequest, transcoder.v1.Transcoder.CreateJobResponse> getCreateJobMethod;
    if ((getCreateJobMethod = TranscoderServiceGrpc.getCreateJobMethod) == null) {
      synchronized (TranscoderServiceGrpc.class) {
        if ((getCreateJobMethod = TranscoderServiceGrpc.getCreateJobMethod) == null) {
          TranscoderServiceGrpc.getCreateJobMethod = getCreateJobMethod =
              io.grpc.MethodDescriptor.<transcoder.v1.Transcoder.CreateJobRequest, transcoder.v1.Transcoder.CreateJobResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CreateJob"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  transcoder.v1.Transcoder.CreateJobRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  transcoder.v1.Transcoder.CreateJobResponse.getDefaultInstance()))
              .setSchemaDescriptor(new TranscoderServiceMethodDescriptorSupplier("CreateJob"))
              .build();
        }
      }
    }
    return getCreateJobMethod;
  }

  private static volatile io.grpc.MethodDescriptor<transcoder.v1.Transcoder.PreparePreviewRequest,
      transcoder.v1.Transcoder.PreparePreviewResponse> getPreparePreviewMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "PreparePreview",
      requestType = transcoder.v1.Transcoder.PreparePreviewRequest.class,
      responseType = transcoder.v1.Transcoder.PreparePreviewResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<transcoder.v1.Transcoder.PreparePreviewRequest,
      transcoder.v1.Transcoder.PreparePreviewResponse> getPreparePreviewMethod() {
    io.grpc.MethodDescriptor<transcoder.v1.Transcoder.PreparePreviewRequest, transcoder.v1.Transcoder.PreparePreviewResponse> getPreparePreviewMethod;
    if ((getPreparePreviewMethod = TranscoderServiceGrpc.getPreparePreviewMethod) == null) {
      synchronized (TranscoderServiceGrpc.class) {
        if ((getPreparePreviewMethod = TranscoderServiceGrpc.getPreparePreviewMethod) == null) {
          TranscoderServiceGrpc.getPreparePreviewMethod = getPreparePreviewMethod =
              io.grpc.MethodDescriptor.<transcoder.v1.Transcoder.PreparePreviewRequest, transcoder.v1.Transcoder.PreparePreviewResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "PreparePreview"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  transcoder.v1.Transcoder.PreparePreviewRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  transcoder.v1.Transcoder.PreparePreviewResponse.getDefaultInstance()))
              .setSchemaDescriptor(new TranscoderServiceMethodDescriptorSupplier("PreparePreview"))
              .build();
        }
      }
    }
    return getPreparePreviewMethod;
  }

  private static volatile io.grpc.MethodDescriptor<transcoder.v1.Transcoder.StartJobRequest,
      transcoder.v1.Transcoder.StartJobResponse> getStartJobMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "StartJob",
      requestType = transcoder.v1.Transcoder.StartJobRequest.class,
      responseType = transcoder.v1.Transcoder.StartJobResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<transcoder.v1.Transcoder.StartJobRequest,
      transcoder.v1.Transcoder.StartJobResponse> getStartJobMethod() {
    io.grpc.MethodDescriptor<transcoder.v1.Transcoder.StartJobRequest, transcoder.v1.Transcoder.StartJobResponse> getStartJobMethod;
    if ((getStartJobMethod = TranscoderServiceGrpc.getStartJobMethod) == null) {
      synchronized (TranscoderServiceGrpc.class) {
        if ((getStartJobMethod = TranscoderServiceGrpc.getStartJobMethod) == null) {
          TranscoderServiceGrpc.getStartJobMethod = getStartJobMethod =
              io.grpc.MethodDescriptor.<transcoder.v1.Transcoder.StartJobRequest, transcoder.v1.Transcoder.StartJobResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "StartJob"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  transcoder.v1.Transcoder.StartJobRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  transcoder.v1.Transcoder.StartJobResponse.getDefaultInstance()))
              .setSchemaDescriptor(new TranscoderServiceMethodDescriptorSupplier("StartJob"))
              .build();
        }
      }
    }
    return getStartJobMethod;
  }

  private static volatile io.grpc.MethodDescriptor<transcoder.v1.Transcoder.GetJobRequest,
      transcoder.v1.Transcoder.GetJobResponse> getGetJobMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetJob",
      requestType = transcoder.v1.Transcoder.GetJobRequest.class,
      responseType = transcoder.v1.Transcoder.GetJobResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<transcoder.v1.Transcoder.GetJobRequest,
      transcoder.v1.Transcoder.GetJobResponse> getGetJobMethod() {
    io.grpc.MethodDescriptor<transcoder.v1.Transcoder.GetJobRequest, transcoder.v1.Transcoder.GetJobResponse> getGetJobMethod;
    if ((getGetJobMethod = TranscoderServiceGrpc.getGetJobMethod) == null) {
      synchronized (TranscoderServiceGrpc.class) {
        if ((getGetJobMethod = TranscoderServiceGrpc.getGetJobMethod) == null) {
          TranscoderServiceGrpc.getGetJobMethod = getGetJobMethod =
              io.grpc.MethodDescriptor.<transcoder.v1.Transcoder.GetJobRequest, transcoder.v1.Transcoder.GetJobResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetJob"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  transcoder.v1.Transcoder.GetJobRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  transcoder.v1.Transcoder.GetJobResponse.getDefaultInstance()))
              .setSchemaDescriptor(new TranscoderServiceMethodDescriptorSupplier("GetJob"))
              .build();
        }
      }
    }
    return getGetJobMethod;
  }

  private static volatile io.grpc.MethodDescriptor<transcoder.v1.Transcoder.CancelJobRequest,
      transcoder.v1.Transcoder.CancelJobResponse> getCancelJobMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CancelJob",
      requestType = transcoder.v1.Transcoder.CancelJobRequest.class,
      responseType = transcoder.v1.Transcoder.CancelJobResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<transcoder.v1.Transcoder.CancelJobRequest,
      transcoder.v1.Transcoder.CancelJobResponse> getCancelJobMethod() {
    io.grpc.MethodDescriptor<transcoder.v1.Transcoder.CancelJobRequest, transcoder.v1.Transcoder.CancelJobResponse> getCancelJobMethod;
    if ((getCancelJobMethod = TranscoderServiceGrpc.getCancelJobMethod) == null) {
      synchronized (TranscoderServiceGrpc.class) {
        if ((getCancelJobMethod = TranscoderServiceGrpc.getCancelJobMethod) == null) {
          TranscoderServiceGrpc.getCancelJobMethod = getCancelJobMethod =
              io.grpc.MethodDescriptor.<transcoder.v1.Transcoder.CancelJobRequest, transcoder.v1.Transcoder.CancelJobResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CancelJob"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  transcoder.v1.Transcoder.CancelJobRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  transcoder.v1.Transcoder.CancelJobResponse.getDefaultInstance()))
              .setSchemaDescriptor(new TranscoderServiceMethodDescriptorSupplier("CancelJob"))
              .build();
        }
      }
    }
    return getCancelJobMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static TranscoderServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<TranscoderServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<TranscoderServiceStub>() {
        @java.lang.Override
        public TranscoderServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new TranscoderServiceStub(channel, callOptions);
        }
      };
    return TranscoderServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static TranscoderServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<TranscoderServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<TranscoderServiceBlockingStub>() {
        @java.lang.Override
        public TranscoderServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new TranscoderServiceBlockingStub(channel, callOptions);
        }
      };
    return TranscoderServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static TranscoderServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<TranscoderServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<TranscoderServiceFutureStub>() {
        @java.lang.Override
        public TranscoderServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new TranscoderServiceFutureStub(channel, callOptions);
        }
      };
    return TranscoderServiceFutureStub.newStub(factory, channel);
  }

  /**
   * <pre>
   * TranscoderService turns a video somebody uploads into a small clip and a poster picture, or a recording into a small
   * AAC file (m4a). It is for other services
   * only, with a service token; a caller sees its own jobs and no other. It knows nothing of who may upload what, and it
   * holds no key of any bucket: the caller gives signed PUT links for the results.
   * A job: CreateJob answers a signed upload link for the browser of the user; the raw file is kept on the disk of the
   * node. PreparePreview (optional) makes a small copy a browser can play. StartJob says which part to cut (or, with
   * audio_put_url, that the file is audio) and where to write the results. GetJob tells how far it is. The raw file is removed when the job ends.
   * </pre>
   */
  public interface AsyncService {

    /**
     * <pre>
     * CreateJob is idempotent on the id the caller made; calling it again gives a fresh upload link.
     * </pre>
     */
    default void createJob(transcoder.v1.Transcoder.CreateJobRequest request,
        io.grpc.stub.StreamObserver<transcoder.v1.Transcoder.CreateJobResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCreateJobMethod(), responseObserver);
    }

    /**
     * <pre>
     * PreparePreview makes a preview of an uploaded file; idempotent.
     * </pre>
     */
    default void preparePreview(transcoder.v1.Transcoder.PreparePreviewRequest request,
        io.grpc.stub.StreamObserver<transcoder.v1.Transcoder.PreparePreviewResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getPreparePreviewMethod(), responseObserver);
    }

    /**
     * <pre>
     * StartJob queues the clip of an uploaded file; idempotent while the job runs or is done.
     * </pre>
     */
    default void startJob(transcoder.v1.Transcoder.StartJobRequest request,
        io.grpc.stub.StreamObserver<transcoder.v1.Transcoder.StartJobResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getStartJobMethod(), responseObserver);
    }

    /**
     */
    default void getJob(transcoder.v1.Transcoder.GetJobRequest request,
        io.grpc.stub.StreamObserver<transcoder.v1.Transcoder.GetJobResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetJobMethod(), responseObserver);
    }

    /**
     * <pre>
     * CancelJob stops a job and removes its files; idempotent, a job that is not there is fine.
     * </pre>
     */
    default void cancelJob(transcoder.v1.Transcoder.CancelJobRequest request,
        io.grpc.stub.StreamObserver<transcoder.v1.Transcoder.CancelJobResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCancelJobMethod(), responseObserver);
    }
  }

  /**
   * Base class for the server implementation of the service TranscoderService.
   * <pre>
   * TranscoderService turns a video somebody uploads into a small clip and a poster picture, or a recording into a small
   * AAC file (m4a). It is for other services
   * only, with a service token; a caller sees its own jobs and no other. It knows nothing of who may upload what, and it
   * holds no key of any bucket: the caller gives signed PUT links for the results.
   * A job: CreateJob answers a signed upload link for the browser of the user; the raw file is kept on the disk of the
   * node. PreparePreview (optional) makes a small copy a browser can play. StartJob says which part to cut (or, with
   * audio_put_url, that the file is audio) and where to write the results. GetJob tells how far it is. The raw file is removed when the job ends.
   * </pre>
   */
  public static abstract class TranscoderServiceImplBase
      implements io.grpc.BindableService, AsyncService {

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return TranscoderServiceGrpc.bindService(this);
    }
  }

  /**
   * A stub to allow clients to do asynchronous rpc calls to service TranscoderService.
   * <pre>
   * TranscoderService turns a video somebody uploads into a small clip and a poster picture, or a recording into a small
   * AAC file (m4a). It is for other services
   * only, with a service token; a caller sees its own jobs and no other. It knows nothing of who may upload what, and it
   * holds no key of any bucket: the caller gives signed PUT links for the results.
   * A job: CreateJob answers a signed upload link for the browser of the user; the raw file is kept on the disk of the
   * node. PreparePreview (optional) makes a small copy a browser can play. StartJob says which part to cut (or, with
   * audio_put_url, that the file is audio) and where to write the results. GetJob tells how far it is. The raw file is removed when the job ends.
   * </pre>
   */
  public static final class TranscoderServiceStub
      extends io.grpc.stub.AbstractAsyncStub<TranscoderServiceStub> {
    private TranscoderServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected TranscoderServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new TranscoderServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * CreateJob is idempotent on the id the caller made; calling it again gives a fresh upload link.
     * </pre>
     */
    public void createJob(transcoder.v1.Transcoder.CreateJobRequest request,
        io.grpc.stub.StreamObserver<transcoder.v1.Transcoder.CreateJobResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCreateJobMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * PreparePreview makes a preview of an uploaded file; idempotent.
     * </pre>
     */
    public void preparePreview(transcoder.v1.Transcoder.PreparePreviewRequest request,
        io.grpc.stub.StreamObserver<transcoder.v1.Transcoder.PreparePreviewResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getPreparePreviewMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * StartJob queues the clip of an uploaded file; idempotent while the job runs or is done.
     * </pre>
     */
    public void startJob(transcoder.v1.Transcoder.StartJobRequest request,
        io.grpc.stub.StreamObserver<transcoder.v1.Transcoder.StartJobResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getStartJobMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void getJob(transcoder.v1.Transcoder.GetJobRequest request,
        io.grpc.stub.StreamObserver<transcoder.v1.Transcoder.GetJobResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetJobMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * CancelJob stops a job and removes its files; idempotent, a job that is not there is fine.
     * </pre>
     */
    public void cancelJob(transcoder.v1.Transcoder.CancelJobRequest request,
        io.grpc.stub.StreamObserver<transcoder.v1.Transcoder.CancelJobResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCancelJobMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   * A stub to allow clients to do synchronous rpc calls to service TranscoderService.
   * <pre>
   * TranscoderService turns a video somebody uploads into a small clip and a poster picture, or a recording into a small
   * AAC file (m4a). It is for other services
   * only, with a service token; a caller sees its own jobs and no other. It knows nothing of who may upload what, and it
   * holds no key of any bucket: the caller gives signed PUT links for the results.
   * A job: CreateJob answers a signed upload link for the browser of the user; the raw file is kept on the disk of the
   * node. PreparePreview (optional) makes a small copy a browser can play. StartJob says which part to cut (or, with
   * audio_put_url, that the file is audio) and where to write the results. GetJob tells how far it is. The raw file is removed when the job ends.
   * </pre>
   */
  public static final class TranscoderServiceBlockingStub
      extends io.grpc.stub.AbstractBlockingStub<TranscoderServiceBlockingStub> {
    private TranscoderServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected TranscoderServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new TranscoderServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * CreateJob is idempotent on the id the caller made; calling it again gives a fresh upload link.
     * </pre>
     */
    public transcoder.v1.Transcoder.CreateJobResponse createJob(transcoder.v1.Transcoder.CreateJobRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCreateJobMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * PreparePreview makes a preview of an uploaded file; idempotent.
     * </pre>
     */
    public transcoder.v1.Transcoder.PreparePreviewResponse preparePreview(transcoder.v1.Transcoder.PreparePreviewRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getPreparePreviewMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * StartJob queues the clip of an uploaded file; idempotent while the job runs or is done.
     * </pre>
     */
    public transcoder.v1.Transcoder.StartJobResponse startJob(transcoder.v1.Transcoder.StartJobRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getStartJobMethod(), getCallOptions(), request);
    }

    /**
     */
    public transcoder.v1.Transcoder.GetJobResponse getJob(transcoder.v1.Transcoder.GetJobRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetJobMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * CancelJob stops a job and removes its files; idempotent, a job that is not there is fine.
     * </pre>
     */
    public transcoder.v1.Transcoder.CancelJobResponse cancelJob(transcoder.v1.Transcoder.CancelJobRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCancelJobMethod(), getCallOptions(), request);
    }
  }

  /**
   * A stub to allow clients to do ListenableFuture-style rpc calls to service TranscoderService.
   * <pre>
   * TranscoderService turns a video somebody uploads into a small clip and a poster picture, or a recording into a small
   * AAC file (m4a). It is for other services
   * only, with a service token; a caller sees its own jobs and no other. It knows nothing of who may upload what, and it
   * holds no key of any bucket: the caller gives signed PUT links for the results.
   * A job: CreateJob answers a signed upload link for the browser of the user; the raw file is kept on the disk of the
   * node. PreparePreview (optional) makes a small copy a browser can play. StartJob says which part to cut (or, with
   * audio_put_url, that the file is audio) and where to write the results. GetJob tells how far it is. The raw file is removed when the job ends.
   * </pre>
   */
  public static final class TranscoderServiceFutureStub
      extends io.grpc.stub.AbstractFutureStub<TranscoderServiceFutureStub> {
    private TranscoderServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected TranscoderServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new TranscoderServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * CreateJob is idempotent on the id the caller made; calling it again gives a fresh upload link.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<transcoder.v1.Transcoder.CreateJobResponse> createJob(
        transcoder.v1.Transcoder.CreateJobRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCreateJobMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * PreparePreview makes a preview of an uploaded file; idempotent.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<transcoder.v1.Transcoder.PreparePreviewResponse> preparePreview(
        transcoder.v1.Transcoder.PreparePreviewRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getPreparePreviewMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * StartJob queues the clip of an uploaded file; idempotent while the job runs or is done.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<transcoder.v1.Transcoder.StartJobResponse> startJob(
        transcoder.v1.Transcoder.StartJobRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getStartJobMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<transcoder.v1.Transcoder.GetJobResponse> getJob(
        transcoder.v1.Transcoder.GetJobRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetJobMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * CancelJob stops a job and removes its files; idempotent, a job that is not there is fine.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<transcoder.v1.Transcoder.CancelJobResponse> cancelJob(
        transcoder.v1.Transcoder.CancelJobRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCancelJobMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_CREATE_JOB = 0;
  private static final int METHODID_PREPARE_PREVIEW = 1;
  private static final int METHODID_START_JOB = 2;
  private static final int METHODID_GET_JOB = 3;
  private static final int METHODID_CANCEL_JOB = 4;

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
        case METHODID_CREATE_JOB:
          serviceImpl.createJob((transcoder.v1.Transcoder.CreateJobRequest) request,
              (io.grpc.stub.StreamObserver<transcoder.v1.Transcoder.CreateJobResponse>) responseObserver);
          break;
        case METHODID_PREPARE_PREVIEW:
          serviceImpl.preparePreview((transcoder.v1.Transcoder.PreparePreviewRequest) request,
              (io.grpc.stub.StreamObserver<transcoder.v1.Transcoder.PreparePreviewResponse>) responseObserver);
          break;
        case METHODID_START_JOB:
          serviceImpl.startJob((transcoder.v1.Transcoder.StartJobRequest) request,
              (io.grpc.stub.StreamObserver<transcoder.v1.Transcoder.StartJobResponse>) responseObserver);
          break;
        case METHODID_GET_JOB:
          serviceImpl.getJob((transcoder.v1.Transcoder.GetJobRequest) request,
              (io.grpc.stub.StreamObserver<transcoder.v1.Transcoder.GetJobResponse>) responseObserver);
          break;
        case METHODID_CANCEL_JOB:
          serviceImpl.cancelJob((transcoder.v1.Transcoder.CancelJobRequest) request,
              (io.grpc.stub.StreamObserver<transcoder.v1.Transcoder.CancelJobResponse>) responseObserver);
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
          getCreateJobMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              transcoder.v1.Transcoder.CreateJobRequest,
              transcoder.v1.Transcoder.CreateJobResponse>(
                service, METHODID_CREATE_JOB)))
        .addMethod(
          getPreparePreviewMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              transcoder.v1.Transcoder.PreparePreviewRequest,
              transcoder.v1.Transcoder.PreparePreviewResponse>(
                service, METHODID_PREPARE_PREVIEW)))
        .addMethod(
          getStartJobMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              transcoder.v1.Transcoder.StartJobRequest,
              transcoder.v1.Transcoder.StartJobResponse>(
                service, METHODID_START_JOB)))
        .addMethod(
          getGetJobMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              transcoder.v1.Transcoder.GetJobRequest,
              transcoder.v1.Transcoder.GetJobResponse>(
                service, METHODID_GET_JOB)))
        .addMethod(
          getCancelJobMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              transcoder.v1.Transcoder.CancelJobRequest,
              transcoder.v1.Transcoder.CancelJobResponse>(
                service, METHODID_CANCEL_JOB)))
        .build();
  }

  private static abstract class TranscoderServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    TranscoderServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return transcoder.v1.Transcoder.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("TranscoderService");
    }
  }

  private static final class TranscoderServiceFileDescriptorSupplier
      extends TranscoderServiceBaseDescriptorSupplier {
    TranscoderServiceFileDescriptorSupplier() {}
  }

  private static final class TranscoderServiceMethodDescriptorSupplier
      extends TranscoderServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final java.lang.String methodName;

    TranscoderServiceMethodDescriptorSupplier(java.lang.String methodName) {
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
      synchronized (TranscoderServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new TranscoderServiceFileDescriptorSupplier())
              .addMethod(getCreateJobMethod())
              .addMethod(getPreparePreviewMethod())
              .addMethod(getStartJobMethod())
              .addMethod(getGetJobMethod())
              .addMethod(getCancelJobMethod())
              .build();
        }
      }
    }
    return result;
  }
}
