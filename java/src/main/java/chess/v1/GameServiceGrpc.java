package chess.v1;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 * <pre>
 * GameService: online games, their clocks and quick pairing.
 * </pre>
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.69.1)",
    comments = "Source: chess/v1/chess.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class GameServiceGrpc {

  private GameServiceGrpc() {}

  public static final java.lang.String SERVICE_NAME = "chess.v1.GameService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<chess.v1.Chess.CreateGameRequest,
      chess.v1.Chess.CreateGameResponse> getCreateGameMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CreateGame",
      requestType = chess.v1.Chess.CreateGameRequest.class,
      responseType = chess.v1.Chess.CreateGameResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<chess.v1.Chess.CreateGameRequest,
      chess.v1.Chess.CreateGameResponse> getCreateGameMethod() {
    io.grpc.MethodDescriptor<chess.v1.Chess.CreateGameRequest, chess.v1.Chess.CreateGameResponse> getCreateGameMethod;
    if ((getCreateGameMethod = GameServiceGrpc.getCreateGameMethod) == null) {
      synchronized (GameServiceGrpc.class) {
        if ((getCreateGameMethod = GameServiceGrpc.getCreateGameMethod) == null) {
          GameServiceGrpc.getCreateGameMethod = getCreateGameMethod =
              io.grpc.MethodDescriptor.<chess.v1.Chess.CreateGameRequest, chess.v1.Chess.CreateGameResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CreateGame"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Chess.CreateGameRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Chess.CreateGameResponse.getDefaultInstance()))
              .setSchemaDescriptor(new GameServiceMethodDescriptorSupplier("CreateGame"))
              .build();
        }
      }
    }
    return getCreateGameMethod;
  }

  private static volatile io.grpc.MethodDescriptor<chess.v1.Chess.JoinGameRequest,
      chess.v1.Chess.JoinGameResponse> getJoinGameMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "JoinGame",
      requestType = chess.v1.Chess.JoinGameRequest.class,
      responseType = chess.v1.Chess.JoinGameResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<chess.v1.Chess.JoinGameRequest,
      chess.v1.Chess.JoinGameResponse> getJoinGameMethod() {
    io.grpc.MethodDescriptor<chess.v1.Chess.JoinGameRequest, chess.v1.Chess.JoinGameResponse> getJoinGameMethod;
    if ((getJoinGameMethod = GameServiceGrpc.getJoinGameMethod) == null) {
      synchronized (GameServiceGrpc.class) {
        if ((getJoinGameMethod = GameServiceGrpc.getJoinGameMethod) == null) {
          GameServiceGrpc.getJoinGameMethod = getJoinGameMethod =
              io.grpc.MethodDescriptor.<chess.v1.Chess.JoinGameRequest, chess.v1.Chess.JoinGameResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "JoinGame"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Chess.JoinGameRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Chess.JoinGameResponse.getDefaultInstance()))
              .setSchemaDescriptor(new GameServiceMethodDescriptorSupplier("JoinGame"))
              .build();
        }
      }
    }
    return getJoinGameMethod;
  }

  private static volatile io.grpc.MethodDescriptor<chess.v1.Chess.GetGameRequest,
      chess.v1.Chess.GetGameResponse> getGetGameMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetGame",
      requestType = chess.v1.Chess.GetGameRequest.class,
      responseType = chess.v1.Chess.GetGameResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<chess.v1.Chess.GetGameRequest,
      chess.v1.Chess.GetGameResponse> getGetGameMethod() {
    io.grpc.MethodDescriptor<chess.v1.Chess.GetGameRequest, chess.v1.Chess.GetGameResponse> getGetGameMethod;
    if ((getGetGameMethod = GameServiceGrpc.getGetGameMethod) == null) {
      synchronized (GameServiceGrpc.class) {
        if ((getGetGameMethod = GameServiceGrpc.getGetGameMethod) == null) {
          GameServiceGrpc.getGetGameMethod = getGetGameMethod =
              io.grpc.MethodDescriptor.<chess.v1.Chess.GetGameRequest, chess.v1.Chess.GetGameResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetGame"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Chess.GetGameRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Chess.GetGameResponse.getDefaultInstance()))
              .setSchemaDescriptor(new GameServiceMethodDescriptorSupplier("GetGame"))
              .build();
        }
      }
    }
    return getGetGameMethod;
  }

  private static volatile io.grpc.MethodDescriptor<chess.v1.Chess.ListMyGamesRequest,
      chess.v1.Chess.ListMyGamesResponse> getListMyGamesMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListMyGames",
      requestType = chess.v1.Chess.ListMyGamesRequest.class,
      responseType = chess.v1.Chess.ListMyGamesResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<chess.v1.Chess.ListMyGamesRequest,
      chess.v1.Chess.ListMyGamesResponse> getListMyGamesMethod() {
    io.grpc.MethodDescriptor<chess.v1.Chess.ListMyGamesRequest, chess.v1.Chess.ListMyGamesResponse> getListMyGamesMethod;
    if ((getListMyGamesMethod = GameServiceGrpc.getListMyGamesMethod) == null) {
      synchronized (GameServiceGrpc.class) {
        if ((getListMyGamesMethod = GameServiceGrpc.getListMyGamesMethod) == null) {
          GameServiceGrpc.getListMyGamesMethod = getListMyGamesMethod =
              io.grpc.MethodDescriptor.<chess.v1.Chess.ListMyGamesRequest, chess.v1.Chess.ListMyGamesResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListMyGames"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Chess.ListMyGamesRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Chess.ListMyGamesResponse.getDefaultInstance()))
              .setSchemaDescriptor(new GameServiceMethodDescriptorSupplier("ListMyGames"))
              .build();
        }
      }
    }
    return getListMyGamesMethod;
  }

  private static volatile io.grpc.MethodDescriptor<chess.v1.Chess.ReadyRequest,
      chess.v1.Chess.ReadyResponse> getReadyMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Ready",
      requestType = chess.v1.Chess.ReadyRequest.class,
      responseType = chess.v1.Chess.ReadyResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<chess.v1.Chess.ReadyRequest,
      chess.v1.Chess.ReadyResponse> getReadyMethod() {
    io.grpc.MethodDescriptor<chess.v1.Chess.ReadyRequest, chess.v1.Chess.ReadyResponse> getReadyMethod;
    if ((getReadyMethod = GameServiceGrpc.getReadyMethod) == null) {
      synchronized (GameServiceGrpc.class) {
        if ((getReadyMethod = GameServiceGrpc.getReadyMethod) == null) {
          GameServiceGrpc.getReadyMethod = getReadyMethod =
              io.grpc.MethodDescriptor.<chess.v1.Chess.ReadyRequest, chess.v1.Chess.ReadyResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Ready"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Chess.ReadyRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Chess.ReadyResponse.getDefaultInstance()))
              .setSchemaDescriptor(new GameServiceMethodDescriptorSupplier("Ready"))
              .build();
        }
      }
    }
    return getReadyMethod;
  }

  private static volatile io.grpc.MethodDescriptor<chess.v1.Chess.MakeMoveRequest,
      chess.v1.Chess.MakeMoveResponse> getMakeMoveMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "MakeMove",
      requestType = chess.v1.Chess.MakeMoveRequest.class,
      responseType = chess.v1.Chess.MakeMoveResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<chess.v1.Chess.MakeMoveRequest,
      chess.v1.Chess.MakeMoveResponse> getMakeMoveMethod() {
    io.grpc.MethodDescriptor<chess.v1.Chess.MakeMoveRequest, chess.v1.Chess.MakeMoveResponse> getMakeMoveMethod;
    if ((getMakeMoveMethod = GameServiceGrpc.getMakeMoveMethod) == null) {
      synchronized (GameServiceGrpc.class) {
        if ((getMakeMoveMethod = GameServiceGrpc.getMakeMoveMethod) == null) {
          GameServiceGrpc.getMakeMoveMethod = getMakeMoveMethod =
              io.grpc.MethodDescriptor.<chess.v1.Chess.MakeMoveRequest, chess.v1.Chess.MakeMoveResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "MakeMove"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Chess.MakeMoveRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Chess.MakeMoveResponse.getDefaultInstance()))
              .setSchemaDescriptor(new GameServiceMethodDescriptorSupplier("MakeMove"))
              .build();
        }
      }
    }
    return getMakeMoveMethod;
  }

  private static volatile io.grpc.MethodDescriptor<chess.v1.Chess.ResignRequest,
      chess.v1.Chess.ResignResponse> getResignMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Resign",
      requestType = chess.v1.Chess.ResignRequest.class,
      responseType = chess.v1.Chess.ResignResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<chess.v1.Chess.ResignRequest,
      chess.v1.Chess.ResignResponse> getResignMethod() {
    io.grpc.MethodDescriptor<chess.v1.Chess.ResignRequest, chess.v1.Chess.ResignResponse> getResignMethod;
    if ((getResignMethod = GameServiceGrpc.getResignMethod) == null) {
      synchronized (GameServiceGrpc.class) {
        if ((getResignMethod = GameServiceGrpc.getResignMethod) == null) {
          GameServiceGrpc.getResignMethod = getResignMethod =
              io.grpc.MethodDescriptor.<chess.v1.Chess.ResignRequest, chess.v1.Chess.ResignResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Resign"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Chess.ResignRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Chess.ResignResponse.getDefaultInstance()))
              .setSchemaDescriptor(new GameServiceMethodDescriptorSupplier("Resign"))
              .build();
        }
      }
    }
    return getResignMethod;
  }

  private static volatile io.grpc.MethodDescriptor<chess.v1.Chess.AbortRequest,
      chess.v1.Chess.AbortResponse> getAbortMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Abort",
      requestType = chess.v1.Chess.AbortRequest.class,
      responseType = chess.v1.Chess.AbortResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<chess.v1.Chess.AbortRequest,
      chess.v1.Chess.AbortResponse> getAbortMethod() {
    io.grpc.MethodDescriptor<chess.v1.Chess.AbortRequest, chess.v1.Chess.AbortResponse> getAbortMethod;
    if ((getAbortMethod = GameServiceGrpc.getAbortMethod) == null) {
      synchronized (GameServiceGrpc.class) {
        if ((getAbortMethod = GameServiceGrpc.getAbortMethod) == null) {
          GameServiceGrpc.getAbortMethod = getAbortMethod =
              io.grpc.MethodDescriptor.<chess.v1.Chess.AbortRequest, chess.v1.Chess.AbortResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Abort"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Chess.AbortRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Chess.AbortResponse.getDefaultInstance()))
              .setSchemaDescriptor(new GameServiceMethodDescriptorSupplier("Abort"))
              .build();
        }
      }
    }
    return getAbortMethod;
  }

  private static volatile io.grpc.MethodDescriptor<chess.v1.Chess.OfferDrawRequest,
      chess.v1.Chess.OfferDrawResponse> getOfferDrawMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "OfferDraw",
      requestType = chess.v1.Chess.OfferDrawRequest.class,
      responseType = chess.v1.Chess.OfferDrawResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<chess.v1.Chess.OfferDrawRequest,
      chess.v1.Chess.OfferDrawResponse> getOfferDrawMethod() {
    io.grpc.MethodDescriptor<chess.v1.Chess.OfferDrawRequest, chess.v1.Chess.OfferDrawResponse> getOfferDrawMethod;
    if ((getOfferDrawMethod = GameServiceGrpc.getOfferDrawMethod) == null) {
      synchronized (GameServiceGrpc.class) {
        if ((getOfferDrawMethod = GameServiceGrpc.getOfferDrawMethod) == null) {
          GameServiceGrpc.getOfferDrawMethod = getOfferDrawMethod =
              io.grpc.MethodDescriptor.<chess.v1.Chess.OfferDrawRequest, chess.v1.Chess.OfferDrawResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "OfferDraw"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Chess.OfferDrawRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Chess.OfferDrawResponse.getDefaultInstance()))
              .setSchemaDescriptor(new GameServiceMethodDescriptorSupplier("OfferDraw"))
              .build();
        }
      }
    }
    return getOfferDrawMethod;
  }

  private static volatile io.grpc.MethodDescriptor<chess.v1.Chess.RespondDrawRequest,
      chess.v1.Chess.RespondDrawResponse> getRespondDrawMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "RespondDraw",
      requestType = chess.v1.Chess.RespondDrawRequest.class,
      responseType = chess.v1.Chess.RespondDrawResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<chess.v1.Chess.RespondDrawRequest,
      chess.v1.Chess.RespondDrawResponse> getRespondDrawMethod() {
    io.grpc.MethodDescriptor<chess.v1.Chess.RespondDrawRequest, chess.v1.Chess.RespondDrawResponse> getRespondDrawMethod;
    if ((getRespondDrawMethod = GameServiceGrpc.getRespondDrawMethod) == null) {
      synchronized (GameServiceGrpc.class) {
        if ((getRespondDrawMethod = GameServiceGrpc.getRespondDrawMethod) == null) {
          GameServiceGrpc.getRespondDrawMethod = getRespondDrawMethod =
              io.grpc.MethodDescriptor.<chess.v1.Chess.RespondDrawRequest, chess.v1.Chess.RespondDrawResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "RespondDraw"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Chess.RespondDrawRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Chess.RespondDrawResponse.getDefaultInstance()))
              .setSchemaDescriptor(new GameServiceMethodDescriptorSupplier("RespondDraw"))
              .build();
        }
      }
    }
    return getRespondDrawMethod;
  }

  private static volatile io.grpc.MethodDescriptor<chess.v1.Chess.OfferTakebackRequest,
      chess.v1.Chess.OfferTakebackResponse> getOfferTakebackMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "OfferTakeback",
      requestType = chess.v1.Chess.OfferTakebackRequest.class,
      responseType = chess.v1.Chess.OfferTakebackResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<chess.v1.Chess.OfferTakebackRequest,
      chess.v1.Chess.OfferTakebackResponse> getOfferTakebackMethod() {
    io.grpc.MethodDescriptor<chess.v1.Chess.OfferTakebackRequest, chess.v1.Chess.OfferTakebackResponse> getOfferTakebackMethod;
    if ((getOfferTakebackMethod = GameServiceGrpc.getOfferTakebackMethod) == null) {
      synchronized (GameServiceGrpc.class) {
        if ((getOfferTakebackMethod = GameServiceGrpc.getOfferTakebackMethod) == null) {
          GameServiceGrpc.getOfferTakebackMethod = getOfferTakebackMethod =
              io.grpc.MethodDescriptor.<chess.v1.Chess.OfferTakebackRequest, chess.v1.Chess.OfferTakebackResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "OfferTakeback"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Chess.OfferTakebackRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Chess.OfferTakebackResponse.getDefaultInstance()))
              .setSchemaDescriptor(new GameServiceMethodDescriptorSupplier("OfferTakeback"))
              .build();
        }
      }
    }
    return getOfferTakebackMethod;
  }

  private static volatile io.grpc.MethodDescriptor<chess.v1.Chess.RespondTakebackRequest,
      chess.v1.Chess.RespondTakebackResponse> getRespondTakebackMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "RespondTakeback",
      requestType = chess.v1.Chess.RespondTakebackRequest.class,
      responseType = chess.v1.Chess.RespondTakebackResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<chess.v1.Chess.RespondTakebackRequest,
      chess.v1.Chess.RespondTakebackResponse> getRespondTakebackMethod() {
    io.grpc.MethodDescriptor<chess.v1.Chess.RespondTakebackRequest, chess.v1.Chess.RespondTakebackResponse> getRespondTakebackMethod;
    if ((getRespondTakebackMethod = GameServiceGrpc.getRespondTakebackMethod) == null) {
      synchronized (GameServiceGrpc.class) {
        if ((getRespondTakebackMethod = GameServiceGrpc.getRespondTakebackMethod) == null) {
          GameServiceGrpc.getRespondTakebackMethod = getRespondTakebackMethod =
              io.grpc.MethodDescriptor.<chess.v1.Chess.RespondTakebackRequest, chess.v1.Chess.RespondTakebackResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "RespondTakeback"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Chess.RespondTakebackRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Chess.RespondTakebackResponse.getDefaultInstance()))
              .setSchemaDescriptor(new GameServiceMethodDescriptorSupplier("RespondTakeback"))
              .build();
        }
      }
    }
    return getRespondTakebackMethod;
  }

  private static volatile io.grpc.MethodDescriptor<chess.v1.Chess.ClaimDrawRequest,
      chess.v1.Chess.ClaimDrawResponse> getClaimDrawMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ClaimDraw",
      requestType = chess.v1.Chess.ClaimDrawRequest.class,
      responseType = chess.v1.Chess.ClaimDrawResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<chess.v1.Chess.ClaimDrawRequest,
      chess.v1.Chess.ClaimDrawResponse> getClaimDrawMethod() {
    io.grpc.MethodDescriptor<chess.v1.Chess.ClaimDrawRequest, chess.v1.Chess.ClaimDrawResponse> getClaimDrawMethod;
    if ((getClaimDrawMethod = GameServiceGrpc.getClaimDrawMethod) == null) {
      synchronized (GameServiceGrpc.class) {
        if ((getClaimDrawMethod = GameServiceGrpc.getClaimDrawMethod) == null) {
          GameServiceGrpc.getClaimDrawMethod = getClaimDrawMethod =
              io.grpc.MethodDescriptor.<chess.v1.Chess.ClaimDrawRequest, chess.v1.Chess.ClaimDrawResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ClaimDraw"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Chess.ClaimDrawRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Chess.ClaimDrawResponse.getDefaultInstance()))
              .setSchemaDescriptor(new GameServiceMethodDescriptorSupplier("ClaimDraw"))
              .build();
        }
      }
    }
    return getClaimDrawMethod;
  }

  private static volatile io.grpc.MethodDescriptor<chess.v1.Chess.ClaimTimeoutRequest,
      chess.v1.Chess.ClaimTimeoutResponse> getClaimTimeoutMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ClaimTimeout",
      requestType = chess.v1.Chess.ClaimTimeoutRequest.class,
      responseType = chess.v1.Chess.ClaimTimeoutResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<chess.v1.Chess.ClaimTimeoutRequest,
      chess.v1.Chess.ClaimTimeoutResponse> getClaimTimeoutMethod() {
    io.grpc.MethodDescriptor<chess.v1.Chess.ClaimTimeoutRequest, chess.v1.Chess.ClaimTimeoutResponse> getClaimTimeoutMethod;
    if ((getClaimTimeoutMethod = GameServiceGrpc.getClaimTimeoutMethod) == null) {
      synchronized (GameServiceGrpc.class) {
        if ((getClaimTimeoutMethod = GameServiceGrpc.getClaimTimeoutMethod) == null) {
          GameServiceGrpc.getClaimTimeoutMethod = getClaimTimeoutMethod =
              io.grpc.MethodDescriptor.<chess.v1.Chess.ClaimTimeoutRequest, chess.v1.Chess.ClaimTimeoutResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ClaimTimeout"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Chess.ClaimTimeoutRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Chess.ClaimTimeoutResponse.getDefaultInstance()))
              .setSchemaDescriptor(new GameServiceMethodDescriptorSupplier("ClaimTimeout"))
              .build();
        }
      }
    }
    return getClaimTimeoutMethod;
  }

  private static volatile io.grpc.MethodDescriptor<chess.v1.Chess.WatchGameRequest,
      chess.v1.Chess.WatchGameResponse> getWatchGameMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "WatchGame",
      requestType = chess.v1.Chess.WatchGameRequest.class,
      responseType = chess.v1.Chess.WatchGameResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.SERVER_STREAMING)
  public static io.grpc.MethodDescriptor<chess.v1.Chess.WatchGameRequest,
      chess.v1.Chess.WatchGameResponse> getWatchGameMethod() {
    io.grpc.MethodDescriptor<chess.v1.Chess.WatchGameRequest, chess.v1.Chess.WatchGameResponse> getWatchGameMethod;
    if ((getWatchGameMethod = GameServiceGrpc.getWatchGameMethod) == null) {
      synchronized (GameServiceGrpc.class) {
        if ((getWatchGameMethod = GameServiceGrpc.getWatchGameMethod) == null) {
          GameServiceGrpc.getWatchGameMethod = getWatchGameMethod =
              io.grpc.MethodDescriptor.<chess.v1.Chess.WatchGameRequest, chess.v1.Chess.WatchGameResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.SERVER_STREAMING)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "WatchGame"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Chess.WatchGameRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Chess.WatchGameResponse.getDefaultInstance()))
              .setSchemaDescriptor(new GameServiceMethodDescriptorSupplier("WatchGame"))
              .build();
        }
      }
    }
    return getWatchGameMethod;
  }

  private static volatile io.grpc.MethodDescriptor<chess.v1.Chess.JoinQueueRequest,
      chess.v1.Chess.JoinQueueResponse> getJoinQueueMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "JoinQueue",
      requestType = chess.v1.Chess.JoinQueueRequest.class,
      responseType = chess.v1.Chess.JoinQueueResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<chess.v1.Chess.JoinQueueRequest,
      chess.v1.Chess.JoinQueueResponse> getJoinQueueMethod() {
    io.grpc.MethodDescriptor<chess.v1.Chess.JoinQueueRequest, chess.v1.Chess.JoinQueueResponse> getJoinQueueMethod;
    if ((getJoinQueueMethod = GameServiceGrpc.getJoinQueueMethod) == null) {
      synchronized (GameServiceGrpc.class) {
        if ((getJoinQueueMethod = GameServiceGrpc.getJoinQueueMethod) == null) {
          GameServiceGrpc.getJoinQueueMethod = getJoinQueueMethod =
              io.grpc.MethodDescriptor.<chess.v1.Chess.JoinQueueRequest, chess.v1.Chess.JoinQueueResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "JoinQueue"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Chess.JoinQueueRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Chess.JoinQueueResponse.getDefaultInstance()))
              .setSchemaDescriptor(new GameServiceMethodDescriptorSupplier("JoinQueue"))
              .build();
        }
      }
    }
    return getJoinQueueMethod;
  }

  private static volatile io.grpc.MethodDescriptor<chess.v1.Chess.PollQueueRequest,
      chess.v1.Chess.PollQueueResponse> getPollQueueMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "PollQueue",
      requestType = chess.v1.Chess.PollQueueRequest.class,
      responseType = chess.v1.Chess.PollQueueResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<chess.v1.Chess.PollQueueRequest,
      chess.v1.Chess.PollQueueResponse> getPollQueueMethod() {
    io.grpc.MethodDescriptor<chess.v1.Chess.PollQueueRequest, chess.v1.Chess.PollQueueResponse> getPollQueueMethod;
    if ((getPollQueueMethod = GameServiceGrpc.getPollQueueMethod) == null) {
      synchronized (GameServiceGrpc.class) {
        if ((getPollQueueMethod = GameServiceGrpc.getPollQueueMethod) == null) {
          GameServiceGrpc.getPollQueueMethod = getPollQueueMethod =
              io.grpc.MethodDescriptor.<chess.v1.Chess.PollQueueRequest, chess.v1.Chess.PollQueueResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "PollQueue"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Chess.PollQueueRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Chess.PollQueueResponse.getDefaultInstance()))
              .setSchemaDescriptor(new GameServiceMethodDescriptorSupplier("PollQueue"))
              .build();
        }
      }
    }
    return getPollQueueMethod;
  }

  private static volatile io.grpc.MethodDescriptor<chess.v1.Chess.LeaveQueueRequest,
      chess.v1.Chess.LeaveQueueResponse> getLeaveQueueMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "LeaveQueue",
      requestType = chess.v1.Chess.LeaveQueueRequest.class,
      responseType = chess.v1.Chess.LeaveQueueResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<chess.v1.Chess.LeaveQueueRequest,
      chess.v1.Chess.LeaveQueueResponse> getLeaveQueueMethod() {
    io.grpc.MethodDescriptor<chess.v1.Chess.LeaveQueueRequest, chess.v1.Chess.LeaveQueueResponse> getLeaveQueueMethod;
    if ((getLeaveQueueMethod = GameServiceGrpc.getLeaveQueueMethod) == null) {
      synchronized (GameServiceGrpc.class) {
        if ((getLeaveQueueMethod = GameServiceGrpc.getLeaveQueueMethod) == null) {
          GameServiceGrpc.getLeaveQueueMethod = getLeaveQueueMethod =
              io.grpc.MethodDescriptor.<chess.v1.Chess.LeaveQueueRequest, chess.v1.Chess.LeaveQueueResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "LeaveQueue"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Chess.LeaveQueueRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Chess.LeaveQueueResponse.getDefaultInstance()))
              .setSchemaDescriptor(new GameServiceMethodDescriptorSupplier("LeaveQueue"))
              .build();
        }
      }
    }
    return getLeaveQueueMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static GameServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<GameServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<GameServiceStub>() {
        @java.lang.Override
        public GameServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new GameServiceStub(channel, callOptions);
        }
      };
    return GameServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static GameServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<GameServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<GameServiceBlockingStub>() {
        @java.lang.Override
        public GameServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new GameServiceBlockingStub(channel, callOptions);
        }
      };
    return GameServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static GameServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<GameServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<GameServiceFutureStub>() {
        @java.lang.Override
        public GameServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new GameServiceFutureStub(channel, callOptions);
        }
      };
    return GameServiceFutureStub.newStub(factory, channel);
  }

  /**
   * <pre>
   * GameService: online games, their clocks and quick pairing.
   * </pre>
   */
  public interface AsyncService {

    /**
     * <pre>
     * CreateGame opens a game as a challenge: for one invited user, or open (quick pairing makes these too).
     * </pre>
     */
    default void createGame(chess.v1.Chess.CreateGameRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Chess.CreateGameResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCreateGameMethod(), responseObserver);
    }

    /**
     * <pre>
     * JoinGame takes the free seat of an open or invited game.
     * </pre>
     */
    default void joinGame(chess.v1.Chess.JoinGameRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Chess.JoinGameResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getJoinGameMethod(), responseObserver);
    }

    /**
     * <pre>
     * GetGame returns the state and the moves of a game.
     * </pre>
     */
    default void getGame(chess.v1.Chess.GetGameRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Chess.GetGameResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetGameMethod(), responseObserver);
    }

    /**
     * <pre>
     * ListMyGames lists the games the user plays, newest first.
     * </pre>
     */
    default void listMyGames(chess.v1.Chess.ListMyGamesRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Chess.ListMyGamesResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListMyGamesMethod(), responseObserver);
    }

    /**
     * <pre>
     * Ready is the handshake of a player: when both are ready the game starts and White's clock runs.
     * </pre>
     */
    default void ready(chess.v1.Chess.ReadyRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Chess.ReadyResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getReadyMethod(), responseObserver);
    }

    /**
     * <pre>
     * MakeMove plays a move. client_move_id makes a retry return the original result; expected_version rejects a stale client.
     * </pre>
     */
    default void makeMove(chess.v1.Chess.MakeMoveRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Chess.MakeMoveResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getMakeMoveMethod(), responseObserver);
    }

    /**
     */
    default void resign(chess.v1.Chess.ResignRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Chess.ResignResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getResignMethod(), responseObserver);
    }

    /**
     * <pre>
     * Abort ends a game that has not really started (no move of the opponent yet) with no result.
     * </pre>
     */
    default void abort(chess.v1.Chess.AbortRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Chess.AbortResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getAbortMethod(), responseObserver);
    }

    /**
     * <pre>
     * OfferDraw offers a draw; it only counts when the opponent accepts (RespondDraw).
     * </pre>
     */
    default void offerDraw(chess.v1.Chess.OfferDrawRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Chess.OfferDrawResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getOfferDrawMethod(), responseObserver);
    }

    /**
     */
    default void respondDraw(chess.v1.Chess.RespondDrawRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Chess.RespondDrawResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getRespondDrawMethod(), responseObserver);
    }

    /**
     * <pre>
     * OfferTakeback asks the opponent to undo the caller's last move (only right after moving; not in a tournament game).
     * </pre>
     */
    default void offerTakeback(chess.v1.Chess.OfferTakebackRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Chess.OfferTakebackResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getOfferTakebackMethod(), responseObserver);
    }

    /**
     * <pre>
     * RespondTakeback accepts (the move is removed, the mover gets its clock back) or declines the offer.
     * </pre>
     */
    default void respondTakeback(chess.v1.Chess.RespondTakebackRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Chess.RespondTakebackResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getRespondTakebackMethod(), responseObserver);
    }

    /**
     * <pre>
     * ClaimDraw claims a draw by threefold repetition or the 50-move rule. No consent is needed: a valid claim ends the game
     * at once, an invalid one leaves it as it is (valid = false in the reply).
     * </pre>
     */
    default void claimDraw(chess.v1.Chess.ClaimDrawRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Chess.ClaimDrawResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getClaimDrawMethod(), responseObserver);
    }

    /**
     * <pre>
     * ClaimTimeout claims the win when the clock of the opponent has run out.
     * </pre>
     */
    default void claimTimeout(chess.v1.Chess.ClaimTimeoutRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Chess.ClaimTimeoutResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getClaimTimeoutMethod(), responseObserver);
    }

    /**
     * <pre>
     * WatchGame streams the events of a game after `after_version` (the Last-Event-ID of SSE): the missed events first, then
     * the live ones, with a heartbeat. Every event carries the whole state, so a client that missed some can simply take the latest.
     * </pre>
     */
    default void watchGame(chess.v1.Chess.WatchGameRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Chess.WatchGameResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getWatchGameMethod(), responseObserver);
    }

    /**
     * <pre>
     * JoinQueue puts the user in the quick pairing queue (or returns the current ticket).
     * </pre>
     */
    default void joinQueue(chess.v1.Chess.JoinQueueRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Chess.JoinQueueResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getJoinQueueMethod(), responseObserver);
    }

    /**
     * <pre>
     * PollQueue keeps the ticket alive (heartbeat) and tells whether a game was found.
     * </pre>
     */
    default void pollQueue(chess.v1.Chess.PollQueueRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Chess.PollQueueResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getPollQueueMethod(), responseObserver);
    }

    /**
     */
    default void leaveQueue(chess.v1.Chess.LeaveQueueRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Chess.LeaveQueueResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getLeaveQueueMethod(), responseObserver);
    }
  }

  /**
   * Base class for the server implementation of the service GameService.
   * <pre>
   * GameService: online games, their clocks and quick pairing.
   * </pre>
   */
  public static abstract class GameServiceImplBase
      implements io.grpc.BindableService, AsyncService {

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return GameServiceGrpc.bindService(this);
    }
  }

  /**
   * A stub to allow clients to do asynchronous rpc calls to service GameService.
   * <pre>
   * GameService: online games, their clocks and quick pairing.
   * </pre>
   */
  public static final class GameServiceStub
      extends io.grpc.stub.AbstractAsyncStub<GameServiceStub> {
    private GameServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected GameServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new GameServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * CreateGame opens a game as a challenge: for one invited user, or open (quick pairing makes these too).
     * </pre>
     */
    public void createGame(chess.v1.Chess.CreateGameRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Chess.CreateGameResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCreateGameMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * JoinGame takes the free seat of an open or invited game.
     * </pre>
     */
    public void joinGame(chess.v1.Chess.JoinGameRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Chess.JoinGameResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getJoinGameMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * GetGame returns the state and the moves of a game.
     * </pre>
     */
    public void getGame(chess.v1.Chess.GetGameRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Chess.GetGameResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetGameMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * ListMyGames lists the games the user plays, newest first.
     * </pre>
     */
    public void listMyGames(chess.v1.Chess.ListMyGamesRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Chess.ListMyGamesResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListMyGamesMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * Ready is the handshake of a player: when both are ready the game starts and White's clock runs.
     * </pre>
     */
    public void ready(chess.v1.Chess.ReadyRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Chess.ReadyResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getReadyMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * MakeMove plays a move. client_move_id makes a retry return the original result; expected_version rejects a stale client.
     * </pre>
     */
    public void makeMove(chess.v1.Chess.MakeMoveRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Chess.MakeMoveResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getMakeMoveMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void resign(chess.v1.Chess.ResignRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Chess.ResignResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getResignMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * Abort ends a game that has not really started (no move of the opponent yet) with no result.
     * </pre>
     */
    public void abort(chess.v1.Chess.AbortRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Chess.AbortResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getAbortMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * OfferDraw offers a draw; it only counts when the opponent accepts (RespondDraw).
     * </pre>
     */
    public void offerDraw(chess.v1.Chess.OfferDrawRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Chess.OfferDrawResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getOfferDrawMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void respondDraw(chess.v1.Chess.RespondDrawRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Chess.RespondDrawResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getRespondDrawMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * OfferTakeback asks the opponent to undo the caller's last move (only right after moving; not in a tournament game).
     * </pre>
     */
    public void offerTakeback(chess.v1.Chess.OfferTakebackRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Chess.OfferTakebackResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getOfferTakebackMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * RespondTakeback accepts (the move is removed, the mover gets its clock back) or declines the offer.
     * </pre>
     */
    public void respondTakeback(chess.v1.Chess.RespondTakebackRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Chess.RespondTakebackResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getRespondTakebackMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * ClaimDraw claims a draw by threefold repetition or the 50-move rule. No consent is needed: a valid claim ends the game
     * at once, an invalid one leaves it as it is (valid = false in the reply).
     * </pre>
     */
    public void claimDraw(chess.v1.Chess.ClaimDrawRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Chess.ClaimDrawResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getClaimDrawMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * ClaimTimeout claims the win when the clock of the opponent has run out.
     * </pre>
     */
    public void claimTimeout(chess.v1.Chess.ClaimTimeoutRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Chess.ClaimTimeoutResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getClaimTimeoutMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * WatchGame streams the events of a game after `after_version` (the Last-Event-ID of SSE): the missed events first, then
     * the live ones, with a heartbeat. Every event carries the whole state, so a client that missed some can simply take the latest.
     * </pre>
     */
    public void watchGame(chess.v1.Chess.WatchGameRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Chess.WatchGameResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncServerStreamingCall(
          getChannel().newCall(getWatchGameMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * JoinQueue puts the user in the quick pairing queue (or returns the current ticket).
     * </pre>
     */
    public void joinQueue(chess.v1.Chess.JoinQueueRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Chess.JoinQueueResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getJoinQueueMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * PollQueue keeps the ticket alive (heartbeat) and tells whether a game was found.
     * </pre>
     */
    public void pollQueue(chess.v1.Chess.PollQueueRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Chess.PollQueueResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getPollQueueMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void leaveQueue(chess.v1.Chess.LeaveQueueRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Chess.LeaveQueueResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getLeaveQueueMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   * A stub to allow clients to do synchronous rpc calls to service GameService.
   * <pre>
   * GameService: online games, their clocks and quick pairing.
   * </pre>
   */
  public static final class GameServiceBlockingStub
      extends io.grpc.stub.AbstractBlockingStub<GameServiceBlockingStub> {
    private GameServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected GameServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new GameServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * CreateGame opens a game as a challenge: for one invited user, or open (quick pairing makes these too).
     * </pre>
     */
    public chess.v1.Chess.CreateGameResponse createGame(chess.v1.Chess.CreateGameRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCreateGameMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * JoinGame takes the free seat of an open or invited game.
     * </pre>
     */
    public chess.v1.Chess.JoinGameResponse joinGame(chess.v1.Chess.JoinGameRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getJoinGameMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * GetGame returns the state and the moves of a game.
     * </pre>
     */
    public chess.v1.Chess.GetGameResponse getGame(chess.v1.Chess.GetGameRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetGameMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * ListMyGames lists the games the user plays, newest first.
     * </pre>
     */
    public chess.v1.Chess.ListMyGamesResponse listMyGames(chess.v1.Chess.ListMyGamesRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListMyGamesMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Ready is the handshake of a player: when both are ready the game starts and White's clock runs.
     * </pre>
     */
    public chess.v1.Chess.ReadyResponse ready(chess.v1.Chess.ReadyRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getReadyMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * MakeMove plays a move. client_move_id makes a retry return the original result; expected_version rejects a stale client.
     * </pre>
     */
    public chess.v1.Chess.MakeMoveResponse makeMove(chess.v1.Chess.MakeMoveRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getMakeMoveMethod(), getCallOptions(), request);
    }

    /**
     */
    public chess.v1.Chess.ResignResponse resign(chess.v1.Chess.ResignRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getResignMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Abort ends a game that has not really started (no move of the opponent yet) with no result.
     * </pre>
     */
    public chess.v1.Chess.AbortResponse abort(chess.v1.Chess.AbortRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getAbortMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * OfferDraw offers a draw; it only counts when the opponent accepts (RespondDraw).
     * </pre>
     */
    public chess.v1.Chess.OfferDrawResponse offerDraw(chess.v1.Chess.OfferDrawRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getOfferDrawMethod(), getCallOptions(), request);
    }

    /**
     */
    public chess.v1.Chess.RespondDrawResponse respondDraw(chess.v1.Chess.RespondDrawRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getRespondDrawMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * OfferTakeback asks the opponent to undo the caller's last move (only right after moving; not in a tournament game).
     * </pre>
     */
    public chess.v1.Chess.OfferTakebackResponse offerTakeback(chess.v1.Chess.OfferTakebackRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getOfferTakebackMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * RespondTakeback accepts (the move is removed, the mover gets its clock back) or declines the offer.
     * </pre>
     */
    public chess.v1.Chess.RespondTakebackResponse respondTakeback(chess.v1.Chess.RespondTakebackRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getRespondTakebackMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * ClaimDraw claims a draw by threefold repetition or the 50-move rule. No consent is needed: a valid claim ends the game
     * at once, an invalid one leaves it as it is (valid = false in the reply).
     * </pre>
     */
    public chess.v1.Chess.ClaimDrawResponse claimDraw(chess.v1.Chess.ClaimDrawRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getClaimDrawMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * ClaimTimeout claims the win when the clock of the opponent has run out.
     * </pre>
     */
    public chess.v1.Chess.ClaimTimeoutResponse claimTimeout(chess.v1.Chess.ClaimTimeoutRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getClaimTimeoutMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * WatchGame streams the events of a game after `after_version` (the Last-Event-ID of SSE): the missed events first, then
     * the live ones, with a heartbeat. Every event carries the whole state, so a client that missed some can simply take the latest.
     * </pre>
     */
    public java.util.Iterator<chess.v1.Chess.WatchGameResponse> watchGame(
        chess.v1.Chess.WatchGameRequest request) {
      return io.grpc.stub.ClientCalls.blockingServerStreamingCall(
          getChannel(), getWatchGameMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * JoinQueue puts the user in the quick pairing queue (or returns the current ticket).
     * </pre>
     */
    public chess.v1.Chess.JoinQueueResponse joinQueue(chess.v1.Chess.JoinQueueRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getJoinQueueMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * PollQueue keeps the ticket alive (heartbeat) and tells whether a game was found.
     * </pre>
     */
    public chess.v1.Chess.PollQueueResponse pollQueue(chess.v1.Chess.PollQueueRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getPollQueueMethod(), getCallOptions(), request);
    }

    /**
     */
    public chess.v1.Chess.LeaveQueueResponse leaveQueue(chess.v1.Chess.LeaveQueueRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getLeaveQueueMethod(), getCallOptions(), request);
    }
  }

  /**
   * A stub to allow clients to do ListenableFuture-style rpc calls to service GameService.
   * <pre>
   * GameService: online games, their clocks and quick pairing.
   * </pre>
   */
  public static final class GameServiceFutureStub
      extends io.grpc.stub.AbstractFutureStub<GameServiceFutureStub> {
    private GameServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected GameServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new GameServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * CreateGame opens a game as a challenge: for one invited user, or open (quick pairing makes these too).
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<chess.v1.Chess.CreateGameResponse> createGame(
        chess.v1.Chess.CreateGameRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCreateGameMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * JoinGame takes the free seat of an open or invited game.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<chess.v1.Chess.JoinGameResponse> joinGame(
        chess.v1.Chess.JoinGameRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getJoinGameMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * GetGame returns the state and the moves of a game.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<chess.v1.Chess.GetGameResponse> getGame(
        chess.v1.Chess.GetGameRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetGameMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * ListMyGames lists the games the user plays, newest first.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<chess.v1.Chess.ListMyGamesResponse> listMyGames(
        chess.v1.Chess.ListMyGamesRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListMyGamesMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * Ready is the handshake of a player: when both are ready the game starts and White's clock runs.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<chess.v1.Chess.ReadyResponse> ready(
        chess.v1.Chess.ReadyRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getReadyMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * MakeMove plays a move. client_move_id makes a retry return the original result; expected_version rejects a stale client.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<chess.v1.Chess.MakeMoveResponse> makeMove(
        chess.v1.Chess.MakeMoveRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getMakeMoveMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<chess.v1.Chess.ResignResponse> resign(
        chess.v1.Chess.ResignRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getResignMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * Abort ends a game that has not really started (no move of the opponent yet) with no result.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<chess.v1.Chess.AbortResponse> abort(
        chess.v1.Chess.AbortRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getAbortMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * OfferDraw offers a draw; it only counts when the opponent accepts (RespondDraw).
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<chess.v1.Chess.OfferDrawResponse> offerDraw(
        chess.v1.Chess.OfferDrawRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getOfferDrawMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<chess.v1.Chess.RespondDrawResponse> respondDraw(
        chess.v1.Chess.RespondDrawRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getRespondDrawMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * OfferTakeback asks the opponent to undo the caller's last move (only right after moving; not in a tournament game).
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<chess.v1.Chess.OfferTakebackResponse> offerTakeback(
        chess.v1.Chess.OfferTakebackRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getOfferTakebackMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * RespondTakeback accepts (the move is removed, the mover gets its clock back) or declines the offer.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<chess.v1.Chess.RespondTakebackResponse> respondTakeback(
        chess.v1.Chess.RespondTakebackRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getRespondTakebackMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * ClaimDraw claims a draw by threefold repetition or the 50-move rule. No consent is needed: a valid claim ends the game
     * at once, an invalid one leaves it as it is (valid = false in the reply).
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<chess.v1.Chess.ClaimDrawResponse> claimDraw(
        chess.v1.Chess.ClaimDrawRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getClaimDrawMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * ClaimTimeout claims the win when the clock of the opponent has run out.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<chess.v1.Chess.ClaimTimeoutResponse> claimTimeout(
        chess.v1.Chess.ClaimTimeoutRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getClaimTimeoutMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * JoinQueue puts the user in the quick pairing queue (or returns the current ticket).
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<chess.v1.Chess.JoinQueueResponse> joinQueue(
        chess.v1.Chess.JoinQueueRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getJoinQueueMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * PollQueue keeps the ticket alive (heartbeat) and tells whether a game was found.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<chess.v1.Chess.PollQueueResponse> pollQueue(
        chess.v1.Chess.PollQueueRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getPollQueueMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<chess.v1.Chess.LeaveQueueResponse> leaveQueue(
        chess.v1.Chess.LeaveQueueRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getLeaveQueueMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_CREATE_GAME = 0;
  private static final int METHODID_JOIN_GAME = 1;
  private static final int METHODID_GET_GAME = 2;
  private static final int METHODID_LIST_MY_GAMES = 3;
  private static final int METHODID_READY = 4;
  private static final int METHODID_MAKE_MOVE = 5;
  private static final int METHODID_RESIGN = 6;
  private static final int METHODID_ABORT = 7;
  private static final int METHODID_OFFER_DRAW = 8;
  private static final int METHODID_RESPOND_DRAW = 9;
  private static final int METHODID_OFFER_TAKEBACK = 10;
  private static final int METHODID_RESPOND_TAKEBACK = 11;
  private static final int METHODID_CLAIM_DRAW = 12;
  private static final int METHODID_CLAIM_TIMEOUT = 13;
  private static final int METHODID_WATCH_GAME = 14;
  private static final int METHODID_JOIN_QUEUE = 15;
  private static final int METHODID_POLL_QUEUE = 16;
  private static final int METHODID_LEAVE_QUEUE = 17;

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
        case METHODID_CREATE_GAME:
          serviceImpl.createGame((chess.v1.Chess.CreateGameRequest) request,
              (io.grpc.stub.StreamObserver<chess.v1.Chess.CreateGameResponse>) responseObserver);
          break;
        case METHODID_JOIN_GAME:
          serviceImpl.joinGame((chess.v1.Chess.JoinGameRequest) request,
              (io.grpc.stub.StreamObserver<chess.v1.Chess.JoinGameResponse>) responseObserver);
          break;
        case METHODID_GET_GAME:
          serviceImpl.getGame((chess.v1.Chess.GetGameRequest) request,
              (io.grpc.stub.StreamObserver<chess.v1.Chess.GetGameResponse>) responseObserver);
          break;
        case METHODID_LIST_MY_GAMES:
          serviceImpl.listMyGames((chess.v1.Chess.ListMyGamesRequest) request,
              (io.grpc.stub.StreamObserver<chess.v1.Chess.ListMyGamesResponse>) responseObserver);
          break;
        case METHODID_READY:
          serviceImpl.ready((chess.v1.Chess.ReadyRequest) request,
              (io.grpc.stub.StreamObserver<chess.v1.Chess.ReadyResponse>) responseObserver);
          break;
        case METHODID_MAKE_MOVE:
          serviceImpl.makeMove((chess.v1.Chess.MakeMoveRequest) request,
              (io.grpc.stub.StreamObserver<chess.v1.Chess.MakeMoveResponse>) responseObserver);
          break;
        case METHODID_RESIGN:
          serviceImpl.resign((chess.v1.Chess.ResignRequest) request,
              (io.grpc.stub.StreamObserver<chess.v1.Chess.ResignResponse>) responseObserver);
          break;
        case METHODID_ABORT:
          serviceImpl.abort((chess.v1.Chess.AbortRequest) request,
              (io.grpc.stub.StreamObserver<chess.v1.Chess.AbortResponse>) responseObserver);
          break;
        case METHODID_OFFER_DRAW:
          serviceImpl.offerDraw((chess.v1.Chess.OfferDrawRequest) request,
              (io.grpc.stub.StreamObserver<chess.v1.Chess.OfferDrawResponse>) responseObserver);
          break;
        case METHODID_RESPOND_DRAW:
          serviceImpl.respondDraw((chess.v1.Chess.RespondDrawRequest) request,
              (io.grpc.stub.StreamObserver<chess.v1.Chess.RespondDrawResponse>) responseObserver);
          break;
        case METHODID_OFFER_TAKEBACK:
          serviceImpl.offerTakeback((chess.v1.Chess.OfferTakebackRequest) request,
              (io.grpc.stub.StreamObserver<chess.v1.Chess.OfferTakebackResponse>) responseObserver);
          break;
        case METHODID_RESPOND_TAKEBACK:
          serviceImpl.respondTakeback((chess.v1.Chess.RespondTakebackRequest) request,
              (io.grpc.stub.StreamObserver<chess.v1.Chess.RespondTakebackResponse>) responseObserver);
          break;
        case METHODID_CLAIM_DRAW:
          serviceImpl.claimDraw((chess.v1.Chess.ClaimDrawRequest) request,
              (io.grpc.stub.StreamObserver<chess.v1.Chess.ClaimDrawResponse>) responseObserver);
          break;
        case METHODID_CLAIM_TIMEOUT:
          serviceImpl.claimTimeout((chess.v1.Chess.ClaimTimeoutRequest) request,
              (io.grpc.stub.StreamObserver<chess.v1.Chess.ClaimTimeoutResponse>) responseObserver);
          break;
        case METHODID_WATCH_GAME:
          serviceImpl.watchGame((chess.v1.Chess.WatchGameRequest) request,
              (io.grpc.stub.StreamObserver<chess.v1.Chess.WatchGameResponse>) responseObserver);
          break;
        case METHODID_JOIN_QUEUE:
          serviceImpl.joinQueue((chess.v1.Chess.JoinQueueRequest) request,
              (io.grpc.stub.StreamObserver<chess.v1.Chess.JoinQueueResponse>) responseObserver);
          break;
        case METHODID_POLL_QUEUE:
          serviceImpl.pollQueue((chess.v1.Chess.PollQueueRequest) request,
              (io.grpc.stub.StreamObserver<chess.v1.Chess.PollQueueResponse>) responseObserver);
          break;
        case METHODID_LEAVE_QUEUE:
          serviceImpl.leaveQueue((chess.v1.Chess.LeaveQueueRequest) request,
              (io.grpc.stub.StreamObserver<chess.v1.Chess.LeaveQueueResponse>) responseObserver);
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
          getCreateGameMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              chess.v1.Chess.CreateGameRequest,
              chess.v1.Chess.CreateGameResponse>(
                service, METHODID_CREATE_GAME)))
        .addMethod(
          getJoinGameMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              chess.v1.Chess.JoinGameRequest,
              chess.v1.Chess.JoinGameResponse>(
                service, METHODID_JOIN_GAME)))
        .addMethod(
          getGetGameMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              chess.v1.Chess.GetGameRequest,
              chess.v1.Chess.GetGameResponse>(
                service, METHODID_GET_GAME)))
        .addMethod(
          getListMyGamesMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              chess.v1.Chess.ListMyGamesRequest,
              chess.v1.Chess.ListMyGamesResponse>(
                service, METHODID_LIST_MY_GAMES)))
        .addMethod(
          getReadyMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              chess.v1.Chess.ReadyRequest,
              chess.v1.Chess.ReadyResponse>(
                service, METHODID_READY)))
        .addMethod(
          getMakeMoveMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              chess.v1.Chess.MakeMoveRequest,
              chess.v1.Chess.MakeMoveResponse>(
                service, METHODID_MAKE_MOVE)))
        .addMethod(
          getResignMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              chess.v1.Chess.ResignRequest,
              chess.v1.Chess.ResignResponse>(
                service, METHODID_RESIGN)))
        .addMethod(
          getAbortMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              chess.v1.Chess.AbortRequest,
              chess.v1.Chess.AbortResponse>(
                service, METHODID_ABORT)))
        .addMethod(
          getOfferDrawMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              chess.v1.Chess.OfferDrawRequest,
              chess.v1.Chess.OfferDrawResponse>(
                service, METHODID_OFFER_DRAW)))
        .addMethod(
          getRespondDrawMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              chess.v1.Chess.RespondDrawRequest,
              chess.v1.Chess.RespondDrawResponse>(
                service, METHODID_RESPOND_DRAW)))
        .addMethod(
          getOfferTakebackMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              chess.v1.Chess.OfferTakebackRequest,
              chess.v1.Chess.OfferTakebackResponse>(
                service, METHODID_OFFER_TAKEBACK)))
        .addMethod(
          getRespondTakebackMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              chess.v1.Chess.RespondTakebackRequest,
              chess.v1.Chess.RespondTakebackResponse>(
                service, METHODID_RESPOND_TAKEBACK)))
        .addMethod(
          getClaimDrawMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              chess.v1.Chess.ClaimDrawRequest,
              chess.v1.Chess.ClaimDrawResponse>(
                service, METHODID_CLAIM_DRAW)))
        .addMethod(
          getClaimTimeoutMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              chess.v1.Chess.ClaimTimeoutRequest,
              chess.v1.Chess.ClaimTimeoutResponse>(
                service, METHODID_CLAIM_TIMEOUT)))
        .addMethod(
          getWatchGameMethod(),
          io.grpc.stub.ServerCalls.asyncServerStreamingCall(
            new MethodHandlers<
              chess.v1.Chess.WatchGameRequest,
              chess.v1.Chess.WatchGameResponse>(
                service, METHODID_WATCH_GAME)))
        .addMethod(
          getJoinQueueMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              chess.v1.Chess.JoinQueueRequest,
              chess.v1.Chess.JoinQueueResponse>(
                service, METHODID_JOIN_QUEUE)))
        .addMethod(
          getPollQueueMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              chess.v1.Chess.PollQueueRequest,
              chess.v1.Chess.PollQueueResponse>(
                service, METHODID_POLL_QUEUE)))
        .addMethod(
          getLeaveQueueMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              chess.v1.Chess.LeaveQueueRequest,
              chess.v1.Chess.LeaveQueueResponse>(
                service, METHODID_LEAVE_QUEUE)))
        .build();
  }

  private static abstract class GameServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    GameServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return chess.v1.Chess.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("GameService");
    }
  }

  private static final class GameServiceFileDescriptorSupplier
      extends GameServiceBaseDescriptorSupplier {
    GameServiceFileDescriptorSupplier() {}
  }

  private static final class GameServiceMethodDescriptorSupplier
      extends GameServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final java.lang.String methodName;

    GameServiceMethodDescriptorSupplier(java.lang.String methodName) {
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
      synchronized (GameServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new GameServiceFileDescriptorSupplier())
              .addMethod(getCreateGameMethod())
              .addMethod(getJoinGameMethod())
              .addMethod(getGetGameMethod())
              .addMethod(getListMyGamesMethod())
              .addMethod(getReadyMethod())
              .addMethod(getMakeMoveMethod())
              .addMethod(getResignMethod())
              .addMethod(getAbortMethod())
              .addMethod(getOfferDrawMethod())
              .addMethod(getRespondDrawMethod())
              .addMethod(getOfferTakebackMethod())
              .addMethod(getRespondTakebackMethod())
              .addMethod(getClaimDrawMethod())
              .addMethod(getClaimTimeoutMethod())
              .addMethod(getWatchGameMethod())
              .addMethod(getJoinQueueMethod())
              .addMethod(getPollQueueMethod())
              .addMethod(getLeaveQueueMethod())
              .build();
        }
      }
    }
    return result;
  }
}
