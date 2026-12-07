package chess.v1;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 * <pre>
 * AnalysisService: the review of a game kept on the server. The browser's Stockfish scores the positions; the server checks
 * the shape, recomputes the class and accuracy of every move, names the opening and takes personal puzzles from the
 * player's mistakes.
 * </pre>
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.69.1)",
    comments = "Source: chess/v1/analysis.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class AnalysisServiceGrpc {

  private AnalysisServiceGrpc() {}

  public static final java.lang.String SERVICE_NAME = "chess.v1.AnalysisService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<chess.v1.AnalysisOuterClass.SaveAnalysisRequest,
      chess.v1.AnalysisOuterClass.SaveAnalysisResponse> getSaveAnalysisMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "SaveAnalysis",
      requestType = chess.v1.AnalysisOuterClass.SaveAnalysisRequest.class,
      responseType = chess.v1.AnalysisOuterClass.SaveAnalysisResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<chess.v1.AnalysisOuterClass.SaveAnalysisRequest,
      chess.v1.AnalysisOuterClass.SaveAnalysisResponse> getSaveAnalysisMethod() {
    io.grpc.MethodDescriptor<chess.v1.AnalysisOuterClass.SaveAnalysisRequest, chess.v1.AnalysisOuterClass.SaveAnalysisResponse> getSaveAnalysisMethod;
    if ((getSaveAnalysisMethod = AnalysisServiceGrpc.getSaveAnalysisMethod) == null) {
      synchronized (AnalysisServiceGrpc.class) {
        if ((getSaveAnalysisMethod = AnalysisServiceGrpc.getSaveAnalysisMethod) == null) {
          AnalysisServiceGrpc.getSaveAnalysisMethod = getSaveAnalysisMethod =
              io.grpc.MethodDescriptor.<chess.v1.AnalysisOuterClass.SaveAnalysisRequest, chess.v1.AnalysisOuterClass.SaveAnalysisResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "SaveAnalysis"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.AnalysisOuterClass.SaveAnalysisRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.AnalysisOuterClass.SaveAnalysisResponse.getDefaultInstance()))
              .setSchemaDescriptor(new AnalysisServiceMethodDescriptorSupplier("SaveAnalysis"))
              .build();
        }
      }
    }
    return getSaveAnalysisMethod;
  }

  private static volatile io.grpc.MethodDescriptor<chess.v1.AnalysisOuterClass.ListAnalysesRequest,
      chess.v1.AnalysisOuterClass.ListAnalysesResponse> getListAnalysesMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListAnalyses",
      requestType = chess.v1.AnalysisOuterClass.ListAnalysesRequest.class,
      responseType = chess.v1.AnalysisOuterClass.ListAnalysesResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<chess.v1.AnalysisOuterClass.ListAnalysesRequest,
      chess.v1.AnalysisOuterClass.ListAnalysesResponse> getListAnalysesMethod() {
    io.grpc.MethodDescriptor<chess.v1.AnalysisOuterClass.ListAnalysesRequest, chess.v1.AnalysisOuterClass.ListAnalysesResponse> getListAnalysesMethod;
    if ((getListAnalysesMethod = AnalysisServiceGrpc.getListAnalysesMethod) == null) {
      synchronized (AnalysisServiceGrpc.class) {
        if ((getListAnalysesMethod = AnalysisServiceGrpc.getListAnalysesMethod) == null) {
          AnalysisServiceGrpc.getListAnalysesMethod = getListAnalysesMethod =
              io.grpc.MethodDescriptor.<chess.v1.AnalysisOuterClass.ListAnalysesRequest, chess.v1.AnalysisOuterClass.ListAnalysesResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListAnalyses"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.AnalysisOuterClass.ListAnalysesRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.AnalysisOuterClass.ListAnalysesResponse.getDefaultInstance()))
              .setSchemaDescriptor(new AnalysisServiceMethodDescriptorSupplier("ListAnalyses"))
              .build();
        }
      }
    }
    return getListAnalysesMethod;
  }

  private static volatile io.grpc.MethodDescriptor<chess.v1.AnalysisOuterClass.GetAnalysisRequest,
      chess.v1.AnalysisOuterClass.GetAnalysisResponse> getGetAnalysisMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetAnalysis",
      requestType = chess.v1.AnalysisOuterClass.GetAnalysisRequest.class,
      responseType = chess.v1.AnalysisOuterClass.GetAnalysisResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<chess.v1.AnalysisOuterClass.GetAnalysisRequest,
      chess.v1.AnalysisOuterClass.GetAnalysisResponse> getGetAnalysisMethod() {
    io.grpc.MethodDescriptor<chess.v1.AnalysisOuterClass.GetAnalysisRequest, chess.v1.AnalysisOuterClass.GetAnalysisResponse> getGetAnalysisMethod;
    if ((getGetAnalysisMethod = AnalysisServiceGrpc.getGetAnalysisMethod) == null) {
      synchronized (AnalysisServiceGrpc.class) {
        if ((getGetAnalysisMethod = AnalysisServiceGrpc.getGetAnalysisMethod) == null) {
          AnalysisServiceGrpc.getGetAnalysisMethod = getGetAnalysisMethod =
              io.grpc.MethodDescriptor.<chess.v1.AnalysisOuterClass.GetAnalysisRequest, chess.v1.AnalysisOuterClass.GetAnalysisResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetAnalysis"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.AnalysisOuterClass.GetAnalysisRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.AnalysisOuterClass.GetAnalysisResponse.getDefaultInstance()))
              .setSchemaDescriptor(new AnalysisServiceMethodDescriptorSupplier("GetAnalysis"))
              .build();
        }
      }
    }
    return getGetAnalysisMethod;
  }

  private static volatile io.grpc.MethodDescriptor<chess.v1.AnalysisOuterClass.DeleteAnalysisRequest,
      chess.v1.AnalysisOuterClass.DeleteAnalysisResponse> getDeleteAnalysisMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "DeleteAnalysis",
      requestType = chess.v1.AnalysisOuterClass.DeleteAnalysisRequest.class,
      responseType = chess.v1.AnalysisOuterClass.DeleteAnalysisResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<chess.v1.AnalysisOuterClass.DeleteAnalysisRequest,
      chess.v1.AnalysisOuterClass.DeleteAnalysisResponse> getDeleteAnalysisMethod() {
    io.grpc.MethodDescriptor<chess.v1.AnalysisOuterClass.DeleteAnalysisRequest, chess.v1.AnalysisOuterClass.DeleteAnalysisResponse> getDeleteAnalysisMethod;
    if ((getDeleteAnalysisMethod = AnalysisServiceGrpc.getDeleteAnalysisMethod) == null) {
      synchronized (AnalysisServiceGrpc.class) {
        if ((getDeleteAnalysisMethod = AnalysisServiceGrpc.getDeleteAnalysisMethod) == null) {
          AnalysisServiceGrpc.getDeleteAnalysisMethod = getDeleteAnalysisMethod =
              io.grpc.MethodDescriptor.<chess.v1.AnalysisOuterClass.DeleteAnalysisRequest, chess.v1.AnalysisOuterClass.DeleteAnalysisResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "DeleteAnalysis"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.AnalysisOuterClass.DeleteAnalysisRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.AnalysisOuterClass.DeleteAnalysisResponse.getDefaultInstance()))
              .setSchemaDescriptor(new AnalysisServiceMethodDescriptorSupplier("DeleteAnalysis"))
              .build();
        }
      }
    }
    return getDeleteAnalysisMethod;
  }

  private static volatile io.grpc.MethodDescriptor<chess.v1.AnalysisOuterClass.RenameAnalysisRequest,
      chess.v1.AnalysisOuterClass.RenameAnalysisResponse> getRenameAnalysisMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "RenameAnalysis",
      requestType = chess.v1.AnalysisOuterClass.RenameAnalysisRequest.class,
      responseType = chess.v1.AnalysisOuterClass.RenameAnalysisResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<chess.v1.AnalysisOuterClass.RenameAnalysisRequest,
      chess.v1.AnalysisOuterClass.RenameAnalysisResponse> getRenameAnalysisMethod() {
    io.grpc.MethodDescriptor<chess.v1.AnalysisOuterClass.RenameAnalysisRequest, chess.v1.AnalysisOuterClass.RenameAnalysisResponse> getRenameAnalysisMethod;
    if ((getRenameAnalysisMethod = AnalysisServiceGrpc.getRenameAnalysisMethod) == null) {
      synchronized (AnalysisServiceGrpc.class) {
        if ((getRenameAnalysisMethod = AnalysisServiceGrpc.getRenameAnalysisMethod) == null) {
          AnalysisServiceGrpc.getRenameAnalysisMethod = getRenameAnalysisMethod =
              io.grpc.MethodDescriptor.<chess.v1.AnalysisOuterClass.RenameAnalysisRequest, chess.v1.AnalysisOuterClass.RenameAnalysisResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "RenameAnalysis"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.AnalysisOuterClass.RenameAnalysisRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.AnalysisOuterClass.RenameAnalysisResponse.getDefaultInstance()))
              .setSchemaDescriptor(new AnalysisServiceMethodDescriptorSupplier("RenameAnalysis"))
              .build();
        }
      }
    }
    return getRenameAnalysisMethod;
  }

  private static volatile io.grpc.MethodDescriptor<chess.v1.AnalysisOuterClass.SetAnalysisShareRequest,
      chess.v1.AnalysisOuterClass.SetAnalysisShareResponse> getSetAnalysisShareMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "SetAnalysisShare",
      requestType = chess.v1.AnalysisOuterClass.SetAnalysisShareRequest.class,
      responseType = chess.v1.AnalysisOuterClass.SetAnalysisShareResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<chess.v1.AnalysisOuterClass.SetAnalysisShareRequest,
      chess.v1.AnalysisOuterClass.SetAnalysisShareResponse> getSetAnalysisShareMethod() {
    io.grpc.MethodDescriptor<chess.v1.AnalysisOuterClass.SetAnalysisShareRequest, chess.v1.AnalysisOuterClass.SetAnalysisShareResponse> getSetAnalysisShareMethod;
    if ((getSetAnalysisShareMethod = AnalysisServiceGrpc.getSetAnalysisShareMethod) == null) {
      synchronized (AnalysisServiceGrpc.class) {
        if ((getSetAnalysisShareMethod = AnalysisServiceGrpc.getSetAnalysisShareMethod) == null) {
          AnalysisServiceGrpc.getSetAnalysisShareMethod = getSetAnalysisShareMethod =
              io.grpc.MethodDescriptor.<chess.v1.AnalysisOuterClass.SetAnalysisShareRequest, chess.v1.AnalysisOuterClass.SetAnalysisShareResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "SetAnalysisShare"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.AnalysisOuterClass.SetAnalysisShareRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.AnalysisOuterClass.SetAnalysisShareResponse.getDefaultInstance()))
              .setSchemaDescriptor(new AnalysisServiceMethodDescriptorSupplier("SetAnalysisShare"))
              .build();
        }
      }
    }
    return getSetAnalysisShareMethod;
  }

  private static volatile io.grpc.MethodDescriptor<chess.v1.AnalysisOuterClass.GetSharedAnalysisRequest,
      chess.v1.AnalysisOuterClass.GetSharedAnalysisResponse> getGetSharedAnalysisMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetSharedAnalysis",
      requestType = chess.v1.AnalysisOuterClass.GetSharedAnalysisRequest.class,
      responseType = chess.v1.AnalysisOuterClass.GetSharedAnalysisResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<chess.v1.AnalysisOuterClass.GetSharedAnalysisRequest,
      chess.v1.AnalysisOuterClass.GetSharedAnalysisResponse> getGetSharedAnalysisMethod() {
    io.grpc.MethodDescriptor<chess.v1.AnalysisOuterClass.GetSharedAnalysisRequest, chess.v1.AnalysisOuterClass.GetSharedAnalysisResponse> getGetSharedAnalysisMethod;
    if ((getGetSharedAnalysisMethod = AnalysisServiceGrpc.getGetSharedAnalysisMethod) == null) {
      synchronized (AnalysisServiceGrpc.class) {
        if ((getGetSharedAnalysisMethod = AnalysisServiceGrpc.getGetSharedAnalysisMethod) == null) {
          AnalysisServiceGrpc.getGetSharedAnalysisMethod = getGetSharedAnalysisMethod =
              io.grpc.MethodDescriptor.<chess.v1.AnalysisOuterClass.GetSharedAnalysisRequest, chess.v1.AnalysisOuterClass.GetSharedAnalysisResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetSharedAnalysis"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.AnalysisOuterClass.GetSharedAnalysisRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.AnalysisOuterClass.GetSharedAnalysisResponse.getDefaultInstance()))
              .setSchemaDescriptor(new AnalysisServiceMethodDescriptorSupplier("GetSharedAnalysis"))
              .build();
        }
      }
    }
    return getGetSharedAnalysisMethod;
  }

  private static volatile io.grpc.MethodDescriptor<chess.v1.AnalysisOuterClass.ListMyPuzzlesRequest,
      chess.v1.AnalysisOuterClass.ListMyPuzzlesResponse> getListMyPuzzlesMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListMyPuzzles",
      requestType = chess.v1.AnalysisOuterClass.ListMyPuzzlesRequest.class,
      responseType = chess.v1.AnalysisOuterClass.ListMyPuzzlesResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<chess.v1.AnalysisOuterClass.ListMyPuzzlesRequest,
      chess.v1.AnalysisOuterClass.ListMyPuzzlesResponse> getListMyPuzzlesMethod() {
    io.grpc.MethodDescriptor<chess.v1.AnalysisOuterClass.ListMyPuzzlesRequest, chess.v1.AnalysisOuterClass.ListMyPuzzlesResponse> getListMyPuzzlesMethod;
    if ((getListMyPuzzlesMethod = AnalysisServiceGrpc.getListMyPuzzlesMethod) == null) {
      synchronized (AnalysisServiceGrpc.class) {
        if ((getListMyPuzzlesMethod = AnalysisServiceGrpc.getListMyPuzzlesMethod) == null) {
          AnalysisServiceGrpc.getListMyPuzzlesMethod = getListMyPuzzlesMethod =
              io.grpc.MethodDescriptor.<chess.v1.AnalysisOuterClass.ListMyPuzzlesRequest, chess.v1.AnalysisOuterClass.ListMyPuzzlesResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListMyPuzzles"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.AnalysisOuterClass.ListMyPuzzlesRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.AnalysisOuterClass.ListMyPuzzlesResponse.getDefaultInstance()))
              .setSchemaDescriptor(new AnalysisServiceMethodDescriptorSupplier("ListMyPuzzles"))
              .build();
        }
      }
    }
    return getListMyPuzzlesMethod;
  }

  private static volatile io.grpc.MethodDescriptor<chess.v1.AnalysisOuterClass.SubmitMyPuzzleRequest,
      chess.v1.AnalysisOuterClass.SubmitMyPuzzleResponse> getSubmitMyPuzzleMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "SubmitMyPuzzle",
      requestType = chess.v1.AnalysisOuterClass.SubmitMyPuzzleRequest.class,
      responseType = chess.v1.AnalysisOuterClass.SubmitMyPuzzleResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<chess.v1.AnalysisOuterClass.SubmitMyPuzzleRequest,
      chess.v1.AnalysisOuterClass.SubmitMyPuzzleResponse> getSubmitMyPuzzleMethod() {
    io.grpc.MethodDescriptor<chess.v1.AnalysisOuterClass.SubmitMyPuzzleRequest, chess.v1.AnalysisOuterClass.SubmitMyPuzzleResponse> getSubmitMyPuzzleMethod;
    if ((getSubmitMyPuzzleMethod = AnalysisServiceGrpc.getSubmitMyPuzzleMethod) == null) {
      synchronized (AnalysisServiceGrpc.class) {
        if ((getSubmitMyPuzzleMethod = AnalysisServiceGrpc.getSubmitMyPuzzleMethod) == null) {
          AnalysisServiceGrpc.getSubmitMyPuzzleMethod = getSubmitMyPuzzleMethod =
              io.grpc.MethodDescriptor.<chess.v1.AnalysisOuterClass.SubmitMyPuzzleRequest, chess.v1.AnalysisOuterClass.SubmitMyPuzzleResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "SubmitMyPuzzle"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.AnalysisOuterClass.SubmitMyPuzzleRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.AnalysisOuterClass.SubmitMyPuzzleResponse.getDefaultInstance()))
              .setSchemaDescriptor(new AnalysisServiceMethodDescriptorSupplier("SubmitMyPuzzle"))
              .build();
        }
      }
    }
    return getSubmitMyPuzzleMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static AnalysisServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<AnalysisServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<AnalysisServiceStub>() {
        @java.lang.Override
        public AnalysisServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new AnalysisServiceStub(channel, callOptions);
        }
      };
    return AnalysisServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static AnalysisServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<AnalysisServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<AnalysisServiceBlockingStub>() {
        @java.lang.Override
        public AnalysisServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new AnalysisServiceBlockingStub(channel, callOptions);
        }
      };
    return AnalysisServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static AnalysisServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<AnalysisServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<AnalysisServiceFutureStub>() {
        @java.lang.Override
        public AnalysisServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new AnalysisServiceFutureStub(channel, callOptions);
        }
      };
    return AnalysisServiceFutureStub.newStub(factory, channel);
  }

  /**
   * <pre>
   * AnalysisService: the review of a game kept on the server. The browser's Stockfish scores the positions; the server checks
   * the shape, recomputes the class and accuracy of every move, names the opening and takes personal puzzles from the
   * player's mistakes.
   * </pre>
   */
  public interface AsyncService {

    /**
     * <pre>
     * SaveAnalysis stores the review of a game (a new one of the same moves replaces the old one). With game_id the game must
     * be an ended game the caller played, with exactly these moves.
     * </pre>
     */
    default void saveAnalysis(chess.v1.AnalysisOuterClass.SaveAnalysisRequest request,
        io.grpc.stub.StreamObserver<chess.v1.AnalysisOuterClass.SaveAnalysisResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getSaveAnalysisMethod(), responseObserver);
    }

    /**
     * <pre>
     * ListAnalyses lists the caller's analyses, newest first.
     * </pre>
     */
    default void listAnalyses(chess.v1.AnalysisOuterClass.ListAnalysesRequest request,
        io.grpc.stub.StreamObserver<chess.v1.AnalysisOuterClass.ListAnalysesResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListAnalysesMethod(), responseObserver);
    }

    /**
     * <pre>
     * GetAnalysis reads one analysis of the caller by id, or the latest one of an online game.
     * </pre>
     */
    default void getAnalysis(chess.v1.AnalysisOuterClass.GetAnalysisRequest request,
        io.grpc.stub.StreamObserver<chess.v1.AnalysisOuterClass.GetAnalysisResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetAnalysisMethod(), responseObserver);
    }

    /**
     * <pre>
     * DeleteAnalysis removes an analysis and its personal puzzles.
     * </pre>
     */
    default void deleteAnalysis(chess.v1.AnalysisOuterClass.DeleteAnalysisRequest request,
        io.grpc.stub.StreamObserver<chess.v1.AnalysisOuterClass.DeleteAnalysisResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDeleteAnalysisMethod(), responseObserver);
    }

    /**
     * <pre>
     * RenameAnalysis gives an analysis of the caller a name to find it by (empty clears it).
     * </pre>
     */
    default void renameAnalysis(chess.v1.AnalysisOuterClass.RenameAnalysisRequest request,
        io.grpc.stub.StreamObserver<chess.v1.AnalysisOuterClass.RenameAnalysisResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getRenameAnalysisMethod(), responseObserver);
    }

    /**
     * <pre>
     * SetAnalysisShare turns the share link on or off.
     * </pre>
     */
    default void setAnalysisShare(chess.v1.AnalysisOuterClass.SetAnalysisShareRequest request,
        io.grpc.stub.StreamObserver<chess.v1.AnalysisOuterClass.SetAnalysisShareResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getSetAnalysisShareMethod(), responseObserver);
    }

    /**
     * <pre>
     * GetSharedAnalysis reads an analysis by the token of its share link; any signed-in user may.
     * </pre>
     */
    default void getSharedAnalysis(chess.v1.AnalysisOuterClass.GetSharedAnalysisRequest request,
        io.grpc.stub.StreamObserver<chess.v1.AnalysisOuterClass.GetSharedAnalysisResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetSharedAnalysisMethod(), responseObserver);
    }

    /**
     * <pre>
     * ListMyPuzzles lists the personal puzzles taken from the caller's mistakes (the answer is not in the list).
     * </pre>
     */
    default void listMyPuzzles(chess.v1.AnalysisOuterClass.ListMyPuzzlesRequest request,
        io.grpc.stub.StreamObserver<chess.v1.AnalysisOuterClass.ListMyPuzzlesResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListMyPuzzlesMethod(), responseObserver);
    }

    /**
     * <pre>
     * SubmitMyPuzzle checks a move against the engine's move and records the attempt.
     * </pre>
     */
    default void submitMyPuzzle(chess.v1.AnalysisOuterClass.SubmitMyPuzzleRequest request,
        io.grpc.stub.StreamObserver<chess.v1.AnalysisOuterClass.SubmitMyPuzzleResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getSubmitMyPuzzleMethod(), responseObserver);
    }
  }

  /**
   * Base class for the server implementation of the service AnalysisService.
   * <pre>
   * AnalysisService: the review of a game kept on the server. The browser's Stockfish scores the positions; the server checks
   * the shape, recomputes the class and accuracy of every move, names the opening and takes personal puzzles from the
   * player's mistakes.
   * </pre>
   */
  public static abstract class AnalysisServiceImplBase
      implements io.grpc.BindableService, AsyncService {

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return AnalysisServiceGrpc.bindService(this);
    }
  }

  /**
   * A stub to allow clients to do asynchronous rpc calls to service AnalysisService.
   * <pre>
   * AnalysisService: the review of a game kept on the server. The browser's Stockfish scores the positions; the server checks
   * the shape, recomputes the class and accuracy of every move, names the opening and takes personal puzzles from the
   * player's mistakes.
   * </pre>
   */
  public static final class AnalysisServiceStub
      extends io.grpc.stub.AbstractAsyncStub<AnalysisServiceStub> {
    private AnalysisServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected AnalysisServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new AnalysisServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * SaveAnalysis stores the review of a game (a new one of the same moves replaces the old one). With game_id the game must
     * be an ended game the caller played, with exactly these moves.
     * </pre>
     */
    public void saveAnalysis(chess.v1.AnalysisOuterClass.SaveAnalysisRequest request,
        io.grpc.stub.StreamObserver<chess.v1.AnalysisOuterClass.SaveAnalysisResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getSaveAnalysisMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * ListAnalyses lists the caller's analyses, newest first.
     * </pre>
     */
    public void listAnalyses(chess.v1.AnalysisOuterClass.ListAnalysesRequest request,
        io.grpc.stub.StreamObserver<chess.v1.AnalysisOuterClass.ListAnalysesResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListAnalysesMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * GetAnalysis reads one analysis of the caller by id, or the latest one of an online game.
     * </pre>
     */
    public void getAnalysis(chess.v1.AnalysisOuterClass.GetAnalysisRequest request,
        io.grpc.stub.StreamObserver<chess.v1.AnalysisOuterClass.GetAnalysisResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetAnalysisMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * DeleteAnalysis removes an analysis and its personal puzzles.
     * </pre>
     */
    public void deleteAnalysis(chess.v1.AnalysisOuterClass.DeleteAnalysisRequest request,
        io.grpc.stub.StreamObserver<chess.v1.AnalysisOuterClass.DeleteAnalysisResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDeleteAnalysisMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * RenameAnalysis gives an analysis of the caller a name to find it by (empty clears it).
     * </pre>
     */
    public void renameAnalysis(chess.v1.AnalysisOuterClass.RenameAnalysisRequest request,
        io.grpc.stub.StreamObserver<chess.v1.AnalysisOuterClass.RenameAnalysisResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getRenameAnalysisMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * SetAnalysisShare turns the share link on or off.
     * </pre>
     */
    public void setAnalysisShare(chess.v1.AnalysisOuterClass.SetAnalysisShareRequest request,
        io.grpc.stub.StreamObserver<chess.v1.AnalysisOuterClass.SetAnalysisShareResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getSetAnalysisShareMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * GetSharedAnalysis reads an analysis by the token of its share link; any signed-in user may.
     * </pre>
     */
    public void getSharedAnalysis(chess.v1.AnalysisOuterClass.GetSharedAnalysisRequest request,
        io.grpc.stub.StreamObserver<chess.v1.AnalysisOuterClass.GetSharedAnalysisResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetSharedAnalysisMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * ListMyPuzzles lists the personal puzzles taken from the caller's mistakes (the answer is not in the list).
     * </pre>
     */
    public void listMyPuzzles(chess.v1.AnalysisOuterClass.ListMyPuzzlesRequest request,
        io.grpc.stub.StreamObserver<chess.v1.AnalysisOuterClass.ListMyPuzzlesResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListMyPuzzlesMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * SubmitMyPuzzle checks a move against the engine's move and records the attempt.
     * </pre>
     */
    public void submitMyPuzzle(chess.v1.AnalysisOuterClass.SubmitMyPuzzleRequest request,
        io.grpc.stub.StreamObserver<chess.v1.AnalysisOuterClass.SubmitMyPuzzleResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getSubmitMyPuzzleMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   * A stub to allow clients to do synchronous rpc calls to service AnalysisService.
   * <pre>
   * AnalysisService: the review of a game kept on the server. The browser's Stockfish scores the positions; the server checks
   * the shape, recomputes the class and accuracy of every move, names the opening and takes personal puzzles from the
   * player's mistakes.
   * </pre>
   */
  public static final class AnalysisServiceBlockingStub
      extends io.grpc.stub.AbstractBlockingStub<AnalysisServiceBlockingStub> {
    private AnalysisServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected AnalysisServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new AnalysisServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * SaveAnalysis stores the review of a game (a new one of the same moves replaces the old one). With game_id the game must
     * be an ended game the caller played, with exactly these moves.
     * </pre>
     */
    public chess.v1.AnalysisOuterClass.SaveAnalysisResponse saveAnalysis(chess.v1.AnalysisOuterClass.SaveAnalysisRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getSaveAnalysisMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * ListAnalyses lists the caller's analyses, newest first.
     * </pre>
     */
    public chess.v1.AnalysisOuterClass.ListAnalysesResponse listAnalyses(chess.v1.AnalysisOuterClass.ListAnalysesRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListAnalysesMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * GetAnalysis reads one analysis of the caller by id, or the latest one of an online game.
     * </pre>
     */
    public chess.v1.AnalysisOuterClass.GetAnalysisResponse getAnalysis(chess.v1.AnalysisOuterClass.GetAnalysisRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetAnalysisMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * DeleteAnalysis removes an analysis and its personal puzzles.
     * </pre>
     */
    public chess.v1.AnalysisOuterClass.DeleteAnalysisResponse deleteAnalysis(chess.v1.AnalysisOuterClass.DeleteAnalysisRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDeleteAnalysisMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * RenameAnalysis gives an analysis of the caller a name to find it by (empty clears it).
     * </pre>
     */
    public chess.v1.AnalysisOuterClass.RenameAnalysisResponse renameAnalysis(chess.v1.AnalysisOuterClass.RenameAnalysisRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getRenameAnalysisMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * SetAnalysisShare turns the share link on or off.
     * </pre>
     */
    public chess.v1.AnalysisOuterClass.SetAnalysisShareResponse setAnalysisShare(chess.v1.AnalysisOuterClass.SetAnalysisShareRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getSetAnalysisShareMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * GetSharedAnalysis reads an analysis by the token of its share link; any signed-in user may.
     * </pre>
     */
    public chess.v1.AnalysisOuterClass.GetSharedAnalysisResponse getSharedAnalysis(chess.v1.AnalysisOuterClass.GetSharedAnalysisRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetSharedAnalysisMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * ListMyPuzzles lists the personal puzzles taken from the caller's mistakes (the answer is not in the list).
     * </pre>
     */
    public chess.v1.AnalysisOuterClass.ListMyPuzzlesResponse listMyPuzzles(chess.v1.AnalysisOuterClass.ListMyPuzzlesRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListMyPuzzlesMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * SubmitMyPuzzle checks a move against the engine's move and records the attempt.
     * </pre>
     */
    public chess.v1.AnalysisOuterClass.SubmitMyPuzzleResponse submitMyPuzzle(chess.v1.AnalysisOuterClass.SubmitMyPuzzleRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getSubmitMyPuzzleMethod(), getCallOptions(), request);
    }
  }

  /**
   * A stub to allow clients to do ListenableFuture-style rpc calls to service AnalysisService.
   * <pre>
   * AnalysisService: the review of a game kept on the server. The browser's Stockfish scores the positions; the server checks
   * the shape, recomputes the class and accuracy of every move, names the opening and takes personal puzzles from the
   * player's mistakes.
   * </pre>
   */
  public static final class AnalysisServiceFutureStub
      extends io.grpc.stub.AbstractFutureStub<AnalysisServiceFutureStub> {
    private AnalysisServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected AnalysisServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new AnalysisServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * SaveAnalysis stores the review of a game (a new one of the same moves replaces the old one). With game_id the game must
     * be an ended game the caller played, with exactly these moves.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<chess.v1.AnalysisOuterClass.SaveAnalysisResponse> saveAnalysis(
        chess.v1.AnalysisOuterClass.SaveAnalysisRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getSaveAnalysisMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * ListAnalyses lists the caller's analyses, newest first.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<chess.v1.AnalysisOuterClass.ListAnalysesResponse> listAnalyses(
        chess.v1.AnalysisOuterClass.ListAnalysesRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListAnalysesMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * GetAnalysis reads one analysis of the caller by id, or the latest one of an online game.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<chess.v1.AnalysisOuterClass.GetAnalysisResponse> getAnalysis(
        chess.v1.AnalysisOuterClass.GetAnalysisRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetAnalysisMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * DeleteAnalysis removes an analysis and its personal puzzles.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<chess.v1.AnalysisOuterClass.DeleteAnalysisResponse> deleteAnalysis(
        chess.v1.AnalysisOuterClass.DeleteAnalysisRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getDeleteAnalysisMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * RenameAnalysis gives an analysis of the caller a name to find it by (empty clears it).
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<chess.v1.AnalysisOuterClass.RenameAnalysisResponse> renameAnalysis(
        chess.v1.AnalysisOuterClass.RenameAnalysisRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getRenameAnalysisMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * SetAnalysisShare turns the share link on or off.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<chess.v1.AnalysisOuterClass.SetAnalysisShareResponse> setAnalysisShare(
        chess.v1.AnalysisOuterClass.SetAnalysisShareRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getSetAnalysisShareMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * GetSharedAnalysis reads an analysis by the token of its share link; any signed-in user may.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<chess.v1.AnalysisOuterClass.GetSharedAnalysisResponse> getSharedAnalysis(
        chess.v1.AnalysisOuterClass.GetSharedAnalysisRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetSharedAnalysisMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * ListMyPuzzles lists the personal puzzles taken from the caller's mistakes (the answer is not in the list).
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<chess.v1.AnalysisOuterClass.ListMyPuzzlesResponse> listMyPuzzles(
        chess.v1.AnalysisOuterClass.ListMyPuzzlesRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListMyPuzzlesMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * SubmitMyPuzzle checks a move against the engine's move and records the attempt.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<chess.v1.AnalysisOuterClass.SubmitMyPuzzleResponse> submitMyPuzzle(
        chess.v1.AnalysisOuterClass.SubmitMyPuzzleRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getSubmitMyPuzzleMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_SAVE_ANALYSIS = 0;
  private static final int METHODID_LIST_ANALYSES = 1;
  private static final int METHODID_GET_ANALYSIS = 2;
  private static final int METHODID_DELETE_ANALYSIS = 3;
  private static final int METHODID_RENAME_ANALYSIS = 4;
  private static final int METHODID_SET_ANALYSIS_SHARE = 5;
  private static final int METHODID_GET_SHARED_ANALYSIS = 6;
  private static final int METHODID_LIST_MY_PUZZLES = 7;
  private static final int METHODID_SUBMIT_MY_PUZZLE = 8;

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
        case METHODID_SAVE_ANALYSIS:
          serviceImpl.saveAnalysis((chess.v1.AnalysisOuterClass.SaveAnalysisRequest) request,
              (io.grpc.stub.StreamObserver<chess.v1.AnalysisOuterClass.SaveAnalysisResponse>) responseObserver);
          break;
        case METHODID_LIST_ANALYSES:
          serviceImpl.listAnalyses((chess.v1.AnalysisOuterClass.ListAnalysesRequest) request,
              (io.grpc.stub.StreamObserver<chess.v1.AnalysisOuterClass.ListAnalysesResponse>) responseObserver);
          break;
        case METHODID_GET_ANALYSIS:
          serviceImpl.getAnalysis((chess.v1.AnalysisOuterClass.GetAnalysisRequest) request,
              (io.grpc.stub.StreamObserver<chess.v1.AnalysisOuterClass.GetAnalysisResponse>) responseObserver);
          break;
        case METHODID_DELETE_ANALYSIS:
          serviceImpl.deleteAnalysis((chess.v1.AnalysisOuterClass.DeleteAnalysisRequest) request,
              (io.grpc.stub.StreamObserver<chess.v1.AnalysisOuterClass.DeleteAnalysisResponse>) responseObserver);
          break;
        case METHODID_RENAME_ANALYSIS:
          serviceImpl.renameAnalysis((chess.v1.AnalysisOuterClass.RenameAnalysisRequest) request,
              (io.grpc.stub.StreamObserver<chess.v1.AnalysisOuterClass.RenameAnalysisResponse>) responseObserver);
          break;
        case METHODID_SET_ANALYSIS_SHARE:
          serviceImpl.setAnalysisShare((chess.v1.AnalysisOuterClass.SetAnalysisShareRequest) request,
              (io.grpc.stub.StreamObserver<chess.v1.AnalysisOuterClass.SetAnalysisShareResponse>) responseObserver);
          break;
        case METHODID_GET_SHARED_ANALYSIS:
          serviceImpl.getSharedAnalysis((chess.v1.AnalysisOuterClass.GetSharedAnalysisRequest) request,
              (io.grpc.stub.StreamObserver<chess.v1.AnalysisOuterClass.GetSharedAnalysisResponse>) responseObserver);
          break;
        case METHODID_LIST_MY_PUZZLES:
          serviceImpl.listMyPuzzles((chess.v1.AnalysisOuterClass.ListMyPuzzlesRequest) request,
              (io.grpc.stub.StreamObserver<chess.v1.AnalysisOuterClass.ListMyPuzzlesResponse>) responseObserver);
          break;
        case METHODID_SUBMIT_MY_PUZZLE:
          serviceImpl.submitMyPuzzle((chess.v1.AnalysisOuterClass.SubmitMyPuzzleRequest) request,
              (io.grpc.stub.StreamObserver<chess.v1.AnalysisOuterClass.SubmitMyPuzzleResponse>) responseObserver);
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
          getSaveAnalysisMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              chess.v1.AnalysisOuterClass.SaveAnalysisRequest,
              chess.v1.AnalysisOuterClass.SaveAnalysisResponse>(
                service, METHODID_SAVE_ANALYSIS)))
        .addMethod(
          getListAnalysesMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              chess.v1.AnalysisOuterClass.ListAnalysesRequest,
              chess.v1.AnalysisOuterClass.ListAnalysesResponse>(
                service, METHODID_LIST_ANALYSES)))
        .addMethod(
          getGetAnalysisMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              chess.v1.AnalysisOuterClass.GetAnalysisRequest,
              chess.v1.AnalysisOuterClass.GetAnalysisResponse>(
                service, METHODID_GET_ANALYSIS)))
        .addMethod(
          getDeleteAnalysisMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              chess.v1.AnalysisOuterClass.DeleteAnalysisRequest,
              chess.v1.AnalysisOuterClass.DeleteAnalysisResponse>(
                service, METHODID_DELETE_ANALYSIS)))
        .addMethod(
          getRenameAnalysisMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              chess.v1.AnalysisOuterClass.RenameAnalysisRequest,
              chess.v1.AnalysisOuterClass.RenameAnalysisResponse>(
                service, METHODID_RENAME_ANALYSIS)))
        .addMethod(
          getSetAnalysisShareMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              chess.v1.AnalysisOuterClass.SetAnalysisShareRequest,
              chess.v1.AnalysisOuterClass.SetAnalysisShareResponse>(
                service, METHODID_SET_ANALYSIS_SHARE)))
        .addMethod(
          getGetSharedAnalysisMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              chess.v1.AnalysisOuterClass.GetSharedAnalysisRequest,
              chess.v1.AnalysisOuterClass.GetSharedAnalysisResponse>(
                service, METHODID_GET_SHARED_ANALYSIS)))
        .addMethod(
          getListMyPuzzlesMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              chess.v1.AnalysisOuterClass.ListMyPuzzlesRequest,
              chess.v1.AnalysisOuterClass.ListMyPuzzlesResponse>(
                service, METHODID_LIST_MY_PUZZLES)))
        .addMethod(
          getSubmitMyPuzzleMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              chess.v1.AnalysisOuterClass.SubmitMyPuzzleRequest,
              chess.v1.AnalysisOuterClass.SubmitMyPuzzleResponse>(
                service, METHODID_SUBMIT_MY_PUZZLE)))
        .build();
  }

  private static abstract class AnalysisServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    AnalysisServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return chess.v1.AnalysisOuterClass.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("AnalysisService");
    }
  }

  private static final class AnalysisServiceFileDescriptorSupplier
      extends AnalysisServiceBaseDescriptorSupplier {
    AnalysisServiceFileDescriptorSupplier() {}
  }

  private static final class AnalysisServiceMethodDescriptorSupplier
      extends AnalysisServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final java.lang.String methodName;

    AnalysisServiceMethodDescriptorSupplier(java.lang.String methodName) {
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
      synchronized (AnalysisServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new AnalysisServiceFileDescriptorSupplier())
              .addMethod(getSaveAnalysisMethod())
              .addMethod(getListAnalysesMethod())
              .addMethod(getGetAnalysisMethod())
              .addMethod(getDeleteAnalysisMethod())
              .addMethod(getRenameAnalysisMethod())
              .addMethod(getSetAnalysisShareMethod())
              .addMethod(getGetSharedAnalysisMethod())
              .addMethod(getListMyPuzzlesMethod())
              .addMethod(getSubmitMyPuzzleMethod())
              .build();
        }
      }
    }
    return result;
  }
}
