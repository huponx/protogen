package chess.v1;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 * <pre>
 * SocialService: spectating, chat and the workspace leaderboard.
 * </pre>
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.69.1)",
    comments = "Source: chess/v1/community.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class SocialServiceGrpc {

  private SocialServiceGrpc() {}

  public static final java.lang.String SERVICE_NAME = "chess.v1.SocialService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<chess.v1.Community.ListPublicGamesRequest,
      chess.v1.Community.ListPublicGamesResponse> getListPublicGamesMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListPublicGames",
      requestType = chess.v1.Community.ListPublicGamesRequest.class,
      responseType = chess.v1.Community.ListPublicGamesResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<chess.v1.Community.ListPublicGamesRequest,
      chess.v1.Community.ListPublicGamesResponse> getListPublicGamesMethod() {
    io.grpc.MethodDescriptor<chess.v1.Community.ListPublicGamesRequest, chess.v1.Community.ListPublicGamesResponse> getListPublicGamesMethod;
    if ((getListPublicGamesMethod = SocialServiceGrpc.getListPublicGamesMethod) == null) {
      synchronized (SocialServiceGrpc.class) {
        if ((getListPublicGamesMethod = SocialServiceGrpc.getListPublicGamesMethod) == null) {
          SocialServiceGrpc.getListPublicGamesMethod = getListPublicGamesMethod =
              io.grpc.MethodDescriptor.<chess.v1.Community.ListPublicGamesRequest, chess.v1.Community.ListPublicGamesResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListPublicGames"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Community.ListPublicGamesRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Community.ListPublicGamesResponse.getDefaultInstance()))
              .setSchemaDescriptor(new SocialServiceMethodDescriptorSupplier("ListPublicGames"))
              .build();
        }
      }
    }
    return getListPublicGamesMethod;
  }

  private static volatile io.grpc.MethodDescriptor<chess.v1.Community.ListWorkspaceGamesRequest,
      chess.v1.Community.ListWorkspaceGamesResponse> getListWorkspaceGamesMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListWorkspaceGames",
      requestType = chess.v1.Community.ListWorkspaceGamesRequest.class,
      responseType = chess.v1.Community.ListWorkspaceGamesResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<chess.v1.Community.ListWorkspaceGamesRequest,
      chess.v1.Community.ListWorkspaceGamesResponse> getListWorkspaceGamesMethod() {
    io.grpc.MethodDescriptor<chess.v1.Community.ListWorkspaceGamesRequest, chess.v1.Community.ListWorkspaceGamesResponse> getListWorkspaceGamesMethod;
    if ((getListWorkspaceGamesMethod = SocialServiceGrpc.getListWorkspaceGamesMethod) == null) {
      synchronized (SocialServiceGrpc.class) {
        if ((getListWorkspaceGamesMethod = SocialServiceGrpc.getListWorkspaceGamesMethod) == null) {
          SocialServiceGrpc.getListWorkspaceGamesMethod = getListWorkspaceGamesMethod =
              io.grpc.MethodDescriptor.<chess.v1.Community.ListWorkspaceGamesRequest, chess.v1.Community.ListWorkspaceGamesResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListWorkspaceGames"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Community.ListWorkspaceGamesRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Community.ListWorkspaceGamesResponse.getDefaultInstance()))
              .setSchemaDescriptor(new SocialServiceMethodDescriptorSupplier("ListWorkspaceGames"))
              .build();
        }
      }
    }
    return getListWorkspaceGamesMethod;
  }

  private static volatile io.grpc.MethodDescriptor<chess.v1.Community.GetWorkspaceLeaderboardRequest,
      chess.v1.Community.GetWorkspaceLeaderboardResponse> getGetWorkspaceLeaderboardMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetWorkspaceLeaderboard",
      requestType = chess.v1.Community.GetWorkspaceLeaderboardRequest.class,
      responseType = chess.v1.Community.GetWorkspaceLeaderboardResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<chess.v1.Community.GetWorkspaceLeaderboardRequest,
      chess.v1.Community.GetWorkspaceLeaderboardResponse> getGetWorkspaceLeaderboardMethod() {
    io.grpc.MethodDescriptor<chess.v1.Community.GetWorkspaceLeaderboardRequest, chess.v1.Community.GetWorkspaceLeaderboardResponse> getGetWorkspaceLeaderboardMethod;
    if ((getGetWorkspaceLeaderboardMethod = SocialServiceGrpc.getGetWorkspaceLeaderboardMethod) == null) {
      synchronized (SocialServiceGrpc.class) {
        if ((getGetWorkspaceLeaderboardMethod = SocialServiceGrpc.getGetWorkspaceLeaderboardMethod) == null) {
          SocialServiceGrpc.getGetWorkspaceLeaderboardMethod = getGetWorkspaceLeaderboardMethod =
              io.grpc.MethodDescriptor.<chess.v1.Community.GetWorkspaceLeaderboardRequest, chess.v1.Community.GetWorkspaceLeaderboardResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetWorkspaceLeaderboard"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Community.GetWorkspaceLeaderboardRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Community.GetWorkspaceLeaderboardResponse.getDefaultInstance()))
              .setSchemaDescriptor(new SocialServiceMethodDescriptorSupplier("GetWorkspaceLeaderboard"))
              .build();
        }
      }
    }
    return getGetWorkspaceLeaderboardMethod;
  }

  private static volatile io.grpc.MethodDescriptor<chess.v1.Community.GetSettingsRequest,
      chess.v1.Community.GetSettingsResponse> getGetSettingsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetSettings",
      requestType = chess.v1.Community.GetSettingsRequest.class,
      responseType = chess.v1.Community.GetSettingsResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<chess.v1.Community.GetSettingsRequest,
      chess.v1.Community.GetSettingsResponse> getGetSettingsMethod() {
    io.grpc.MethodDescriptor<chess.v1.Community.GetSettingsRequest, chess.v1.Community.GetSettingsResponse> getGetSettingsMethod;
    if ((getGetSettingsMethod = SocialServiceGrpc.getGetSettingsMethod) == null) {
      synchronized (SocialServiceGrpc.class) {
        if ((getGetSettingsMethod = SocialServiceGrpc.getGetSettingsMethod) == null) {
          SocialServiceGrpc.getGetSettingsMethod = getGetSettingsMethod =
              io.grpc.MethodDescriptor.<chess.v1.Community.GetSettingsRequest, chess.v1.Community.GetSettingsResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetSettings"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Community.GetSettingsRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Community.GetSettingsResponse.getDefaultInstance()))
              .setSchemaDescriptor(new SocialServiceMethodDescriptorSupplier("GetSettings"))
              .build();
        }
      }
    }
    return getGetSettingsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<chess.v1.Community.UpdateSettingsRequest,
      chess.v1.Community.UpdateSettingsResponse> getUpdateSettingsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "UpdateSettings",
      requestType = chess.v1.Community.UpdateSettingsRequest.class,
      responseType = chess.v1.Community.UpdateSettingsResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<chess.v1.Community.UpdateSettingsRequest,
      chess.v1.Community.UpdateSettingsResponse> getUpdateSettingsMethod() {
    io.grpc.MethodDescriptor<chess.v1.Community.UpdateSettingsRequest, chess.v1.Community.UpdateSettingsResponse> getUpdateSettingsMethod;
    if ((getUpdateSettingsMethod = SocialServiceGrpc.getUpdateSettingsMethod) == null) {
      synchronized (SocialServiceGrpc.class) {
        if ((getUpdateSettingsMethod = SocialServiceGrpc.getUpdateSettingsMethod) == null) {
          SocialServiceGrpc.getUpdateSettingsMethod = getUpdateSettingsMethod =
              io.grpc.MethodDescriptor.<chess.v1.Community.UpdateSettingsRequest, chess.v1.Community.UpdateSettingsResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UpdateSettings"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Community.UpdateSettingsRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Community.UpdateSettingsResponse.getDefaultInstance()))
              .setSchemaDescriptor(new SocialServiceMethodDescriptorSupplier("UpdateSettings"))
              .build();
        }
      }
    }
    return getUpdateSettingsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<chess.v1.Community.GetQueueCooldownRequest,
      chess.v1.Community.GetQueueCooldownResponse> getGetQueueCooldownMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetQueueCooldown",
      requestType = chess.v1.Community.GetQueueCooldownRequest.class,
      responseType = chess.v1.Community.GetQueueCooldownResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<chess.v1.Community.GetQueueCooldownRequest,
      chess.v1.Community.GetQueueCooldownResponse> getGetQueueCooldownMethod() {
    io.grpc.MethodDescriptor<chess.v1.Community.GetQueueCooldownRequest, chess.v1.Community.GetQueueCooldownResponse> getGetQueueCooldownMethod;
    if ((getGetQueueCooldownMethod = SocialServiceGrpc.getGetQueueCooldownMethod) == null) {
      synchronized (SocialServiceGrpc.class) {
        if ((getGetQueueCooldownMethod = SocialServiceGrpc.getGetQueueCooldownMethod) == null) {
          SocialServiceGrpc.getGetQueueCooldownMethod = getGetQueueCooldownMethod =
              io.grpc.MethodDescriptor.<chess.v1.Community.GetQueueCooldownRequest, chess.v1.Community.GetQueueCooldownResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetQueueCooldown"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Community.GetQueueCooldownRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Community.GetQueueCooldownResponse.getDefaultInstance()))
              .setSchemaDescriptor(new SocialServiceMethodDescriptorSupplier("GetQueueCooldown"))
              .build();
        }
      }
    }
    return getGetQueueCooldownMethod;
  }

  private static volatile io.grpc.MethodDescriptor<chess.v1.Community.SendMessageRequest,
      chess.v1.Community.SendMessageResponse> getSendMessageMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "SendMessage",
      requestType = chess.v1.Community.SendMessageRequest.class,
      responseType = chess.v1.Community.SendMessageResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<chess.v1.Community.SendMessageRequest,
      chess.v1.Community.SendMessageResponse> getSendMessageMethod() {
    io.grpc.MethodDescriptor<chess.v1.Community.SendMessageRequest, chess.v1.Community.SendMessageResponse> getSendMessageMethod;
    if ((getSendMessageMethod = SocialServiceGrpc.getSendMessageMethod) == null) {
      synchronized (SocialServiceGrpc.class) {
        if ((getSendMessageMethod = SocialServiceGrpc.getSendMessageMethod) == null) {
          SocialServiceGrpc.getSendMessageMethod = getSendMessageMethod =
              io.grpc.MethodDescriptor.<chess.v1.Community.SendMessageRequest, chess.v1.Community.SendMessageResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "SendMessage"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Community.SendMessageRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Community.SendMessageResponse.getDefaultInstance()))
              .setSchemaDescriptor(new SocialServiceMethodDescriptorSupplier("SendMessage"))
              .build();
        }
      }
    }
    return getSendMessageMethod;
  }

  private static volatile io.grpc.MethodDescriptor<chess.v1.Community.ListMessagesRequest,
      chess.v1.Community.ListMessagesResponse> getListMessagesMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListMessages",
      requestType = chess.v1.Community.ListMessagesRequest.class,
      responseType = chess.v1.Community.ListMessagesResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<chess.v1.Community.ListMessagesRequest,
      chess.v1.Community.ListMessagesResponse> getListMessagesMethod() {
    io.grpc.MethodDescriptor<chess.v1.Community.ListMessagesRequest, chess.v1.Community.ListMessagesResponse> getListMessagesMethod;
    if ((getListMessagesMethod = SocialServiceGrpc.getListMessagesMethod) == null) {
      synchronized (SocialServiceGrpc.class) {
        if ((getListMessagesMethod = SocialServiceGrpc.getListMessagesMethod) == null) {
          SocialServiceGrpc.getListMessagesMethod = getListMessagesMethod =
              io.grpc.MethodDescriptor.<chess.v1.Community.ListMessagesRequest, chess.v1.Community.ListMessagesResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListMessages"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Community.ListMessagesRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Community.ListMessagesResponse.getDefaultInstance()))
              .setSchemaDescriptor(new SocialServiceMethodDescriptorSupplier("ListMessages"))
              .build();
        }
      }
    }
    return getListMessagesMethod;
  }

  private static volatile io.grpc.MethodDescriptor<chess.v1.Community.SetMuteRequest,
      chess.v1.Community.SetMuteResponse> getSetMuteMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "SetMute",
      requestType = chess.v1.Community.SetMuteRequest.class,
      responseType = chess.v1.Community.SetMuteResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<chess.v1.Community.SetMuteRequest,
      chess.v1.Community.SetMuteResponse> getSetMuteMethod() {
    io.grpc.MethodDescriptor<chess.v1.Community.SetMuteRequest, chess.v1.Community.SetMuteResponse> getSetMuteMethod;
    if ((getSetMuteMethod = SocialServiceGrpc.getSetMuteMethod) == null) {
      synchronized (SocialServiceGrpc.class) {
        if ((getSetMuteMethod = SocialServiceGrpc.getSetMuteMethod) == null) {
          SocialServiceGrpc.getSetMuteMethod = getSetMuteMethod =
              io.grpc.MethodDescriptor.<chess.v1.Community.SetMuteRequest, chess.v1.Community.SetMuteResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "SetMute"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Community.SetMuteRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Community.SetMuteResponse.getDefaultInstance()))
              .setSchemaDescriptor(new SocialServiceMethodDescriptorSupplier("SetMute"))
              .build();
        }
      }
    }
    return getSetMuteMethod;
  }

  private static volatile io.grpc.MethodDescriptor<chess.v1.Community.HeartbeatRequest,
      chess.v1.Community.HeartbeatResponse> getHeartbeatMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Heartbeat",
      requestType = chess.v1.Community.HeartbeatRequest.class,
      responseType = chess.v1.Community.HeartbeatResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<chess.v1.Community.HeartbeatRequest,
      chess.v1.Community.HeartbeatResponse> getHeartbeatMethod() {
    io.grpc.MethodDescriptor<chess.v1.Community.HeartbeatRequest, chess.v1.Community.HeartbeatResponse> getHeartbeatMethod;
    if ((getHeartbeatMethod = SocialServiceGrpc.getHeartbeatMethod) == null) {
      synchronized (SocialServiceGrpc.class) {
        if ((getHeartbeatMethod = SocialServiceGrpc.getHeartbeatMethod) == null) {
          SocialServiceGrpc.getHeartbeatMethod = getHeartbeatMethod =
              io.grpc.MethodDescriptor.<chess.v1.Community.HeartbeatRequest, chess.v1.Community.HeartbeatResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Heartbeat"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Community.HeartbeatRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Community.HeartbeatResponse.getDefaultInstance()))
              .setSchemaDescriptor(new SocialServiceMethodDescriptorSupplier("Heartbeat"))
              .build();
        }
      }
    }
    return getHeartbeatMethod;
  }

  private static volatile io.grpc.MethodDescriptor<chess.v1.Community.ListWorkspacePresenceRequest,
      chess.v1.Community.ListWorkspacePresenceResponse> getListWorkspacePresenceMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListWorkspacePresence",
      requestType = chess.v1.Community.ListWorkspacePresenceRequest.class,
      responseType = chess.v1.Community.ListWorkspacePresenceResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<chess.v1.Community.ListWorkspacePresenceRequest,
      chess.v1.Community.ListWorkspacePresenceResponse> getListWorkspacePresenceMethod() {
    io.grpc.MethodDescriptor<chess.v1.Community.ListWorkspacePresenceRequest, chess.v1.Community.ListWorkspacePresenceResponse> getListWorkspacePresenceMethod;
    if ((getListWorkspacePresenceMethod = SocialServiceGrpc.getListWorkspacePresenceMethod) == null) {
      synchronized (SocialServiceGrpc.class) {
        if ((getListWorkspacePresenceMethod = SocialServiceGrpc.getListWorkspacePresenceMethod) == null) {
          SocialServiceGrpc.getListWorkspacePresenceMethod = getListWorkspacePresenceMethod =
              io.grpc.MethodDescriptor.<chess.v1.Community.ListWorkspacePresenceRequest, chess.v1.Community.ListWorkspacePresenceResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListWorkspacePresence"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Community.ListWorkspacePresenceRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Community.ListWorkspacePresenceResponse.getDefaultInstance()))
              .setSchemaDescriptor(new SocialServiceMethodDescriptorSupplier("ListWorkspacePresence"))
              .build();
        }
      }
    }
    return getListWorkspacePresenceMethod;
  }

  private static volatile io.grpc.MethodDescriptor<chess.v1.Community.ListFriendsRequest,
      chess.v1.Community.ListFriendsResponse> getListFriendsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListFriends",
      requestType = chess.v1.Community.ListFriendsRequest.class,
      responseType = chess.v1.Community.ListFriendsResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<chess.v1.Community.ListFriendsRequest,
      chess.v1.Community.ListFriendsResponse> getListFriendsMethod() {
    io.grpc.MethodDescriptor<chess.v1.Community.ListFriendsRequest, chess.v1.Community.ListFriendsResponse> getListFriendsMethod;
    if ((getListFriendsMethod = SocialServiceGrpc.getListFriendsMethod) == null) {
      synchronized (SocialServiceGrpc.class) {
        if ((getListFriendsMethod = SocialServiceGrpc.getListFriendsMethod) == null) {
          SocialServiceGrpc.getListFriendsMethod = getListFriendsMethod =
              io.grpc.MethodDescriptor.<chess.v1.Community.ListFriendsRequest, chess.v1.Community.ListFriendsResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListFriends"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Community.ListFriendsRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Community.ListFriendsResponse.getDefaultInstance()))
              .setSchemaDescriptor(new SocialServiceMethodDescriptorSupplier("ListFriends"))
              .build();
        }
      }
    }
    return getListFriendsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<chess.v1.Community.RequestFriendRequest,
      chess.v1.Community.RequestFriendResponse> getRequestFriendMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "RequestFriend",
      requestType = chess.v1.Community.RequestFriendRequest.class,
      responseType = chess.v1.Community.RequestFriendResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<chess.v1.Community.RequestFriendRequest,
      chess.v1.Community.RequestFriendResponse> getRequestFriendMethod() {
    io.grpc.MethodDescriptor<chess.v1.Community.RequestFriendRequest, chess.v1.Community.RequestFriendResponse> getRequestFriendMethod;
    if ((getRequestFriendMethod = SocialServiceGrpc.getRequestFriendMethod) == null) {
      synchronized (SocialServiceGrpc.class) {
        if ((getRequestFriendMethod = SocialServiceGrpc.getRequestFriendMethod) == null) {
          SocialServiceGrpc.getRequestFriendMethod = getRequestFriendMethod =
              io.grpc.MethodDescriptor.<chess.v1.Community.RequestFriendRequest, chess.v1.Community.RequestFriendResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "RequestFriend"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Community.RequestFriendRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Community.RequestFriendResponse.getDefaultInstance()))
              .setSchemaDescriptor(new SocialServiceMethodDescriptorSupplier("RequestFriend"))
              .build();
        }
      }
    }
    return getRequestFriendMethod;
  }

  private static volatile io.grpc.MethodDescriptor<chess.v1.Community.RespondFriendRequest,
      chess.v1.Community.RespondFriendResponse> getRespondFriendMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "RespondFriend",
      requestType = chess.v1.Community.RespondFriendRequest.class,
      responseType = chess.v1.Community.RespondFriendResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<chess.v1.Community.RespondFriendRequest,
      chess.v1.Community.RespondFriendResponse> getRespondFriendMethod() {
    io.grpc.MethodDescriptor<chess.v1.Community.RespondFriendRequest, chess.v1.Community.RespondFriendResponse> getRespondFriendMethod;
    if ((getRespondFriendMethod = SocialServiceGrpc.getRespondFriendMethod) == null) {
      synchronized (SocialServiceGrpc.class) {
        if ((getRespondFriendMethod = SocialServiceGrpc.getRespondFriendMethod) == null) {
          SocialServiceGrpc.getRespondFriendMethod = getRespondFriendMethod =
              io.grpc.MethodDescriptor.<chess.v1.Community.RespondFriendRequest, chess.v1.Community.RespondFriendResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "RespondFriend"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Community.RespondFriendRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Community.RespondFriendResponse.getDefaultInstance()))
              .setSchemaDescriptor(new SocialServiceMethodDescriptorSupplier("RespondFriend"))
              .build();
        }
      }
    }
    return getRespondFriendMethod;
  }

  private static volatile io.grpc.MethodDescriptor<chess.v1.Community.RemoveFriendRequest,
      chess.v1.Community.RemoveFriendResponse> getRemoveFriendMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "RemoveFriend",
      requestType = chess.v1.Community.RemoveFriendRequest.class,
      responseType = chess.v1.Community.RemoveFriendResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<chess.v1.Community.RemoveFriendRequest,
      chess.v1.Community.RemoveFriendResponse> getRemoveFriendMethod() {
    io.grpc.MethodDescriptor<chess.v1.Community.RemoveFriendRequest, chess.v1.Community.RemoveFriendResponse> getRemoveFriendMethod;
    if ((getRemoveFriendMethod = SocialServiceGrpc.getRemoveFriendMethod) == null) {
      synchronized (SocialServiceGrpc.class) {
        if ((getRemoveFriendMethod = SocialServiceGrpc.getRemoveFriendMethod) == null) {
          SocialServiceGrpc.getRemoveFriendMethod = getRemoveFriendMethod =
              io.grpc.MethodDescriptor.<chess.v1.Community.RemoveFriendRequest, chess.v1.Community.RemoveFriendResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "RemoveFriend"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Community.RemoveFriendRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Community.RemoveFriendResponse.getDefaultInstance()))
              .setSchemaDescriptor(new SocialServiceMethodDescriptorSupplier("RemoveFriend"))
              .build();
        }
      }
    }
    return getRemoveFriendMethod;
  }

  private static volatile io.grpc.MethodDescriptor<chess.v1.Community.SetBlockRequest,
      chess.v1.Community.SetBlockResponse> getSetBlockMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "SetBlock",
      requestType = chess.v1.Community.SetBlockRequest.class,
      responseType = chess.v1.Community.SetBlockResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<chess.v1.Community.SetBlockRequest,
      chess.v1.Community.SetBlockResponse> getSetBlockMethod() {
    io.grpc.MethodDescriptor<chess.v1.Community.SetBlockRequest, chess.v1.Community.SetBlockResponse> getSetBlockMethod;
    if ((getSetBlockMethod = SocialServiceGrpc.getSetBlockMethod) == null) {
      synchronized (SocialServiceGrpc.class) {
        if ((getSetBlockMethod = SocialServiceGrpc.getSetBlockMethod) == null) {
          SocialServiceGrpc.getSetBlockMethod = getSetBlockMethod =
              io.grpc.MethodDescriptor.<chess.v1.Community.SetBlockRequest, chess.v1.Community.SetBlockResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "SetBlock"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Community.SetBlockRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Community.SetBlockResponse.getDefaultInstance()))
              .setSchemaDescriptor(new SocialServiceMethodDescriptorSupplier("SetBlock"))
              .build();
        }
      }
    }
    return getSetBlockMethod;
  }

  private static volatile io.grpc.MethodDescriptor<chess.v1.Community.ListChallengesRequest,
      chess.v1.Community.ListChallengesResponse> getListChallengesMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListChallenges",
      requestType = chess.v1.Community.ListChallengesRequest.class,
      responseType = chess.v1.Community.ListChallengesResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<chess.v1.Community.ListChallengesRequest,
      chess.v1.Community.ListChallengesResponse> getListChallengesMethod() {
    io.grpc.MethodDescriptor<chess.v1.Community.ListChallengesRequest, chess.v1.Community.ListChallengesResponse> getListChallengesMethod;
    if ((getListChallengesMethod = SocialServiceGrpc.getListChallengesMethod) == null) {
      synchronized (SocialServiceGrpc.class) {
        if ((getListChallengesMethod = SocialServiceGrpc.getListChallengesMethod) == null) {
          SocialServiceGrpc.getListChallengesMethod = getListChallengesMethod =
              io.grpc.MethodDescriptor.<chess.v1.Community.ListChallengesRequest, chess.v1.Community.ListChallengesResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListChallenges"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Community.ListChallengesRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Community.ListChallengesResponse.getDefaultInstance()))
              .setSchemaDescriptor(new SocialServiceMethodDescriptorSupplier("ListChallenges"))
              .build();
        }
      }
    }
    return getListChallengesMethod;
  }

  private static volatile io.grpc.MethodDescriptor<chess.v1.Community.RematchRequest,
      chess.v1.Community.RematchResponse> getRematchMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Rematch",
      requestType = chess.v1.Community.RematchRequest.class,
      responseType = chess.v1.Community.RematchResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<chess.v1.Community.RematchRequest,
      chess.v1.Community.RematchResponse> getRematchMethod() {
    io.grpc.MethodDescriptor<chess.v1.Community.RematchRequest, chess.v1.Community.RematchResponse> getRematchMethod;
    if ((getRematchMethod = SocialServiceGrpc.getRematchMethod) == null) {
      synchronized (SocialServiceGrpc.class) {
        if ((getRematchMethod = SocialServiceGrpc.getRematchMethod) == null) {
          SocialServiceGrpc.getRematchMethod = getRematchMethod =
              io.grpc.MethodDescriptor.<chess.v1.Community.RematchRequest, chess.v1.Community.RematchResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Rematch"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Community.RematchRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Community.RematchResponse.getDefaultInstance()))
              .setSchemaDescriptor(new SocialServiceMethodDescriptorSupplier("Rematch"))
              .build();
        }
      }
    }
    return getRematchMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static SocialServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<SocialServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<SocialServiceStub>() {
        @java.lang.Override
        public SocialServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new SocialServiceStub(channel, callOptions);
        }
      };
    return SocialServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static SocialServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<SocialServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<SocialServiceBlockingStub>() {
        @java.lang.Override
        public SocialServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new SocialServiceBlockingStub(channel, callOptions);
        }
      };
    return SocialServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static SocialServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<SocialServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<SocialServiceFutureStub>() {
        @java.lang.Override
        public SocialServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new SocialServiceFutureStub(channel, callOptions);
        }
      };
    return SocialServiceFutureStub.newStub(factory, channel);
  }

  /**
   * <pre>
   * SocialService: spectating, chat and the workspace leaderboard.
   * </pre>
   */
  public interface AsyncService {

    /**
     * <pre>
     * ListPublicGames lists the public games being played, which anybody can watch with WatchGame.
     * </pre>
     */
    default void listPublicGames(chess.v1.Community.ListPublicGamesRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Community.ListPublicGamesResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListPublicGamesMethod(), responseObserver);
    }

    /**
     * <pre>
     * ListWorkspaceGames lists the open and live games of a workspace the caller is a member of.
     * </pre>
     */
    default void listWorkspaceGames(chess.v1.Community.ListWorkspaceGamesRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Community.ListWorkspaceGamesResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListWorkspaceGamesMethod(), responseObserver);
    }

    /**
     * <pre>
     * GetWorkspaceLeaderboard ranks the members of a workspace by their rating (members only, names from the directory).
     * </pre>
     */
    default void getWorkspaceLeaderboard(chess.v1.Community.GetWorkspaceLeaderboardRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Community.GetWorkspaceLeaderboardResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetWorkspaceLeaderboardMethod(), responseObserver);
    }

    /**
     * <pre>
     * GetSettings returns the preferences of the user (a JSON object; "{}" when none was saved yet).
     * </pre>
     */
    default void getSettings(chess.v1.Community.GetSettingsRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Community.GetSettingsResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetSettingsMethod(), responseObserver);
    }

    /**
     * <pre>
     * UpdateSettings merges the given keys into the preferences of the user and returns the result.
     * </pre>
     */
    default void updateSettings(chess.v1.Community.UpdateSettingsRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Community.UpdateSettingsResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUpdateSettingsMethod(), responseObserver);
    }

    /**
     * <pre>
     * GetQueueCooldown tells until when quick pairing is closed after no-shows (0 = open).
     * </pre>
     */
    default void getQueueCooldown(chess.v1.Community.GetQueueCooldownRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Community.GetQueueCooldownResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetQueueCooldownMethod(), responseObserver);
    }

    /**
     * <pre>
     * SendMessage writes to the chat of a game; only its two players may (300 characters, 5 per 10 seconds).
     * </pre>
     */
    default void sendMessage(chess.v1.Community.SendMessageRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Community.SendMessageResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getSendMessageMethod(), responseObserver);
    }

    /**
     * <pre>
     * ListMessages reads the chat of a game after a sequence number; whoever may see the game may read it.
     * </pre>
     */
    default void listMessages(chess.v1.Community.ListMessagesRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Community.ListMessagesResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListMessagesMethod(), responseObserver);
    }

    /**
     * <pre>
     * SetMute hides the messages of a user for the caller (or shows them again).
     * </pre>
     */
    default void setMute(chess.v1.Community.SetMuteRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Community.SetMuteResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getSetMuteMethod(), responseObserver);
    }

    /**
     * <pre>
     * Heartbeat says the user is online (the web app beats once a minute while it is open).
     * </pre>
     */
    default void heartbeat(chess.v1.Community.HeartbeatRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Community.HeartbeatResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getHeartbeatMethod(), responseObserver);
    }

    /**
     * <pre>
     * ListWorkspacePresence says which members of a workspace the caller belongs to are online (members only).
     * </pre>
     */
    default void listWorkspacePresence(chess.v1.Community.ListWorkspacePresenceRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Community.ListWorkspacePresenceResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListWorkspacePresenceMethod(), responseObserver);
    }

    /**
     * <pre>
     * ListFriends lists friends, requests to answer and requests waiting for an answer, plus the users the caller blocked.
     * </pre>
     */
    default void listFriends(chess.v1.Community.ListFriendsRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Community.ListFriendsResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListFriendsMethod(), responseObserver);
    }

    /**
     * <pre>
     * RequestFriend asks a user to be a friend; when they had asked the caller already, the two become friends.
     * </pre>
     */
    default void requestFriend(chess.v1.Community.RequestFriendRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Community.RequestFriendResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getRequestFriendMethod(), responseObserver);
    }

    /**
     * <pre>
     * RespondFriend accepts or declines a request.
     * </pre>
     */
    default void respondFriend(chess.v1.Community.RespondFriendRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Community.RespondFriendResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getRespondFriendMethod(), responseObserver);
    }

    /**
     * <pre>
     * RemoveFriend ends a friendship or withdraws a request.
     * </pre>
     */
    default void removeFriend(chess.v1.Community.RemoveFriendRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Community.RemoveFriendResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getRemoveFriendMethod(), responseObserver);
    }

    /**
     * <pre>
     * SetBlock blocks a user (ends the friendship, withdraws open challenges, refuses new ones) or unblocks them.
     * </pre>
     */
    default void setBlock(chess.v1.Community.SetBlockRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Community.SetBlockResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getSetBlockMethod(), responseObserver);
    }

    /**
     * <pre>
     * ListChallenges lists the invitations waiting for the caller and the ones the caller sent.
     * </pre>
     */
    default void listChallenges(chess.v1.Community.ListChallengesRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Community.ListChallengesResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListChallengesMethod(), responseObserver);
    }

    /**
     * <pre>
     * Rematch invites the opponent of an ended game to another one, colours swapped.
     * </pre>
     */
    default void rematch(chess.v1.Community.RematchRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Community.RematchResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getRematchMethod(), responseObserver);
    }
  }

  /**
   * Base class for the server implementation of the service SocialService.
   * <pre>
   * SocialService: spectating, chat and the workspace leaderboard.
   * </pre>
   */
  public static abstract class SocialServiceImplBase
      implements io.grpc.BindableService, AsyncService {

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return SocialServiceGrpc.bindService(this);
    }
  }

  /**
   * A stub to allow clients to do asynchronous rpc calls to service SocialService.
   * <pre>
   * SocialService: spectating, chat and the workspace leaderboard.
   * </pre>
   */
  public static final class SocialServiceStub
      extends io.grpc.stub.AbstractAsyncStub<SocialServiceStub> {
    private SocialServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected SocialServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new SocialServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * ListPublicGames lists the public games being played, which anybody can watch with WatchGame.
     * </pre>
     */
    public void listPublicGames(chess.v1.Community.ListPublicGamesRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Community.ListPublicGamesResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListPublicGamesMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * ListWorkspaceGames lists the open and live games of a workspace the caller is a member of.
     * </pre>
     */
    public void listWorkspaceGames(chess.v1.Community.ListWorkspaceGamesRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Community.ListWorkspaceGamesResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListWorkspaceGamesMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * GetWorkspaceLeaderboard ranks the members of a workspace by their rating (members only, names from the directory).
     * </pre>
     */
    public void getWorkspaceLeaderboard(chess.v1.Community.GetWorkspaceLeaderboardRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Community.GetWorkspaceLeaderboardResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetWorkspaceLeaderboardMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * GetSettings returns the preferences of the user (a JSON object; "{}" when none was saved yet).
     * </pre>
     */
    public void getSettings(chess.v1.Community.GetSettingsRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Community.GetSettingsResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetSettingsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * UpdateSettings merges the given keys into the preferences of the user and returns the result.
     * </pre>
     */
    public void updateSettings(chess.v1.Community.UpdateSettingsRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Community.UpdateSettingsResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUpdateSettingsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * GetQueueCooldown tells until when quick pairing is closed after no-shows (0 = open).
     * </pre>
     */
    public void getQueueCooldown(chess.v1.Community.GetQueueCooldownRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Community.GetQueueCooldownResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetQueueCooldownMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * SendMessage writes to the chat of a game; only its two players may (300 characters, 5 per 10 seconds).
     * </pre>
     */
    public void sendMessage(chess.v1.Community.SendMessageRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Community.SendMessageResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getSendMessageMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * ListMessages reads the chat of a game after a sequence number; whoever may see the game may read it.
     * </pre>
     */
    public void listMessages(chess.v1.Community.ListMessagesRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Community.ListMessagesResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListMessagesMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * SetMute hides the messages of a user for the caller (or shows them again).
     * </pre>
     */
    public void setMute(chess.v1.Community.SetMuteRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Community.SetMuteResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getSetMuteMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * Heartbeat says the user is online (the web app beats once a minute while it is open).
     * </pre>
     */
    public void heartbeat(chess.v1.Community.HeartbeatRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Community.HeartbeatResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getHeartbeatMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * ListWorkspacePresence says which members of a workspace the caller belongs to are online (members only).
     * </pre>
     */
    public void listWorkspacePresence(chess.v1.Community.ListWorkspacePresenceRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Community.ListWorkspacePresenceResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListWorkspacePresenceMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * ListFriends lists friends, requests to answer and requests waiting for an answer, plus the users the caller blocked.
     * </pre>
     */
    public void listFriends(chess.v1.Community.ListFriendsRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Community.ListFriendsResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListFriendsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * RequestFriend asks a user to be a friend; when they had asked the caller already, the two become friends.
     * </pre>
     */
    public void requestFriend(chess.v1.Community.RequestFriendRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Community.RequestFriendResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getRequestFriendMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * RespondFriend accepts or declines a request.
     * </pre>
     */
    public void respondFriend(chess.v1.Community.RespondFriendRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Community.RespondFriendResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getRespondFriendMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * RemoveFriend ends a friendship or withdraws a request.
     * </pre>
     */
    public void removeFriend(chess.v1.Community.RemoveFriendRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Community.RemoveFriendResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getRemoveFriendMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * SetBlock blocks a user (ends the friendship, withdraws open challenges, refuses new ones) or unblocks them.
     * </pre>
     */
    public void setBlock(chess.v1.Community.SetBlockRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Community.SetBlockResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getSetBlockMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * ListChallenges lists the invitations waiting for the caller and the ones the caller sent.
     * </pre>
     */
    public void listChallenges(chess.v1.Community.ListChallengesRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Community.ListChallengesResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListChallengesMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * Rematch invites the opponent of an ended game to another one, colours swapped.
     * </pre>
     */
    public void rematch(chess.v1.Community.RematchRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Community.RematchResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getRematchMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   * A stub to allow clients to do synchronous rpc calls to service SocialService.
   * <pre>
   * SocialService: spectating, chat and the workspace leaderboard.
   * </pre>
   */
  public static final class SocialServiceBlockingStub
      extends io.grpc.stub.AbstractBlockingStub<SocialServiceBlockingStub> {
    private SocialServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected SocialServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new SocialServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * ListPublicGames lists the public games being played, which anybody can watch with WatchGame.
     * </pre>
     */
    public chess.v1.Community.ListPublicGamesResponse listPublicGames(chess.v1.Community.ListPublicGamesRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListPublicGamesMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * ListWorkspaceGames lists the open and live games of a workspace the caller is a member of.
     * </pre>
     */
    public chess.v1.Community.ListWorkspaceGamesResponse listWorkspaceGames(chess.v1.Community.ListWorkspaceGamesRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListWorkspaceGamesMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * GetWorkspaceLeaderboard ranks the members of a workspace by their rating (members only, names from the directory).
     * </pre>
     */
    public chess.v1.Community.GetWorkspaceLeaderboardResponse getWorkspaceLeaderboard(chess.v1.Community.GetWorkspaceLeaderboardRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetWorkspaceLeaderboardMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * GetSettings returns the preferences of the user (a JSON object; "{}" when none was saved yet).
     * </pre>
     */
    public chess.v1.Community.GetSettingsResponse getSettings(chess.v1.Community.GetSettingsRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetSettingsMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * UpdateSettings merges the given keys into the preferences of the user and returns the result.
     * </pre>
     */
    public chess.v1.Community.UpdateSettingsResponse updateSettings(chess.v1.Community.UpdateSettingsRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUpdateSettingsMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * GetQueueCooldown tells until when quick pairing is closed after no-shows (0 = open).
     * </pre>
     */
    public chess.v1.Community.GetQueueCooldownResponse getQueueCooldown(chess.v1.Community.GetQueueCooldownRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetQueueCooldownMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * SendMessage writes to the chat of a game; only its two players may (300 characters, 5 per 10 seconds).
     * </pre>
     */
    public chess.v1.Community.SendMessageResponse sendMessage(chess.v1.Community.SendMessageRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getSendMessageMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * ListMessages reads the chat of a game after a sequence number; whoever may see the game may read it.
     * </pre>
     */
    public chess.v1.Community.ListMessagesResponse listMessages(chess.v1.Community.ListMessagesRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListMessagesMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * SetMute hides the messages of a user for the caller (or shows them again).
     * </pre>
     */
    public chess.v1.Community.SetMuteResponse setMute(chess.v1.Community.SetMuteRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getSetMuteMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Heartbeat says the user is online (the web app beats once a minute while it is open).
     * </pre>
     */
    public chess.v1.Community.HeartbeatResponse heartbeat(chess.v1.Community.HeartbeatRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getHeartbeatMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * ListWorkspacePresence says which members of a workspace the caller belongs to are online (members only).
     * </pre>
     */
    public chess.v1.Community.ListWorkspacePresenceResponse listWorkspacePresence(chess.v1.Community.ListWorkspacePresenceRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListWorkspacePresenceMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * ListFriends lists friends, requests to answer and requests waiting for an answer, plus the users the caller blocked.
     * </pre>
     */
    public chess.v1.Community.ListFriendsResponse listFriends(chess.v1.Community.ListFriendsRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListFriendsMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * RequestFriend asks a user to be a friend; when they had asked the caller already, the two become friends.
     * </pre>
     */
    public chess.v1.Community.RequestFriendResponse requestFriend(chess.v1.Community.RequestFriendRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getRequestFriendMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * RespondFriend accepts or declines a request.
     * </pre>
     */
    public chess.v1.Community.RespondFriendResponse respondFriend(chess.v1.Community.RespondFriendRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getRespondFriendMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * RemoveFriend ends a friendship or withdraws a request.
     * </pre>
     */
    public chess.v1.Community.RemoveFriendResponse removeFriend(chess.v1.Community.RemoveFriendRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getRemoveFriendMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * SetBlock blocks a user (ends the friendship, withdraws open challenges, refuses new ones) or unblocks them.
     * </pre>
     */
    public chess.v1.Community.SetBlockResponse setBlock(chess.v1.Community.SetBlockRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getSetBlockMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * ListChallenges lists the invitations waiting for the caller and the ones the caller sent.
     * </pre>
     */
    public chess.v1.Community.ListChallengesResponse listChallenges(chess.v1.Community.ListChallengesRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListChallengesMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Rematch invites the opponent of an ended game to another one, colours swapped.
     * </pre>
     */
    public chess.v1.Community.RematchResponse rematch(chess.v1.Community.RematchRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getRematchMethod(), getCallOptions(), request);
    }
  }

  /**
   * A stub to allow clients to do ListenableFuture-style rpc calls to service SocialService.
   * <pre>
   * SocialService: spectating, chat and the workspace leaderboard.
   * </pre>
   */
  public static final class SocialServiceFutureStub
      extends io.grpc.stub.AbstractFutureStub<SocialServiceFutureStub> {
    private SocialServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected SocialServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new SocialServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * ListPublicGames lists the public games being played, which anybody can watch with WatchGame.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<chess.v1.Community.ListPublicGamesResponse> listPublicGames(
        chess.v1.Community.ListPublicGamesRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListPublicGamesMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * ListWorkspaceGames lists the open and live games of a workspace the caller is a member of.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<chess.v1.Community.ListWorkspaceGamesResponse> listWorkspaceGames(
        chess.v1.Community.ListWorkspaceGamesRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListWorkspaceGamesMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * GetWorkspaceLeaderboard ranks the members of a workspace by their rating (members only, names from the directory).
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<chess.v1.Community.GetWorkspaceLeaderboardResponse> getWorkspaceLeaderboard(
        chess.v1.Community.GetWorkspaceLeaderboardRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetWorkspaceLeaderboardMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * GetSettings returns the preferences of the user (a JSON object; "{}" when none was saved yet).
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<chess.v1.Community.GetSettingsResponse> getSettings(
        chess.v1.Community.GetSettingsRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetSettingsMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * UpdateSettings merges the given keys into the preferences of the user and returns the result.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<chess.v1.Community.UpdateSettingsResponse> updateSettings(
        chess.v1.Community.UpdateSettingsRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUpdateSettingsMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * GetQueueCooldown tells until when quick pairing is closed after no-shows (0 = open).
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<chess.v1.Community.GetQueueCooldownResponse> getQueueCooldown(
        chess.v1.Community.GetQueueCooldownRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetQueueCooldownMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * SendMessage writes to the chat of a game; only its two players may (300 characters, 5 per 10 seconds).
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<chess.v1.Community.SendMessageResponse> sendMessage(
        chess.v1.Community.SendMessageRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getSendMessageMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * ListMessages reads the chat of a game after a sequence number; whoever may see the game may read it.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<chess.v1.Community.ListMessagesResponse> listMessages(
        chess.v1.Community.ListMessagesRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListMessagesMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * SetMute hides the messages of a user for the caller (or shows them again).
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<chess.v1.Community.SetMuteResponse> setMute(
        chess.v1.Community.SetMuteRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getSetMuteMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * Heartbeat says the user is online (the web app beats once a minute while it is open).
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<chess.v1.Community.HeartbeatResponse> heartbeat(
        chess.v1.Community.HeartbeatRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getHeartbeatMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * ListWorkspacePresence says which members of a workspace the caller belongs to are online (members only).
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<chess.v1.Community.ListWorkspacePresenceResponse> listWorkspacePresence(
        chess.v1.Community.ListWorkspacePresenceRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListWorkspacePresenceMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * ListFriends lists friends, requests to answer and requests waiting for an answer, plus the users the caller blocked.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<chess.v1.Community.ListFriendsResponse> listFriends(
        chess.v1.Community.ListFriendsRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListFriendsMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * RequestFriend asks a user to be a friend; when they had asked the caller already, the two become friends.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<chess.v1.Community.RequestFriendResponse> requestFriend(
        chess.v1.Community.RequestFriendRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getRequestFriendMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * RespondFriend accepts or declines a request.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<chess.v1.Community.RespondFriendResponse> respondFriend(
        chess.v1.Community.RespondFriendRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getRespondFriendMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * RemoveFriend ends a friendship or withdraws a request.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<chess.v1.Community.RemoveFriendResponse> removeFriend(
        chess.v1.Community.RemoveFriendRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getRemoveFriendMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * SetBlock blocks a user (ends the friendship, withdraws open challenges, refuses new ones) or unblocks them.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<chess.v1.Community.SetBlockResponse> setBlock(
        chess.v1.Community.SetBlockRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getSetBlockMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * ListChallenges lists the invitations waiting for the caller and the ones the caller sent.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<chess.v1.Community.ListChallengesResponse> listChallenges(
        chess.v1.Community.ListChallengesRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListChallengesMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * Rematch invites the opponent of an ended game to another one, colours swapped.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<chess.v1.Community.RematchResponse> rematch(
        chess.v1.Community.RematchRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getRematchMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_LIST_PUBLIC_GAMES = 0;
  private static final int METHODID_LIST_WORKSPACE_GAMES = 1;
  private static final int METHODID_GET_WORKSPACE_LEADERBOARD = 2;
  private static final int METHODID_GET_SETTINGS = 3;
  private static final int METHODID_UPDATE_SETTINGS = 4;
  private static final int METHODID_GET_QUEUE_COOLDOWN = 5;
  private static final int METHODID_SEND_MESSAGE = 6;
  private static final int METHODID_LIST_MESSAGES = 7;
  private static final int METHODID_SET_MUTE = 8;
  private static final int METHODID_HEARTBEAT = 9;
  private static final int METHODID_LIST_WORKSPACE_PRESENCE = 10;
  private static final int METHODID_LIST_FRIENDS = 11;
  private static final int METHODID_REQUEST_FRIEND = 12;
  private static final int METHODID_RESPOND_FRIEND = 13;
  private static final int METHODID_REMOVE_FRIEND = 14;
  private static final int METHODID_SET_BLOCK = 15;
  private static final int METHODID_LIST_CHALLENGES = 16;
  private static final int METHODID_REMATCH = 17;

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
        case METHODID_LIST_PUBLIC_GAMES:
          serviceImpl.listPublicGames((chess.v1.Community.ListPublicGamesRequest) request,
              (io.grpc.stub.StreamObserver<chess.v1.Community.ListPublicGamesResponse>) responseObserver);
          break;
        case METHODID_LIST_WORKSPACE_GAMES:
          serviceImpl.listWorkspaceGames((chess.v1.Community.ListWorkspaceGamesRequest) request,
              (io.grpc.stub.StreamObserver<chess.v1.Community.ListWorkspaceGamesResponse>) responseObserver);
          break;
        case METHODID_GET_WORKSPACE_LEADERBOARD:
          serviceImpl.getWorkspaceLeaderboard((chess.v1.Community.GetWorkspaceLeaderboardRequest) request,
              (io.grpc.stub.StreamObserver<chess.v1.Community.GetWorkspaceLeaderboardResponse>) responseObserver);
          break;
        case METHODID_GET_SETTINGS:
          serviceImpl.getSettings((chess.v1.Community.GetSettingsRequest) request,
              (io.grpc.stub.StreamObserver<chess.v1.Community.GetSettingsResponse>) responseObserver);
          break;
        case METHODID_UPDATE_SETTINGS:
          serviceImpl.updateSettings((chess.v1.Community.UpdateSettingsRequest) request,
              (io.grpc.stub.StreamObserver<chess.v1.Community.UpdateSettingsResponse>) responseObserver);
          break;
        case METHODID_GET_QUEUE_COOLDOWN:
          serviceImpl.getQueueCooldown((chess.v1.Community.GetQueueCooldownRequest) request,
              (io.grpc.stub.StreamObserver<chess.v1.Community.GetQueueCooldownResponse>) responseObserver);
          break;
        case METHODID_SEND_MESSAGE:
          serviceImpl.sendMessage((chess.v1.Community.SendMessageRequest) request,
              (io.grpc.stub.StreamObserver<chess.v1.Community.SendMessageResponse>) responseObserver);
          break;
        case METHODID_LIST_MESSAGES:
          serviceImpl.listMessages((chess.v1.Community.ListMessagesRequest) request,
              (io.grpc.stub.StreamObserver<chess.v1.Community.ListMessagesResponse>) responseObserver);
          break;
        case METHODID_SET_MUTE:
          serviceImpl.setMute((chess.v1.Community.SetMuteRequest) request,
              (io.grpc.stub.StreamObserver<chess.v1.Community.SetMuteResponse>) responseObserver);
          break;
        case METHODID_HEARTBEAT:
          serviceImpl.heartbeat((chess.v1.Community.HeartbeatRequest) request,
              (io.grpc.stub.StreamObserver<chess.v1.Community.HeartbeatResponse>) responseObserver);
          break;
        case METHODID_LIST_WORKSPACE_PRESENCE:
          serviceImpl.listWorkspacePresence((chess.v1.Community.ListWorkspacePresenceRequest) request,
              (io.grpc.stub.StreamObserver<chess.v1.Community.ListWorkspacePresenceResponse>) responseObserver);
          break;
        case METHODID_LIST_FRIENDS:
          serviceImpl.listFriends((chess.v1.Community.ListFriendsRequest) request,
              (io.grpc.stub.StreamObserver<chess.v1.Community.ListFriendsResponse>) responseObserver);
          break;
        case METHODID_REQUEST_FRIEND:
          serviceImpl.requestFriend((chess.v1.Community.RequestFriendRequest) request,
              (io.grpc.stub.StreamObserver<chess.v1.Community.RequestFriendResponse>) responseObserver);
          break;
        case METHODID_RESPOND_FRIEND:
          serviceImpl.respondFriend((chess.v1.Community.RespondFriendRequest) request,
              (io.grpc.stub.StreamObserver<chess.v1.Community.RespondFriendResponse>) responseObserver);
          break;
        case METHODID_REMOVE_FRIEND:
          serviceImpl.removeFriend((chess.v1.Community.RemoveFriendRequest) request,
              (io.grpc.stub.StreamObserver<chess.v1.Community.RemoveFriendResponse>) responseObserver);
          break;
        case METHODID_SET_BLOCK:
          serviceImpl.setBlock((chess.v1.Community.SetBlockRequest) request,
              (io.grpc.stub.StreamObserver<chess.v1.Community.SetBlockResponse>) responseObserver);
          break;
        case METHODID_LIST_CHALLENGES:
          serviceImpl.listChallenges((chess.v1.Community.ListChallengesRequest) request,
              (io.grpc.stub.StreamObserver<chess.v1.Community.ListChallengesResponse>) responseObserver);
          break;
        case METHODID_REMATCH:
          serviceImpl.rematch((chess.v1.Community.RematchRequest) request,
              (io.grpc.stub.StreamObserver<chess.v1.Community.RematchResponse>) responseObserver);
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
          getListPublicGamesMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              chess.v1.Community.ListPublicGamesRequest,
              chess.v1.Community.ListPublicGamesResponse>(
                service, METHODID_LIST_PUBLIC_GAMES)))
        .addMethod(
          getListWorkspaceGamesMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              chess.v1.Community.ListWorkspaceGamesRequest,
              chess.v1.Community.ListWorkspaceGamesResponse>(
                service, METHODID_LIST_WORKSPACE_GAMES)))
        .addMethod(
          getGetWorkspaceLeaderboardMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              chess.v1.Community.GetWorkspaceLeaderboardRequest,
              chess.v1.Community.GetWorkspaceLeaderboardResponse>(
                service, METHODID_GET_WORKSPACE_LEADERBOARD)))
        .addMethod(
          getGetSettingsMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              chess.v1.Community.GetSettingsRequest,
              chess.v1.Community.GetSettingsResponse>(
                service, METHODID_GET_SETTINGS)))
        .addMethod(
          getUpdateSettingsMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              chess.v1.Community.UpdateSettingsRequest,
              chess.v1.Community.UpdateSettingsResponse>(
                service, METHODID_UPDATE_SETTINGS)))
        .addMethod(
          getGetQueueCooldownMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              chess.v1.Community.GetQueueCooldownRequest,
              chess.v1.Community.GetQueueCooldownResponse>(
                service, METHODID_GET_QUEUE_COOLDOWN)))
        .addMethod(
          getSendMessageMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              chess.v1.Community.SendMessageRequest,
              chess.v1.Community.SendMessageResponse>(
                service, METHODID_SEND_MESSAGE)))
        .addMethod(
          getListMessagesMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              chess.v1.Community.ListMessagesRequest,
              chess.v1.Community.ListMessagesResponse>(
                service, METHODID_LIST_MESSAGES)))
        .addMethod(
          getSetMuteMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              chess.v1.Community.SetMuteRequest,
              chess.v1.Community.SetMuteResponse>(
                service, METHODID_SET_MUTE)))
        .addMethod(
          getHeartbeatMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              chess.v1.Community.HeartbeatRequest,
              chess.v1.Community.HeartbeatResponse>(
                service, METHODID_HEARTBEAT)))
        .addMethod(
          getListWorkspacePresenceMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              chess.v1.Community.ListWorkspacePresenceRequest,
              chess.v1.Community.ListWorkspacePresenceResponse>(
                service, METHODID_LIST_WORKSPACE_PRESENCE)))
        .addMethod(
          getListFriendsMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              chess.v1.Community.ListFriendsRequest,
              chess.v1.Community.ListFriendsResponse>(
                service, METHODID_LIST_FRIENDS)))
        .addMethod(
          getRequestFriendMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              chess.v1.Community.RequestFriendRequest,
              chess.v1.Community.RequestFriendResponse>(
                service, METHODID_REQUEST_FRIEND)))
        .addMethod(
          getRespondFriendMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              chess.v1.Community.RespondFriendRequest,
              chess.v1.Community.RespondFriendResponse>(
                service, METHODID_RESPOND_FRIEND)))
        .addMethod(
          getRemoveFriendMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              chess.v1.Community.RemoveFriendRequest,
              chess.v1.Community.RemoveFriendResponse>(
                service, METHODID_REMOVE_FRIEND)))
        .addMethod(
          getSetBlockMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              chess.v1.Community.SetBlockRequest,
              chess.v1.Community.SetBlockResponse>(
                service, METHODID_SET_BLOCK)))
        .addMethod(
          getListChallengesMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              chess.v1.Community.ListChallengesRequest,
              chess.v1.Community.ListChallengesResponse>(
                service, METHODID_LIST_CHALLENGES)))
        .addMethod(
          getRematchMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              chess.v1.Community.RematchRequest,
              chess.v1.Community.RematchResponse>(
                service, METHODID_REMATCH)))
        .build();
  }

  private static abstract class SocialServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    SocialServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return chess.v1.Community.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("SocialService");
    }
  }

  private static final class SocialServiceFileDescriptorSupplier
      extends SocialServiceBaseDescriptorSupplier {
    SocialServiceFileDescriptorSupplier() {}
  }

  private static final class SocialServiceMethodDescriptorSupplier
      extends SocialServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final java.lang.String methodName;

    SocialServiceMethodDescriptorSupplier(java.lang.String methodName) {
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
      synchronized (SocialServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new SocialServiceFileDescriptorSupplier())
              .addMethod(getListPublicGamesMethod())
              .addMethod(getListWorkspaceGamesMethod())
              .addMethod(getGetWorkspaceLeaderboardMethod())
              .addMethod(getGetSettingsMethod())
              .addMethod(getUpdateSettingsMethod())
              .addMethod(getGetQueueCooldownMethod())
              .addMethod(getSendMessageMethod())
              .addMethod(getListMessagesMethod())
              .addMethod(getSetMuteMethod())
              .addMethod(getHeartbeatMethod())
              .addMethod(getListWorkspacePresenceMethod())
              .addMethod(getListFriendsMethod())
              .addMethod(getRequestFriendMethod())
              .addMethod(getRespondFriendMethod())
              .addMethod(getRemoveFriendMethod())
              .addMethod(getSetBlockMethod())
              .addMethod(getListChallengesMethod())
              .addMethod(getRematchMethod())
              .build();
        }
      }
    }
    return result;
  }
}
