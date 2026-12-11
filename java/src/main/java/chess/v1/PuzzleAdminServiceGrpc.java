package chess.v1;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 * <pre>
 * PuzzleAdminService: the administrator fills and checks the puzzle set that the Puzzles page draws from. The set is the Lichess
 * puzzle database (CC0): the admin app uploads the CSV file (plain, .gz or .zst) whole; chess keeps it on disk and chess-worker
 * splits it and imports it in the background, on as many replicas as there is work for.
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

  private static volatile io.grpc.MethodDescriptor<chess.v1.Community.UploadPuzzleImportRequest,
      chess.v1.Community.UploadPuzzleImportResponse> getUploadPuzzleImportMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "UploadPuzzleImport",
      requestType = chess.v1.Community.UploadPuzzleImportRequest.class,
      responseType = chess.v1.Community.UploadPuzzleImportResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.CLIENT_STREAMING)
  public static io.grpc.MethodDescriptor<chess.v1.Community.UploadPuzzleImportRequest,
      chess.v1.Community.UploadPuzzleImportResponse> getUploadPuzzleImportMethod() {
    io.grpc.MethodDescriptor<chess.v1.Community.UploadPuzzleImportRequest, chess.v1.Community.UploadPuzzleImportResponse> getUploadPuzzleImportMethod;
    if ((getUploadPuzzleImportMethod = PuzzleAdminServiceGrpc.getUploadPuzzleImportMethod) == null) {
      synchronized (PuzzleAdminServiceGrpc.class) {
        if ((getUploadPuzzleImportMethod = PuzzleAdminServiceGrpc.getUploadPuzzleImportMethod) == null) {
          PuzzleAdminServiceGrpc.getUploadPuzzleImportMethod = getUploadPuzzleImportMethod =
              io.grpc.MethodDescriptor.<chess.v1.Community.UploadPuzzleImportRequest, chess.v1.Community.UploadPuzzleImportResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.CLIENT_STREAMING)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UploadPuzzleImport"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Community.UploadPuzzleImportRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Community.UploadPuzzleImportResponse.getDefaultInstance()))
              .setSchemaDescriptor(new PuzzleAdminServiceMethodDescriptorSupplier("UploadPuzzleImport"))
              .build();
        }
      }
    }
    return getUploadPuzzleImportMethod;
  }

  private static volatile io.grpc.MethodDescriptor<chess.v1.Community.ImportPuzzlesFromURLRequest,
      chess.v1.Community.ImportPuzzlesFromURLResponse> getImportPuzzlesFromURLMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ImportPuzzlesFromURL",
      requestType = chess.v1.Community.ImportPuzzlesFromURLRequest.class,
      responseType = chess.v1.Community.ImportPuzzlesFromURLResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<chess.v1.Community.ImportPuzzlesFromURLRequest,
      chess.v1.Community.ImportPuzzlesFromURLResponse> getImportPuzzlesFromURLMethod() {
    io.grpc.MethodDescriptor<chess.v1.Community.ImportPuzzlesFromURLRequest, chess.v1.Community.ImportPuzzlesFromURLResponse> getImportPuzzlesFromURLMethod;
    if ((getImportPuzzlesFromURLMethod = PuzzleAdminServiceGrpc.getImportPuzzlesFromURLMethod) == null) {
      synchronized (PuzzleAdminServiceGrpc.class) {
        if ((getImportPuzzlesFromURLMethod = PuzzleAdminServiceGrpc.getImportPuzzlesFromURLMethod) == null) {
          PuzzleAdminServiceGrpc.getImportPuzzlesFromURLMethod = getImportPuzzlesFromURLMethod =
              io.grpc.MethodDescriptor.<chess.v1.Community.ImportPuzzlesFromURLRequest, chess.v1.Community.ImportPuzzlesFromURLResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ImportPuzzlesFromURL"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Community.ImportPuzzlesFromURLRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Community.ImportPuzzlesFromURLResponse.getDefaultInstance()))
              .setSchemaDescriptor(new PuzzleAdminServiceMethodDescriptorSupplier("ImportPuzzlesFromURL"))
              .build();
        }
      }
    }
    return getImportPuzzlesFromURLMethod;
  }

  private static volatile io.grpc.MethodDescriptor<chess.v1.Community.GetPuzzleImportRequest,
      chess.v1.Community.GetPuzzleImportResponse> getGetPuzzleImportMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetPuzzleImport",
      requestType = chess.v1.Community.GetPuzzleImportRequest.class,
      responseType = chess.v1.Community.GetPuzzleImportResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<chess.v1.Community.GetPuzzleImportRequest,
      chess.v1.Community.GetPuzzleImportResponse> getGetPuzzleImportMethod() {
    io.grpc.MethodDescriptor<chess.v1.Community.GetPuzzleImportRequest, chess.v1.Community.GetPuzzleImportResponse> getGetPuzzleImportMethod;
    if ((getGetPuzzleImportMethod = PuzzleAdminServiceGrpc.getGetPuzzleImportMethod) == null) {
      synchronized (PuzzleAdminServiceGrpc.class) {
        if ((getGetPuzzleImportMethod = PuzzleAdminServiceGrpc.getGetPuzzleImportMethod) == null) {
          PuzzleAdminServiceGrpc.getGetPuzzleImportMethod = getGetPuzzleImportMethod =
              io.grpc.MethodDescriptor.<chess.v1.Community.GetPuzzleImportRequest, chess.v1.Community.GetPuzzleImportResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetPuzzleImport"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Community.GetPuzzleImportRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Community.GetPuzzleImportResponse.getDefaultInstance()))
              .setSchemaDescriptor(new PuzzleAdminServiceMethodDescriptorSupplier("GetPuzzleImport"))
              .build();
        }
      }
    }
    return getGetPuzzleImportMethod;
  }

  private static volatile io.grpc.MethodDescriptor<chess.v1.Community.ListPuzzleImportsRequest,
      chess.v1.Community.ListPuzzleImportsResponse> getListPuzzleImportsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListPuzzleImports",
      requestType = chess.v1.Community.ListPuzzleImportsRequest.class,
      responseType = chess.v1.Community.ListPuzzleImportsResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<chess.v1.Community.ListPuzzleImportsRequest,
      chess.v1.Community.ListPuzzleImportsResponse> getListPuzzleImportsMethod() {
    io.grpc.MethodDescriptor<chess.v1.Community.ListPuzzleImportsRequest, chess.v1.Community.ListPuzzleImportsResponse> getListPuzzleImportsMethod;
    if ((getListPuzzleImportsMethod = PuzzleAdminServiceGrpc.getListPuzzleImportsMethod) == null) {
      synchronized (PuzzleAdminServiceGrpc.class) {
        if ((getListPuzzleImportsMethod = PuzzleAdminServiceGrpc.getListPuzzleImportsMethod) == null) {
          PuzzleAdminServiceGrpc.getListPuzzleImportsMethod = getListPuzzleImportsMethod =
              io.grpc.MethodDescriptor.<chess.v1.Community.ListPuzzleImportsRequest, chess.v1.Community.ListPuzzleImportsResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListPuzzleImports"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Community.ListPuzzleImportsRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Community.ListPuzzleImportsResponse.getDefaultInstance()))
              .setSchemaDescriptor(new PuzzleAdminServiceMethodDescriptorSupplier("ListPuzzleImports"))
              .build();
        }
      }
    }
    return getListPuzzleImportsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<chess.v1.Community.CancelPuzzleImportRequest,
      chess.v1.Community.CancelPuzzleImportResponse> getCancelPuzzleImportMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CancelPuzzleImport",
      requestType = chess.v1.Community.CancelPuzzleImportRequest.class,
      responseType = chess.v1.Community.CancelPuzzleImportResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<chess.v1.Community.CancelPuzzleImportRequest,
      chess.v1.Community.CancelPuzzleImportResponse> getCancelPuzzleImportMethod() {
    io.grpc.MethodDescriptor<chess.v1.Community.CancelPuzzleImportRequest, chess.v1.Community.CancelPuzzleImportResponse> getCancelPuzzleImportMethod;
    if ((getCancelPuzzleImportMethod = PuzzleAdminServiceGrpc.getCancelPuzzleImportMethod) == null) {
      synchronized (PuzzleAdminServiceGrpc.class) {
        if ((getCancelPuzzleImportMethod = PuzzleAdminServiceGrpc.getCancelPuzzleImportMethod) == null) {
          PuzzleAdminServiceGrpc.getCancelPuzzleImportMethod = getCancelPuzzleImportMethod =
              io.grpc.MethodDescriptor.<chess.v1.Community.CancelPuzzleImportRequest, chess.v1.Community.CancelPuzzleImportResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CancelPuzzleImport"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Community.CancelPuzzleImportRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Community.CancelPuzzleImportResponse.getDefaultInstance()))
              .setSchemaDescriptor(new PuzzleAdminServiceMethodDescriptorSupplier("CancelPuzzleImport"))
              .build();
        }
      }
    }
    return getCancelPuzzleImportMethod;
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
   * puzzle database (CC0): the admin app uploads the CSV file (plain, .gz or .zst) whole; chess keeps it on disk and chess-worker
   * splits it and imports it in the background, on as many replicas as there is work for.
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
     * UploadPuzzleImport receives the file of an import (the first message has the file name and the options, every message
     * may carry a part of the file in `data`), stores it and queues the import. The answer is the new job.
     * </pre>
     */
    default io.grpc.stub.StreamObserver<chess.v1.Community.UploadPuzzleImportRequest> uploadPuzzleImport(
        io.grpc.stub.StreamObserver<chess.v1.Community.UploadPuzzleImportResponse> responseObserver) {
      return io.grpc.stub.ServerCalls.asyncUnimplementedStreamingCall(getUploadPuzzleImportMethod(), responseObserver);
    }

    /**
     * <pre>
     * ImportPuzzlesFromURL queues an import whose file the worker downloads from an http(s) URL (a public address: private and
     * loopback addresses are refused), so a file larger than the web upload can take (a CDN limit) never passes through a browser.
     * The answer is the new job; it stays `pending`/`splitting` while the file is downloaded and cut.
     * </pre>
     */
    default void importPuzzlesFromURL(chess.v1.Community.ImportPuzzlesFromURLRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Community.ImportPuzzlesFromURLResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getImportPuzzlesFromURLMethod(), responseObserver);
    }

    /**
     * <pre>
     * GetPuzzleImport says how an import is going.
     * </pre>
     */
    default void getPuzzleImport(chess.v1.Community.GetPuzzleImportRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Community.GetPuzzleImportResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetPuzzleImportMethod(), responseObserver);
    }

    /**
     * <pre>
     * ListPuzzleImports lists the latest imports, the newest first.
     * </pre>
     */
    default void listPuzzleImports(chess.v1.Community.ListPuzzleImportsRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Community.ListPuzzleImportsResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListPuzzleImportsMethod(), responseObserver);
    }

    /**
     * <pre>
     * CancelPuzzleImport stops an import that has not ended; what was stored stays (an import can be run again).
     * </pre>
     */
    default void cancelPuzzleImport(chess.v1.Community.CancelPuzzleImportRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Community.CancelPuzzleImportResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCancelPuzzleImportMethod(), responseObserver);
    }
  }

  /**
   * Base class for the server implementation of the service PuzzleAdminService.
   * <pre>
   * PuzzleAdminService: the administrator fills and checks the puzzle set that the Puzzles page draws from. The set is the Lichess
   * puzzle database (CC0): the admin app uploads the CSV file (plain, .gz or .zst) whole; chess keeps it on disk and chess-worker
   * splits it and imports it in the background, on as many replicas as there is work for.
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
   * puzzle database (CC0): the admin app uploads the CSV file (plain, .gz or .zst) whole; chess keeps it on disk and chess-worker
   * splits it and imports it in the background, on as many replicas as there is work for.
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
     * UploadPuzzleImport receives the file of an import (the first message has the file name and the options, every message
     * may carry a part of the file in `data`), stores it and queues the import. The answer is the new job.
     * </pre>
     */
    public io.grpc.stub.StreamObserver<chess.v1.Community.UploadPuzzleImportRequest> uploadPuzzleImport(
        io.grpc.stub.StreamObserver<chess.v1.Community.UploadPuzzleImportResponse> responseObserver) {
      return io.grpc.stub.ClientCalls.asyncClientStreamingCall(
          getChannel().newCall(getUploadPuzzleImportMethod(), getCallOptions()), responseObserver);
    }

    /**
     * <pre>
     * ImportPuzzlesFromURL queues an import whose file the worker downloads from an http(s) URL (a public address: private and
     * loopback addresses are refused), so a file larger than the web upload can take (a CDN limit) never passes through a browser.
     * The answer is the new job; it stays `pending`/`splitting` while the file is downloaded and cut.
     * </pre>
     */
    public void importPuzzlesFromURL(chess.v1.Community.ImportPuzzlesFromURLRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Community.ImportPuzzlesFromURLResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getImportPuzzlesFromURLMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * GetPuzzleImport says how an import is going.
     * </pre>
     */
    public void getPuzzleImport(chess.v1.Community.GetPuzzleImportRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Community.GetPuzzleImportResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetPuzzleImportMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * ListPuzzleImports lists the latest imports, the newest first.
     * </pre>
     */
    public void listPuzzleImports(chess.v1.Community.ListPuzzleImportsRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Community.ListPuzzleImportsResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListPuzzleImportsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * CancelPuzzleImport stops an import that has not ended; what was stored stays (an import can be run again).
     * </pre>
     */
    public void cancelPuzzleImport(chess.v1.Community.CancelPuzzleImportRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Community.CancelPuzzleImportResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCancelPuzzleImportMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   * A stub to allow clients to do synchronous rpc calls to service PuzzleAdminService.
   * <pre>
   * PuzzleAdminService: the administrator fills and checks the puzzle set that the Puzzles page draws from. The set is the Lichess
   * puzzle database (CC0): the admin app uploads the CSV file (plain, .gz or .zst) whole; chess keeps it on disk and chess-worker
   * splits it and imports it in the background, on as many replicas as there is work for.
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
     * ImportPuzzlesFromURL queues an import whose file the worker downloads from an http(s) URL (a public address: private and
     * loopback addresses are refused), so a file larger than the web upload can take (a CDN limit) never passes through a browser.
     * The answer is the new job; it stays `pending`/`splitting` while the file is downloaded and cut.
     * </pre>
     */
    public chess.v1.Community.ImportPuzzlesFromURLResponse importPuzzlesFromURL(chess.v1.Community.ImportPuzzlesFromURLRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getImportPuzzlesFromURLMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * GetPuzzleImport says how an import is going.
     * </pre>
     */
    public chess.v1.Community.GetPuzzleImportResponse getPuzzleImport(chess.v1.Community.GetPuzzleImportRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetPuzzleImportMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * ListPuzzleImports lists the latest imports, the newest first.
     * </pre>
     */
    public chess.v1.Community.ListPuzzleImportsResponse listPuzzleImports(chess.v1.Community.ListPuzzleImportsRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListPuzzleImportsMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * CancelPuzzleImport stops an import that has not ended; what was stored stays (an import can be run again).
     * </pre>
     */
    public chess.v1.Community.CancelPuzzleImportResponse cancelPuzzleImport(chess.v1.Community.CancelPuzzleImportRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCancelPuzzleImportMethod(), getCallOptions(), request);
    }
  }

  /**
   * A stub to allow clients to do ListenableFuture-style rpc calls to service PuzzleAdminService.
   * <pre>
   * PuzzleAdminService: the administrator fills and checks the puzzle set that the Puzzles page draws from. The set is the Lichess
   * puzzle database (CC0): the admin app uploads the CSV file (plain, .gz or .zst) whole; chess keeps it on disk and chess-worker
   * splits it and imports it in the background, on as many replicas as there is work for.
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
     * ImportPuzzlesFromURL queues an import whose file the worker downloads from an http(s) URL (a public address: private and
     * loopback addresses are refused), so a file larger than the web upload can take (a CDN limit) never passes through a browser.
     * The answer is the new job; it stays `pending`/`splitting` while the file is downloaded and cut.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<chess.v1.Community.ImportPuzzlesFromURLResponse> importPuzzlesFromURL(
        chess.v1.Community.ImportPuzzlesFromURLRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getImportPuzzlesFromURLMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * GetPuzzleImport says how an import is going.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<chess.v1.Community.GetPuzzleImportResponse> getPuzzleImport(
        chess.v1.Community.GetPuzzleImportRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetPuzzleImportMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * ListPuzzleImports lists the latest imports, the newest first.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<chess.v1.Community.ListPuzzleImportsResponse> listPuzzleImports(
        chess.v1.Community.ListPuzzleImportsRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListPuzzleImportsMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * CancelPuzzleImport stops an import that has not ended; what was stored stays (an import can be run again).
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<chess.v1.Community.CancelPuzzleImportResponse> cancelPuzzleImport(
        chess.v1.Community.CancelPuzzleImportRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCancelPuzzleImportMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_GET_PUZZLE_STATS = 0;
  private static final int METHODID_IMPORT_PUZZLES_FROM_URL = 1;
  private static final int METHODID_GET_PUZZLE_IMPORT = 2;
  private static final int METHODID_LIST_PUZZLE_IMPORTS = 3;
  private static final int METHODID_CANCEL_PUZZLE_IMPORT = 4;
  private static final int METHODID_UPLOAD_PUZZLE_IMPORT = 5;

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
        case METHODID_IMPORT_PUZZLES_FROM_URL:
          serviceImpl.importPuzzlesFromURL((chess.v1.Community.ImportPuzzlesFromURLRequest) request,
              (io.grpc.stub.StreamObserver<chess.v1.Community.ImportPuzzlesFromURLResponse>) responseObserver);
          break;
        case METHODID_GET_PUZZLE_IMPORT:
          serviceImpl.getPuzzleImport((chess.v1.Community.GetPuzzleImportRequest) request,
              (io.grpc.stub.StreamObserver<chess.v1.Community.GetPuzzleImportResponse>) responseObserver);
          break;
        case METHODID_LIST_PUZZLE_IMPORTS:
          serviceImpl.listPuzzleImports((chess.v1.Community.ListPuzzleImportsRequest) request,
              (io.grpc.stub.StreamObserver<chess.v1.Community.ListPuzzleImportsResponse>) responseObserver);
          break;
        case METHODID_CANCEL_PUZZLE_IMPORT:
          serviceImpl.cancelPuzzleImport((chess.v1.Community.CancelPuzzleImportRequest) request,
              (io.grpc.stub.StreamObserver<chess.v1.Community.CancelPuzzleImportResponse>) responseObserver);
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
        case METHODID_UPLOAD_PUZZLE_IMPORT:
          return (io.grpc.stub.StreamObserver<Req>) serviceImpl.uploadPuzzleImport(
              (io.grpc.stub.StreamObserver<chess.v1.Community.UploadPuzzleImportResponse>) responseObserver);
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
          getUploadPuzzleImportMethod(),
          io.grpc.stub.ServerCalls.asyncClientStreamingCall(
            new MethodHandlers<
              chess.v1.Community.UploadPuzzleImportRequest,
              chess.v1.Community.UploadPuzzleImportResponse>(
                service, METHODID_UPLOAD_PUZZLE_IMPORT)))
        .addMethod(
          getImportPuzzlesFromURLMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              chess.v1.Community.ImportPuzzlesFromURLRequest,
              chess.v1.Community.ImportPuzzlesFromURLResponse>(
                service, METHODID_IMPORT_PUZZLES_FROM_URL)))
        .addMethod(
          getGetPuzzleImportMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              chess.v1.Community.GetPuzzleImportRequest,
              chess.v1.Community.GetPuzzleImportResponse>(
                service, METHODID_GET_PUZZLE_IMPORT)))
        .addMethod(
          getListPuzzleImportsMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              chess.v1.Community.ListPuzzleImportsRequest,
              chess.v1.Community.ListPuzzleImportsResponse>(
                service, METHODID_LIST_PUZZLE_IMPORTS)))
        .addMethod(
          getCancelPuzzleImportMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              chess.v1.Community.CancelPuzzleImportRequest,
              chess.v1.Community.CancelPuzzleImportResponse>(
                service, METHODID_CANCEL_PUZZLE_IMPORT)))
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
              .addMethod(getUploadPuzzleImportMethod())
              .addMethod(getImportPuzzlesFromURLMethod())
              .addMethod(getGetPuzzleImportMethod())
              .addMethod(getListPuzzleImportsMethod())
              .addMethod(getCancelPuzzleImportMethod())
              .build();
        }
      }
    }
    return result;
  }
}
