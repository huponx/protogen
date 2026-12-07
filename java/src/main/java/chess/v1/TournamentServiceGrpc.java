package chess.v1;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 * <pre>
 * TournamentService: tournaments in three formats (Swiss, round robin, knockout), with a lifecycle, registration
 * management, organizers and arbiters. What a caller may do depends on their role in the tournament (organizer,
 * co-organizer, arbiter, participant, spectator, or an admin of the workspace), which the service checks; the permissions
 * below only say who may use the feature. See chess/docs/tournaments.md.
 * </pre>
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.69.1)",
    comments = "Source: chess/v1/community.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class TournamentServiceGrpc {

  private TournamentServiceGrpc() {}

  public static final java.lang.String SERVICE_NAME = "chess.v1.TournamentService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<chess.v1.Community.CreateTournamentRequest,
      chess.v1.Community.CreateTournamentResponse> getCreateTournamentMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CreateTournament",
      requestType = chess.v1.Community.CreateTournamentRequest.class,
      responseType = chess.v1.Community.CreateTournamentResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<chess.v1.Community.CreateTournamentRequest,
      chess.v1.Community.CreateTournamentResponse> getCreateTournamentMethod() {
    io.grpc.MethodDescriptor<chess.v1.Community.CreateTournamentRequest, chess.v1.Community.CreateTournamentResponse> getCreateTournamentMethod;
    if ((getCreateTournamentMethod = TournamentServiceGrpc.getCreateTournamentMethod) == null) {
      synchronized (TournamentServiceGrpc.class) {
        if ((getCreateTournamentMethod = TournamentServiceGrpc.getCreateTournamentMethod) == null) {
          TournamentServiceGrpc.getCreateTournamentMethod = getCreateTournamentMethod =
              io.grpc.MethodDescriptor.<chess.v1.Community.CreateTournamentRequest, chess.v1.Community.CreateTournamentResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CreateTournament"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Community.CreateTournamentRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Community.CreateTournamentResponse.getDefaultInstance()))
              .setSchemaDescriptor(new TournamentServiceMethodDescriptorSupplier("CreateTournament"))
              .build();
        }
      }
    }
    return getCreateTournamentMethod;
  }

  private static volatile io.grpc.MethodDescriptor<chess.v1.Community.ListTournamentsRequest,
      chess.v1.Community.ListTournamentsResponse> getListTournamentsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListTournaments",
      requestType = chess.v1.Community.ListTournamentsRequest.class,
      responseType = chess.v1.Community.ListTournamentsResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<chess.v1.Community.ListTournamentsRequest,
      chess.v1.Community.ListTournamentsResponse> getListTournamentsMethod() {
    io.grpc.MethodDescriptor<chess.v1.Community.ListTournamentsRequest, chess.v1.Community.ListTournamentsResponse> getListTournamentsMethod;
    if ((getListTournamentsMethod = TournamentServiceGrpc.getListTournamentsMethod) == null) {
      synchronized (TournamentServiceGrpc.class) {
        if ((getListTournamentsMethod = TournamentServiceGrpc.getListTournamentsMethod) == null) {
          TournamentServiceGrpc.getListTournamentsMethod = getListTournamentsMethod =
              io.grpc.MethodDescriptor.<chess.v1.Community.ListTournamentsRequest, chess.v1.Community.ListTournamentsResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListTournaments"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Community.ListTournamentsRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Community.ListTournamentsResponse.getDefaultInstance()))
              .setSchemaDescriptor(new TournamentServiceMethodDescriptorSupplier("ListTournaments"))
              .build();
        }
      }
    }
    return getListTournamentsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<chess.v1.Community.GetTournamentRequest,
      chess.v1.Community.GetTournamentResponse> getGetTournamentMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetTournament",
      requestType = chess.v1.Community.GetTournamentRequest.class,
      responseType = chess.v1.Community.GetTournamentResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<chess.v1.Community.GetTournamentRequest,
      chess.v1.Community.GetTournamentResponse> getGetTournamentMethod() {
    io.grpc.MethodDescriptor<chess.v1.Community.GetTournamentRequest, chess.v1.Community.GetTournamentResponse> getGetTournamentMethod;
    if ((getGetTournamentMethod = TournamentServiceGrpc.getGetTournamentMethod) == null) {
      synchronized (TournamentServiceGrpc.class) {
        if ((getGetTournamentMethod = TournamentServiceGrpc.getGetTournamentMethod) == null) {
          TournamentServiceGrpc.getGetTournamentMethod = getGetTournamentMethod =
              io.grpc.MethodDescriptor.<chess.v1.Community.GetTournamentRequest, chess.v1.Community.GetTournamentResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetTournament"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Community.GetTournamentRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Community.GetTournamentResponse.getDefaultInstance()))
              .setSchemaDescriptor(new TournamentServiceMethodDescriptorSupplier("GetTournament"))
              .build();
        }
      }
    }
    return getGetTournamentMethod;
  }

  private static volatile io.grpc.MethodDescriptor<chess.v1.Community.JoinTournamentRequest,
      chess.v1.Community.JoinTournamentResponse> getJoinTournamentMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "JoinTournament",
      requestType = chess.v1.Community.JoinTournamentRequest.class,
      responseType = chess.v1.Community.JoinTournamentResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<chess.v1.Community.JoinTournamentRequest,
      chess.v1.Community.JoinTournamentResponse> getJoinTournamentMethod() {
    io.grpc.MethodDescriptor<chess.v1.Community.JoinTournamentRequest, chess.v1.Community.JoinTournamentResponse> getJoinTournamentMethod;
    if ((getJoinTournamentMethod = TournamentServiceGrpc.getJoinTournamentMethod) == null) {
      synchronized (TournamentServiceGrpc.class) {
        if ((getJoinTournamentMethod = TournamentServiceGrpc.getJoinTournamentMethod) == null) {
          TournamentServiceGrpc.getJoinTournamentMethod = getJoinTournamentMethod =
              io.grpc.MethodDescriptor.<chess.v1.Community.JoinTournamentRequest, chess.v1.Community.JoinTournamentResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "JoinTournament"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Community.JoinTournamentRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Community.JoinTournamentResponse.getDefaultInstance()))
              .setSchemaDescriptor(new TournamentServiceMethodDescriptorSupplier("JoinTournament"))
              .build();
        }
      }
    }
    return getJoinTournamentMethod;
  }

  private static volatile io.grpc.MethodDescriptor<chess.v1.Community.WithdrawTournamentRequest,
      chess.v1.Community.WithdrawTournamentResponse> getWithdrawTournamentMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "WithdrawTournament",
      requestType = chess.v1.Community.WithdrawTournamentRequest.class,
      responseType = chess.v1.Community.WithdrawTournamentResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<chess.v1.Community.WithdrawTournamentRequest,
      chess.v1.Community.WithdrawTournamentResponse> getWithdrawTournamentMethod() {
    io.grpc.MethodDescriptor<chess.v1.Community.WithdrawTournamentRequest, chess.v1.Community.WithdrawTournamentResponse> getWithdrawTournamentMethod;
    if ((getWithdrawTournamentMethod = TournamentServiceGrpc.getWithdrawTournamentMethod) == null) {
      synchronized (TournamentServiceGrpc.class) {
        if ((getWithdrawTournamentMethod = TournamentServiceGrpc.getWithdrawTournamentMethod) == null) {
          TournamentServiceGrpc.getWithdrawTournamentMethod = getWithdrawTournamentMethod =
              io.grpc.MethodDescriptor.<chess.v1.Community.WithdrawTournamentRequest, chess.v1.Community.WithdrawTournamentResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "WithdrawTournament"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Community.WithdrawTournamentRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Community.WithdrawTournamentResponse.getDefaultInstance()))
              .setSchemaDescriptor(new TournamentServiceMethodDescriptorSupplier("WithdrawTournament"))
              .build();
        }
      }
    }
    return getWithdrawTournamentMethod;
  }

  private static volatile io.grpc.MethodDescriptor<chess.v1.Community.CancelTournamentRequest,
      chess.v1.Community.CancelTournamentResponse> getCancelTournamentMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CancelTournament",
      requestType = chess.v1.Community.CancelTournamentRequest.class,
      responseType = chess.v1.Community.CancelTournamentResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<chess.v1.Community.CancelTournamentRequest,
      chess.v1.Community.CancelTournamentResponse> getCancelTournamentMethod() {
    io.grpc.MethodDescriptor<chess.v1.Community.CancelTournamentRequest, chess.v1.Community.CancelTournamentResponse> getCancelTournamentMethod;
    if ((getCancelTournamentMethod = TournamentServiceGrpc.getCancelTournamentMethod) == null) {
      synchronized (TournamentServiceGrpc.class) {
        if ((getCancelTournamentMethod = TournamentServiceGrpc.getCancelTournamentMethod) == null) {
          TournamentServiceGrpc.getCancelTournamentMethod = getCancelTournamentMethod =
              io.grpc.MethodDescriptor.<chess.v1.Community.CancelTournamentRequest, chess.v1.Community.CancelTournamentResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CancelTournament"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Community.CancelTournamentRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Community.CancelTournamentResponse.getDefaultInstance()))
              .setSchemaDescriptor(new TournamentServiceMethodDescriptorSupplier("CancelTournament"))
              .build();
        }
      }
    }
    return getCancelTournamentMethod;
  }

  private static volatile io.grpc.MethodDescriptor<chess.v1.Community.UpdateTournamentRequest,
      chess.v1.Community.UpdateTournamentResponse> getUpdateTournamentMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "UpdateTournament",
      requestType = chess.v1.Community.UpdateTournamentRequest.class,
      responseType = chess.v1.Community.UpdateTournamentResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<chess.v1.Community.UpdateTournamentRequest,
      chess.v1.Community.UpdateTournamentResponse> getUpdateTournamentMethod() {
    io.grpc.MethodDescriptor<chess.v1.Community.UpdateTournamentRequest, chess.v1.Community.UpdateTournamentResponse> getUpdateTournamentMethod;
    if ((getUpdateTournamentMethod = TournamentServiceGrpc.getUpdateTournamentMethod) == null) {
      synchronized (TournamentServiceGrpc.class) {
        if ((getUpdateTournamentMethod = TournamentServiceGrpc.getUpdateTournamentMethod) == null) {
          TournamentServiceGrpc.getUpdateTournamentMethod = getUpdateTournamentMethod =
              io.grpc.MethodDescriptor.<chess.v1.Community.UpdateTournamentRequest, chess.v1.Community.UpdateTournamentResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UpdateTournament"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Community.UpdateTournamentRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Community.UpdateTournamentResponse.getDefaultInstance()))
              .setSchemaDescriptor(new TournamentServiceMethodDescriptorSupplier("UpdateTournament"))
              .build();
        }
      }
    }
    return getUpdateTournamentMethod;
  }

  private static volatile io.grpc.MethodDescriptor<chess.v1.Community.TransitionTournamentRequest,
      chess.v1.Community.TransitionTournamentResponse> getTransitionTournamentMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "TransitionTournament",
      requestType = chess.v1.Community.TransitionTournamentRequest.class,
      responseType = chess.v1.Community.TransitionTournamentResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<chess.v1.Community.TransitionTournamentRequest,
      chess.v1.Community.TransitionTournamentResponse> getTransitionTournamentMethod() {
    io.grpc.MethodDescriptor<chess.v1.Community.TransitionTournamentRequest, chess.v1.Community.TransitionTournamentResponse> getTransitionTournamentMethod;
    if ((getTransitionTournamentMethod = TournamentServiceGrpc.getTransitionTournamentMethod) == null) {
      synchronized (TournamentServiceGrpc.class) {
        if ((getTransitionTournamentMethod = TournamentServiceGrpc.getTransitionTournamentMethod) == null) {
          TournamentServiceGrpc.getTransitionTournamentMethod = getTransitionTournamentMethod =
              io.grpc.MethodDescriptor.<chess.v1.Community.TransitionTournamentRequest, chess.v1.Community.TransitionTournamentResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "TransitionTournament"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Community.TransitionTournamentRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Community.TransitionTournamentResponse.getDefaultInstance()))
              .setSchemaDescriptor(new TournamentServiceMethodDescriptorSupplier("TransitionTournament"))
              .build();
        }
      }
    }
    return getTransitionTournamentMethod;
  }

  private static volatile io.grpc.MethodDescriptor<chess.v1.Community.ListParticipantsRequest,
      chess.v1.Community.ListParticipantsResponse> getListParticipantsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListParticipants",
      requestType = chess.v1.Community.ListParticipantsRequest.class,
      responseType = chess.v1.Community.ListParticipantsResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<chess.v1.Community.ListParticipantsRequest,
      chess.v1.Community.ListParticipantsResponse> getListParticipantsMethod() {
    io.grpc.MethodDescriptor<chess.v1.Community.ListParticipantsRequest, chess.v1.Community.ListParticipantsResponse> getListParticipantsMethod;
    if ((getListParticipantsMethod = TournamentServiceGrpc.getListParticipantsMethod) == null) {
      synchronized (TournamentServiceGrpc.class) {
        if ((getListParticipantsMethod = TournamentServiceGrpc.getListParticipantsMethod) == null) {
          TournamentServiceGrpc.getListParticipantsMethod = getListParticipantsMethod =
              io.grpc.MethodDescriptor.<chess.v1.Community.ListParticipantsRequest, chess.v1.Community.ListParticipantsResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListParticipants"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Community.ListParticipantsRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Community.ListParticipantsResponse.getDefaultInstance()))
              .setSchemaDescriptor(new TournamentServiceMethodDescriptorSupplier("ListParticipants"))
              .build();
        }
      }
    }
    return getListParticipantsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<chess.v1.Community.ReviewRegistrationRequest,
      chess.v1.Community.ReviewRegistrationResponse> getReviewRegistrationMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ReviewRegistration",
      requestType = chess.v1.Community.ReviewRegistrationRequest.class,
      responseType = chess.v1.Community.ReviewRegistrationResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<chess.v1.Community.ReviewRegistrationRequest,
      chess.v1.Community.ReviewRegistrationResponse> getReviewRegistrationMethod() {
    io.grpc.MethodDescriptor<chess.v1.Community.ReviewRegistrationRequest, chess.v1.Community.ReviewRegistrationResponse> getReviewRegistrationMethod;
    if ((getReviewRegistrationMethod = TournamentServiceGrpc.getReviewRegistrationMethod) == null) {
      synchronized (TournamentServiceGrpc.class) {
        if ((getReviewRegistrationMethod = TournamentServiceGrpc.getReviewRegistrationMethod) == null) {
          TournamentServiceGrpc.getReviewRegistrationMethod = getReviewRegistrationMethod =
              io.grpc.MethodDescriptor.<chess.v1.Community.ReviewRegistrationRequest, chess.v1.Community.ReviewRegistrationResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ReviewRegistration"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Community.ReviewRegistrationRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Community.ReviewRegistrationResponse.getDefaultInstance()))
              .setSchemaDescriptor(new TournamentServiceMethodDescriptorSupplier("ReviewRegistration"))
              .build();
        }
      }
    }
    return getReviewRegistrationMethod;
  }

  private static volatile io.grpc.MethodDescriptor<chess.v1.Community.InviteToTournamentRequest,
      chess.v1.Community.InviteToTournamentResponse> getInviteToTournamentMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "InviteToTournament",
      requestType = chess.v1.Community.InviteToTournamentRequest.class,
      responseType = chess.v1.Community.InviteToTournamentResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<chess.v1.Community.InviteToTournamentRequest,
      chess.v1.Community.InviteToTournamentResponse> getInviteToTournamentMethod() {
    io.grpc.MethodDescriptor<chess.v1.Community.InviteToTournamentRequest, chess.v1.Community.InviteToTournamentResponse> getInviteToTournamentMethod;
    if ((getInviteToTournamentMethod = TournamentServiceGrpc.getInviteToTournamentMethod) == null) {
      synchronized (TournamentServiceGrpc.class) {
        if ((getInviteToTournamentMethod = TournamentServiceGrpc.getInviteToTournamentMethod) == null) {
          TournamentServiceGrpc.getInviteToTournamentMethod = getInviteToTournamentMethod =
              io.grpc.MethodDescriptor.<chess.v1.Community.InviteToTournamentRequest, chess.v1.Community.InviteToTournamentResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "InviteToTournament"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Community.InviteToTournamentRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Community.InviteToTournamentResponse.getDefaultInstance()))
              .setSchemaDescriptor(new TournamentServiceMethodDescriptorSupplier("InviteToTournament"))
              .build();
        }
      }
    }
    return getInviteToTournamentMethod;
  }

  private static volatile io.grpc.MethodDescriptor<chess.v1.Community.DisqualifyPlayerRequest,
      chess.v1.Community.DisqualifyPlayerResponse> getDisqualifyPlayerMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "DisqualifyPlayer",
      requestType = chess.v1.Community.DisqualifyPlayerRequest.class,
      responseType = chess.v1.Community.DisqualifyPlayerResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<chess.v1.Community.DisqualifyPlayerRequest,
      chess.v1.Community.DisqualifyPlayerResponse> getDisqualifyPlayerMethod() {
    io.grpc.MethodDescriptor<chess.v1.Community.DisqualifyPlayerRequest, chess.v1.Community.DisqualifyPlayerResponse> getDisqualifyPlayerMethod;
    if ((getDisqualifyPlayerMethod = TournamentServiceGrpc.getDisqualifyPlayerMethod) == null) {
      synchronized (TournamentServiceGrpc.class) {
        if ((getDisqualifyPlayerMethod = TournamentServiceGrpc.getDisqualifyPlayerMethod) == null) {
          TournamentServiceGrpc.getDisqualifyPlayerMethod = getDisqualifyPlayerMethod =
              io.grpc.MethodDescriptor.<chess.v1.Community.DisqualifyPlayerRequest, chess.v1.Community.DisqualifyPlayerResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "DisqualifyPlayer"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Community.DisqualifyPlayerRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Community.DisqualifyPlayerResponse.getDefaultInstance()))
              .setSchemaDescriptor(new TournamentServiceMethodDescriptorSupplier("DisqualifyPlayer"))
              .build();
        }
      }
    }
    return getDisqualifyPlayerMethod;
  }

  private static volatile io.grpc.MethodDescriptor<chess.v1.Community.SetSeedsRequest,
      chess.v1.Community.SetSeedsResponse> getSetSeedsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "SetSeeds",
      requestType = chess.v1.Community.SetSeedsRequest.class,
      responseType = chess.v1.Community.SetSeedsResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<chess.v1.Community.SetSeedsRequest,
      chess.v1.Community.SetSeedsResponse> getSetSeedsMethod() {
    io.grpc.MethodDescriptor<chess.v1.Community.SetSeedsRequest, chess.v1.Community.SetSeedsResponse> getSetSeedsMethod;
    if ((getSetSeedsMethod = TournamentServiceGrpc.getSetSeedsMethod) == null) {
      synchronized (TournamentServiceGrpc.class) {
        if ((getSetSeedsMethod = TournamentServiceGrpc.getSetSeedsMethod) == null) {
          TournamentServiceGrpc.getSetSeedsMethod = getSetSeedsMethod =
              io.grpc.MethodDescriptor.<chess.v1.Community.SetSeedsRequest, chess.v1.Community.SetSeedsResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "SetSeeds"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Community.SetSeedsRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Community.SetSeedsResponse.getDefaultInstance()))
              .setSchemaDescriptor(new TournamentServiceMethodDescriptorSupplier("SetSeeds"))
              .build();
        }
      }
    }
    return getSetSeedsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<chess.v1.Community.SetOrganizerRequest,
      chess.v1.Community.SetOrganizerResponse> getSetOrganizerMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "SetOrganizer",
      requestType = chess.v1.Community.SetOrganizerRequest.class,
      responseType = chess.v1.Community.SetOrganizerResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<chess.v1.Community.SetOrganizerRequest,
      chess.v1.Community.SetOrganizerResponse> getSetOrganizerMethod() {
    io.grpc.MethodDescriptor<chess.v1.Community.SetOrganizerRequest, chess.v1.Community.SetOrganizerResponse> getSetOrganizerMethod;
    if ((getSetOrganizerMethod = TournamentServiceGrpc.getSetOrganizerMethod) == null) {
      synchronized (TournamentServiceGrpc.class) {
        if ((getSetOrganizerMethod = TournamentServiceGrpc.getSetOrganizerMethod) == null) {
          TournamentServiceGrpc.getSetOrganizerMethod = getSetOrganizerMethod =
              io.grpc.MethodDescriptor.<chess.v1.Community.SetOrganizerRequest, chess.v1.Community.SetOrganizerResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "SetOrganizer"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Community.SetOrganizerRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Community.SetOrganizerResponse.getDefaultInstance()))
              .setSchemaDescriptor(new TournamentServiceMethodDescriptorSupplier("SetOrganizer"))
              .build();
        }
      }
    }
    return getSetOrganizerMethod;
  }

  private static volatile io.grpc.MethodDescriptor<chess.v1.Community.RemoveOrganizerRequest,
      chess.v1.Community.RemoveOrganizerResponse> getRemoveOrganizerMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "RemoveOrganizer",
      requestType = chess.v1.Community.RemoveOrganizerRequest.class,
      responseType = chess.v1.Community.RemoveOrganizerResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<chess.v1.Community.RemoveOrganizerRequest,
      chess.v1.Community.RemoveOrganizerResponse> getRemoveOrganizerMethod() {
    io.grpc.MethodDescriptor<chess.v1.Community.RemoveOrganizerRequest, chess.v1.Community.RemoveOrganizerResponse> getRemoveOrganizerMethod;
    if ((getRemoveOrganizerMethod = TournamentServiceGrpc.getRemoveOrganizerMethod) == null) {
      synchronized (TournamentServiceGrpc.class) {
        if ((getRemoveOrganizerMethod = TournamentServiceGrpc.getRemoveOrganizerMethod) == null) {
          TournamentServiceGrpc.getRemoveOrganizerMethod = getRemoveOrganizerMethod =
              io.grpc.MethodDescriptor.<chess.v1.Community.RemoveOrganizerRequest, chess.v1.Community.RemoveOrganizerResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "RemoveOrganizer"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Community.RemoveOrganizerRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Community.RemoveOrganizerResponse.getDefaultInstance()))
              .setSchemaDescriptor(new TournamentServiceMethodDescriptorSupplier("RemoveOrganizer"))
              .build();
        }
      }
    }
    return getRemoveOrganizerMethod;
  }

  private static volatile io.grpc.MethodDescriptor<chess.v1.Community.SetMatchResultRequest,
      chess.v1.Community.SetMatchResultResponse> getSetMatchResultMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "SetMatchResult",
      requestType = chess.v1.Community.SetMatchResultRequest.class,
      responseType = chess.v1.Community.SetMatchResultResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<chess.v1.Community.SetMatchResultRequest,
      chess.v1.Community.SetMatchResultResponse> getSetMatchResultMethod() {
    io.grpc.MethodDescriptor<chess.v1.Community.SetMatchResultRequest, chess.v1.Community.SetMatchResultResponse> getSetMatchResultMethod;
    if ((getSetMatchResultMethod = TournamentServiceGrpc.getSetMatchResultMethod) == null) {
      synchronized (TournamentServiceGrpc.class) {
        if ((getSetMatchResultMethod = TournamentServiceGrpc.getSetMatchResultMethod) == null) {
          TournamentServiceGrpc.getSetMatchResultMethod = getSetMatchResultMethod =
              io.grpc.MethodDescriptor.<chess.v1.Community.SetMatchResultRequest, chess.v1.Community.SetMatchResultResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "SetMatchResult"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Community.SetMatchResultRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Community.SetMatchResultResponse.getDefaultInstance()))
              .setSchemaDescriptor(new TournamentServiceMethodDescriptorSupplier("SetMatchResult"))
              .build();
        }
      }
    }
    return getSetMatchResultMethod;
  }

  private static volatile io.grpc.MethodDescriptor<chess.v1.Community.DisputeMatchRequest,
      chess.v1.Community.DisputeMatchResponse> getDisputeMatchMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "DisputeMatch",
      requestType = chess.v1.Community.DisputeMatchRequest.class,
      responseType = chess.v1.Community.DisputeMatchResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<chess.v1.Community.DisputeMatchRequest,
      chess.v1.Community.DisputeMatchResponse> getDisputeMatchMethod() {
    io.grpc.MethodDescriptor<chess.v1.Community.DisputeMatchRequest, chess.v1.Community.DisputeMatchResponse> getDisputeMatchMethod;
    if ((getDisputeMatchMethod = TournamentServiceGrpc.getDisputeMatchMethod) == null) {
      synchronized (TournamentServiceGrpc.class) {
        if ((getDisputeMatchMethod = TournamentServiceGrpc.getDisputeMatchMethod) == null) {
          TournamentServiceGrpc.getDisputeMatchMethod = getDisputeMatchMethod =
              io.grpc.MethodDescriptor.<chess.v1.Community.DisputeMatchRequest, chess.v1.Community.DisputeMatchResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "DisputeMatch"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Community.DisputeMatchRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Community.DisputeMatchResponse.getDefaultInstance()))
              .setSchemaDescriptor(new TournamentServiceMethodDescriptorSupplier("DisputeMatch"))
              .build();
        }
      }
    }
    return getDisputeMatchMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static TournamentServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<TournamentServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<TournamentServiceStub>() {
        @java.lang.Override
        public TournamentServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new TournamentServiceStub(channel, callOptions);
        }
      };
    return TournamentServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static TournamentServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<TournamentServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<TournamentServiceBlockingStub>() {
        @java.lang.Override
        public TournamentServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new TournamentServiceBlockingStub(channel, callOptions);
        }
      };
    return TournamentServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static TournamentServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<TournamentServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<TournamentServiceFutureStub>() {
        @java.lang.Override
        public TournamentServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new TournamentServiceFutureStub(channel, callOptions);
        }
      };
    return TournamentServiceFutureStub.newStub(factory, channel);
  }

  /**
   * <pre>
   * TournamentService: tournaments in three formats (Swiss, round robin, knockout), with a lifecycle, registration
   * management, organizers and arbiters. What a caller may do depends on their role in the tournament (organizer,
   * co-organizer, arbiter, participant, spectator, or an admin of the workspace), which the service checks; the permissions
   * below only say who may use the feature. See chess/docs/tournaments.md.
   * </pre>
   */
  public interface AsyncService {

    /**
     * <pre>
     * CreateTournament makes a tournament. Without a phase it opens the registration and registers the creator (the first version of the API).
     * </pre>
     */
    default void createTournament(chess.v1.Community.CreateTournamentRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Community.CreateTournamentResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCreateTournamentMethod(), responseObserver);
    }

    /**
     * <pre>
     * ListTournaments lists the tournaments the caller may see (and those of a workspace the caller is a member of).
     * </pre>
     */
    default void listTournaments(chess.v1.Community.ListTournamentsRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Community.ListTournamentsResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListTournamentsMethod(), responseObserver);
    }

    /**
     * <pre>
     * GetTournament returns a tournament with its standings and pairings.
     * </pre>
     */
    default void getTournament(chess.v1.Community.GetTournamentRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Community.GetTournamentResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetTournamentMethod(), responseObserver);
    }

    /**
     */
    default void joinTournament(chess.v1.Community.JoinTournamentRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Community.JoinTournamentResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getJoinTournamentMethod(), responseObserver);
    }

    /**
     */
    default void withdrawTournament(chess.v1.Community.WithdrawTournamentRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Community.WithdrawTournamentResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getWithdrawTournamentMethod(), responseObserver);
    }

    /**
     * <pre>
     * CancelTournament cancels a tournament (its organizers).
     * </pre>
     */
    default void cancelTournament(chess.v1.Community.CancelTournamentRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Community.CancelTournamentResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCancelTournamentMethod(), responseObserver);
    }

    /**
     * <pre>
     * UpdateTournament changes the settings; what the phase has frozen is refused.
     * </pre>
     */
    default void updateTournament(chess.v1.Community.UpdateTournamentRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Community.UpdateTournamentResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUpdateTournamentMethod(), responseObserver);
    }

    /**
     * <pre>
     * TransitionTournament moves the tournament to another phase (publish, open or close the registration, start, pause, resume, complete, cancel).
     * </pre>
     */
    default void transitionTournament(chess.v1.Community.TransitionTournamentRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Community.TransitionTournamentResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getTransitionTournamentMethod(), responseObserver);
    }

    /**
     * <pre>
     * ListParticipants lists the registrations (all of them for the organizers, the confirmed ones for everybody else).
     * </pre>
     */
    default void listParticipants(chess.v1.Community.ListParticipantsRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Community.ListParticipantsResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListParticipantsMethod(), responseObserver);
    }

    /**
     * <pre>
     * ReviewRegistration approves or rejects a registration that waits for the organizer.
     * </pre>
     */
    default void reviewRegistration(chess.v1.Community.ReviewRegistrationRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Community.ReviewRegistrationResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getReviewRegistrationMethod(), responseObserver);
    }

    /**
     */
    default void inviteToTournament(chess.v1.Community.InviteToTournamentRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Community.InviteToTournamentResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getInviteToTournamentMethod(), responseObserver);
    }

    /**
     */
    default void disqualifyPlayer(chess.v1.Community.DisqualifyPlayerRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Community.DisqualifyPlayerResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDisqualifyPlayerMethod(), responseObserver);
    }

    /**
     * <pre>
     * SetSeeds gives the seeds the organizer chose (used when the tournament seeds by hand).
     * </pre>
     */
    default void setSeeds(chess.v1.Community.SetSeedsRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Community.SetSeedsResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getSetSeedsMethod(), responseObserver);
    }

    /**
     * <pre>
     * SetOrganizer makes a user a co-organizer or an arbiter (the organizer only).
     * </pre>
     */
    default void setOrganizer(chess.v1.Community.SetOrganizerRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Community.SetOrganizerResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getSetOrganizerMethod(), responseObserver);
    }

    /**
     */
    default void removeOrganizer(chess.v1.Community.RemoveOrganizerRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Community.RemoveOrganizerResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getRemoveOrganizerMethod(), responseObserver);
    }

    /**
     * <pre>
     * SetMatchResult records the decision of an arbiter about a match (it never touches the game).
     * </pre>
     */
    default void setMatchResult(chess.v1.Community.SetMatchResultRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Community.SetMatchResultResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getSetMatchResultMethod(), responseObserver);
    }

    /**
     * <pre>
     * DisputeMatch reports a problem with a match: the tournament waits for an arbiter.
     * </pre>
     */
    default void disputeMatch(chess.v1.Community.DisputeMatchRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Community.DisputeMatchResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDisputeMatchMethod(), responseObserver);
    }
  }

  /**
   * Base class for the server implementation of the service TournamentService.
   * <pre>
   * TournamentService: tournaments in three formats (Swiss, round robin, knockout), with a lifecycle, registration
   * management, organizers and arbiters. What a caller may do depends on their role in the tournament (organizer,
   * co-organizer, arbiter, participant, spectator, or an admin of the workspace), which the service checks; the permissions
   * below only say who may use the feature. See chess/docs/tournaments.md.
   * </pre>
   */
  public static abstract class TournamentServiceImplBase
      implements io.grpc.BindableService, AsyncService {

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return TournamentServiceGrpc.bindService(this);
    }
  }

  /**
   * A stub to allow clients to do asynchronous rpc calls to service TournamentService.
   * <pre>
   * TournamentService: tournaments in three formats (Swiss, round robin, knockout), with a lifecycle, registration
   * management, organizers and arbiters. What a caller may do depends on their role in the tournament (organizer,
   * co-organizer, arbiter, participant, spectator, or an admin of the workspace), which the service checks; the permissions
   * below only say who may use the feature. See chess/docs/tournaments.md.
   * </pre>
   */
  public static final class TournamentServiceStub
      extends io.grpc.stub.AbstractAsyncStub<TournamentServiceStub> {
    private TournamentServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected TournamentServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new TournamentServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * CreateTournament makes a tournament. Without a phase it opens the registration and registers the creator (the first version of the API).
     * </pre>
     */
    public void createTournament(chess.v1.Community.CreateTournamentRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Community.CreateTournamentResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCreateTournamentMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * ListTournaments lists the tournaments the caller may see (and those of a workspace the caller is a member of).
     * </pre>
     */
    public void listTournaments(chess.v1.Community.ListTournamentsRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Community.ListTournamentsResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListTournamentsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * GetTournament returns a tournament with its standings and pairings.
     * </pre>
     */
    public void getTournament(chess.v1.Community.GetTournamentRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Community.GetTournamentResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetTournamentMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void joinTournament(chess.v1.Community.JoinTournamentRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Community.JoinTournamentResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getJoinTournamentMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void withdrawTournament(chess.v1.Community.WithdrawTournamentRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Community.WithdrawTournamentResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getWithdrawTournamentMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * CancelTournament cancels a tournament (its organizers).
     * </pre>
     */
    public void cancelTournament(chess.v1.Community.CancelTournamentRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Community.CancelTournamentResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCancelTournamentMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * UpdateTournament changes the settings; what the phase has frozen is refused.
     * </pre>
     */
    public void updateTournament(chess.v1.Community.UpdateTournamentRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Community.UpdateTournamentResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUpdateTournamentMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * TransitionTournament moves the tournament to another phase (publish, open or close the registration, start, pause, resume, complete, cancel).
     * </pre>
     */
    public void transitionTournament(chess.v1.Community.TransitionTournamentRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Community.TransitionTournamentResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getTransitionTournamentMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * ListParticipants lists the registrations (all of them for the organizers, the confirmed ones for everybody else).
     * </pre>
     */
    public void listParticipants(chess.v1.Community.ListParticipantsRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Community.ListParticipantsResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListParticipantsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * ReviewRegistration approves or rejects a registration that waits for the organizer.
     * </pre>
     */
    public void reviewRegistration(chess.v1.Community.ReviewRegistrationRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Community.ReviewRegistrationResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getReviewRegistrationMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void inviteToTournament(chess.v1.Community.InviteToTournamentRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Community.InviteToTournamentResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getInviteToTournamentMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void disqualifyPlayer(chess.v1.Community.DisqualifyPlayerRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Community.DisqualifyPlayerResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDisqualifyPlayerMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * SetSeeds gives the seeds the organizer chose (used when the tournament seeds by hand).
     * </pre>
     */
    public void setSeeds(chess.v1.Community.SetSeedsRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Community.SetSeedsResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getSetSeedsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * SetOrganizer makes a user a co-organizer or an arbiter (the organizer only).
     * </pre>
     */
    public void setOrganizer(chess.v1.Community.SetOrganizerRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Community.SetOrganizerResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getSetOrganizerMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void removeOrganizer(chess.v1.Community.RemoveOrganizerRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Community.RemoveOrganizerResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getRemoveOrganizerMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * SetMatchResult records the decision of an arbiter about a match (it never touches the game).
     * </pre>
     */
    public void setMatchResult(chess.v1.Community.SetMatchResultRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Community.SetMatchResultResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getSetMatchResultMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * DisputeMatch reports a problem with a match: the tournament waits for an arbiter.
     * </pre>
     */
    public void disputeMatch(chess.v1.Community.DisputeMatchRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Community.DisputeMatchResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDisputeMatchMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   * A stub to allow clients to do synchronous rpc calls to service TournamentService.
   * <pre>
   * TournamentService: tournaments in three formats (Swiss, round robin, knockout), with a lifecycle, registration
   * management, organizers and arbiters. What a caller may do depends on their role in the tournament (organizer,
   * co-organizer, arbiter, participant, spectator, or an admin of the workspace), which the service checks; the permissions
   * below only say who may use the feature. See chess/docs/tournaments.md.
   * </pre>
   */
  public static final class TournamentServiceBlockingStub
      extends io.grpc.stub.AbstractBlockingStub<TournamentServiceBlockingStub> {
    private TournamentServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected TournamentServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new TournamentServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * CreateTournament makes a tournament. Without a phase it opens the registration and registers the creator (the first version of the API).
     * </pre>
     */
    public chess.v1.Community.CreateTournamentResponse createTournament(chess.v1.Community.CreateTournamentRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCreateTournamentMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * ListTournaments lists the tournaments the caller may see (and those of a workspace the caller is a member of).
     * </pre>
     */
    public chess.v1.Community.ListTournamentsResponse listTournaments(chess.v1.Community.ListTournamentsRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListTournamentsMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * GetTournament returns a tournament with its standings and pairings.
     * </pre>
     */
    public chess.v1.Community.GetTournamentResponse getTournament(chess.v1.Community.GetTournamentRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetTournamentMethod(), getCallOptions(), request);
    }

    /**
     */
    public chess.v1.Community.JoinTournamentResponse joinTournament(chess.v1.Community.JoinTournamentRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getJoinTournamentMethod(), getCallOptions(), request);
    }

    /**
     */
    public chess.v1.Community.WithdrawTournamentResponse withdrawTournament(chess.v1.Community.WithdrawTournamentRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getWithdrawTournamentMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * CancelTournament cancels a tournament (its organizers).
     * </pre>
     */
    public chess.v1.Community.CancelTournamentResponse cancelTournament(chess.v1.Community.CancelTournamentRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCancelTournamentMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * UpdateTournament changes the settings; what the phase has frozen is refused.
     * </pre>
     */
    public chess.v1.Community.UpdateTournamentResponse updateTournament(chess.v1.Community.UpdateTournamentRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUpdateTournamentMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * TransitionTournament moves the tournament to another phase (publish, open or close the registration, start, pause, resume, complete, cancel).
     * </pre>
     */
    public chess.v1.Community.TransitionTournamentResponse transitionTournament(chess.v1.Community.TransitionTournamentRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getTransitionTournamentMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * ListParticipants lists the registrations (all of them for the organizers, the confirmed ones for everybody else).
     * </pre>
     */
    public chess.v1.Community.ListParticipantsResponse listParticipants(chess.v1.Community.ListParticipantsRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListParticipantsMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * ReviewRegistration approves or rejects a registration that waits for the organizer.
     * </pre>
     */
    public chess.v1.Community.ReviewRegistrationResponse reviewRegistration(chess.v1.Community.ReviewRegistrationRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getReviewRegistrationMethod(), getCallOptions(), request);
    }

    /**
     */
    public chess.v1.Community.InviteToTournamentResponse inviteToTournament(chess.v1.Community.InviteToTournamentRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getInviteToTournamentMethod(), getCallOptions(), request);
    }

    /**
     */
    public chess.v1.Community.DisqualifyPlayerResponse disqualifyPlayer(chess.v1.Community.DisqualifyPlayerRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDisqualifyPlayerMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * SetSeeds gives the seeds the organizer chose (used when the tournament seeds by hand).
     * </pre>
     */
    public chess.v1.Community.SetSeedsResponse setSeeds(chess.v1.Community.SetSeedsRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getSetSeedsMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * SetOrganizer makes a user a co-organizer or an arbiter (the organizer only).
     * </pre>
     */
    public chess.v1.Community.SetOrganizerResponse setOrganizer(chess.v1.Community.SetOrganizerRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getSetOrganizerMethod(), getCallOptions(), request);
    }

    /**
     */
    public chess.v1.Community.RemoveOrganizerResponse removeOrganizer(chess.v1.Community.RemoveOrganizerRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getRemoveOrganizerMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * SetMatchResult records the decision of an arbiter about a match (it never touches the game).
     * </pre>
     */
    public chess.v1.Community.SetMatchResultResponse setMatchResult(chess.v1.Community.SetMatchResultRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getSetMatchResultMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * DisputeMatch reports a problem with a match: the tournament waits for an arbiter.
     * </pre>
     */
    public chess.v1.Community.DisputeMatchResponse disputeMatch(chess.v1.Community.DisputeMatchRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDisputeMatchMethod(), getCallOptions(), request);
    }
  }

  /**
   * A stub to allow clients to do ListenableFuture-style rpc calls to service TournamentService.
   * <pre>
   * TournamentService: tournaments in three formats (Swiss, round robin, knockout), with a lifecycle, registration
   * management, organizers and arbiters. What a caller may do depends on their role in the tournament (organizer,
   * co-organizer, arbiter, participant, spectator, or an admin of the workspace), which the service checks; the permissions
   * below only say who may use the feature. See chess/docs/tournaments.md.
   * </pre>
   */
  public static final class TournamentServiceFutureStub
      extends io.grpc.stub.AbstractFutureStub<TournamentServiceFutureStub> {
    private TournamentServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected TournamentServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new TournamentServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * CreateTournament makes a tournament. Without a phase it opens the registration and registers the creator (the first version of the API).
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<chess.v1.Community.CreateTournamentResponse> createTournament(
        chess.v1.Community.CreateTournamentRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCreateTournamentMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * ListTournaments lists the tournaments the caller may see (and those of a workspace the caller is a member of).
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<chess.v1.Community.ListTournamentsResponse> listTournaments(
        chess.v1.Community.ListTournamentsRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListTournamentsMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * GetTournament returns a tournament with its standings and pairings.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<chess.v1.Community.GetTournamentResponse> getTournament(
        chess.v1.Community.GetTournamentRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetTournamentMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<chess.v1.Community.JoinTournamentResponse> joinTournament(
        chess.v1.Community.JoinTournamentRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getJoinTournamentMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<chess.v1.Community.WithdrawTournamentResponse> withdrawTournament(
        chess.v1.Community.WithdrawTournamentRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getWithdrawTournamentMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * CancelTournament cancels a tournament (its organizers).
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<chess.v1.Community.CancelTournamentResponse> cancelTournament(
        chess.v1.Community.CancelTournamentRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCancelTournamentMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * UpdateTournament changes the settings; what the phase has frozen is refused.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<chess.v1.Community.UpdateTournamentResponse> updateTournament(
        chess.v1.Community.UpdateTournamentRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUpdateTournamentMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * TransitionTournament moves the tournament to another phase (publish, open or close the registration, start, pause, resume, complete, cancel).
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<chess.v1.Community.TransitionTournamentResponse> transitionTournament(
        chess.v1.Community.TransitionTournamentRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getTransitionTournamentMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * ListParticipants lists the registrations (all of them for the organizers, the confirmed ones for everybody else).
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<chess.v1.Community.ListParticipantsResponse> listParticipants(
        chess.v1.Community.ListParticipantsRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListParticipantsMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * ReviewRegistration approves or rejects a registration that waits for the organizer.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<chess.v1.Community.ReviewRegistrationResponse> reviewRegistration(
        chess.v1.Community.ReviewRegistrationRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getReviewRegistrationMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<chess.v1.Community.InviteToTournamentResponse> inviteToTournament(
        chess.v1.Community.InviteToTournamentRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getInviteToTournamentMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<chess.v1.Community.DisqualifyPlayerResponse> disqualifyPlayer(
        chess.v1.Community.DisqualifyPlayerRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getDisqualifyPlayerMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * SetSeeds gives the seeds the organizer chose (used when the tournament seeds by hand).
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<chess.v1.Community.SetSeedsResponse> setSeeds(
        chess.v1.Community.SetSeedsRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getSetSeedsMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * SetOrganizer makes a user a co-organizer or an arbiter (the organizer only).
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<chess.v1.Community.SetOrganizerResponse> setOrganizer(
        chess.v1.Community.SetOrganizerRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getSetOrganizerMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<chess.v1.Community.RemoveOrganizerResponse> removeOrganizer(
        chess.v1.Community.RemoveOrganizerRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getRemoveOrganizerMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * SetMatchResult records the decision of an arbiter about a match (it never touches the game).
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<chess.v1.Community.SetMatchResultResponse> setMatchResult(
        chess.v1.Community.SetMatchResultRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getSetMatchResultMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * DisputeMatch reports a problem with a match: the tournament waits for an arbiter.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<chess.v1.Community.DisputeMatchResponse> disputeMatch(
        chess.v1.Community.DisputeMatchRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getDisputeMatchMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_CREATE_TOURNAMENT = 0;
  private static final int METHODID_LIST_TOURNAMENTS = 1;
  private static final int METHODID_GET_TOURNAMENT = 2;
  private static final int METHODID_JOIN_TOURNAMENT = 3;
  private static final int METHODID_WITHDRAW_TOURNAMENT = 4;
  private static final int METHODID_CANCEL_TOURNAMENT = 5;
  private static final int METHODID_UPDATE_TOURNAMENT = 6;
  private static final int METHODID_TRANSITION_TOURNAMENT = 7;
  private static final int METHODID_LIST_PARTICIPANTS = 8;
  private static final int METHODID_REVIEW_REGISTRATION = 9;
  private static final int METHODID_INVITE_TO_TOURNAMENT = 10;
  private static final int METHODID_DISQUALIFY_PLAYER = 11;
  private static final int METHODID_SET_SEEDS = 12;
  private static final int METHODID_SET_ORGANIZER = 13;
  private static final int METHODID_REMOVE_ORGANIZER = 14;
  private static final int METHODID_SET_MATCH_RESULT = 15;
  private static final int METHODID_DISPUTE_MATCH = 16;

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
        case METHODID_CREATE_TOURNAMENT:
          serviceImpl.createTournament((chess.v1.Community.CreateTournamentRequest) request,
              (io.grpc.stub.StreamObserver<chess.v1.Community.CreateTournamentResponse>) responseObserver);
          break;
        case METHODID_LIST_TOURNAMENTS:
          serviceImpl.listTournaments((chess.v1.Community.ListTournamentsRequest) request,
              (io.grpc.stub.StreamObserver<chess.v1.Community.ListTournamentsResponse>) responseObserver);
          break;
        case METHODID_GET_TOURNAMENT:
          serviceImpl.getTournament((chess.v1.Community.GetTournamentRequest) request,
              (io.grpc.stub.StreamObserver<chess.v1.Community.GetTournamentResponse>) responseObserver);
          break;
        case METHODID_JOIN_TOURNAMENT:
          serviceImpl.joinTournament((chess.v1.Community.JoinTournamentRequest) request,
              (io.grpc.stub.StreamObserver<chess.v1.Community.JoinTournamentResponse>) responseObserver);
          break;
        case METHODID_WITHDRAW_TOURNAMENT:
          serviceImpl.withdrawTournament((chess.v1.Community.WithdrawTournamentRequest) request,
              (io.grpc.stub.StreamObserver<chess.v1.Community.WithdrawTournamentResponse>) responseObserver);
          break;
        case METHODID_CANCEL_TOURNAMENT:
          serviceImpl.cancelTournament((chess.v1.Community.CancelTournamentRequest) request,
              (io.grpc.stub.StreamObserver<chess.v1.Community.CancelTournamentResponse>) responseObserver);
          break;
        case METHODID_UPDATE_TOURNAMENT:
          serviceImpl.updateTournament((chess.v1.Community.UpdateTournamentRequest) request,
              (io.grpc.stub.StreamObserver<chess.v1.Community.UpdateTournamentResponse>) responseObserver);
          break;
        case METHODID_TRANSITION_TOURNAMENT:
          serviceImpl.transitionTournament((chess.v1.Community.TransitionTournamentRequest) request,
              (io.grpc.stub.StreamObserver<chess.v1.Community.TransitionTournamentResponse>) responseObserver);
          break;
        case METHODID_LIST_PARTICIPANTS:
          serviceImpl.listParticipants((chess.v1.Community.ListParticipantsRequest) request,
              (io.grpc.stub.StreamObserver<chess.v1.Community.ListParticipantsResponse>) responseObserver);
          break;
        case METHODID_REVIEW_REGISTRATION:
          serviceImpl.reviewRegistration((chess.v1.Community.ReviewRegistrationRequest) request,
              (io.grpc.stub.StreamObserver<chess.v1.Community.ReviewRegistrationResponse>) responseObserver);
          break;
        case METHODID_INVITE_TO_TOURNAMENT:
          serviceImpl.inviteToTournament((chess.v1.Community.InviteToTournamentRequest) request,
              (io.grpc.stub.StreamObserver<chess.v1.Community.InviteToTournamentResponse>) responseObserver);
          break;
        case METHODID_DISQUALIFY_PLAYER:
          serviceImpl.disqualifyPlayer((chess.v1.Community.DisqualifyPlayerRequest) request,
              (io.grpc.stub.StreamObserver<chess.v1.Community.DisqualifyPlayerResponse>) responseObserver);
          break;
        case METHODID_SET_SEEDS:
          serviceImpl.setSeeds((chess.v1.Community.SetSeedsRequest) request,
              (io.grpc.stub.StreamObserver<chess.v1.Community.SetSeedsResponse>) responseObserver);
          break;
        case METHODID_SET_ORGANIZER:
          serviceImpl.setOrganizer((chess.v1.Community.SetOrganizerRequest) request,
              (io.grpc.stub.StreamObserver<chess.v1.Community.SetOrganizerResponse>) responseObserver);
          break;
        case METHODID_REMOVE_ORGANIZER:
          serviceImpl.removeOrganizer((chess.v1.Community.RemoveOrganizerRequest) request,
              (io.grpc.stub.StreamObserver<chess.v1.Community.RemoveOrganizerResponse>) responseObserver);
          break;
        case METHODID_SET_MATCH_RESULT:
          serviceImpl.setMatchResult((chess.v1.Community.SetMatchResultRequest) request,
              (io.grpc.stub.StreamObserver<chess.v1.Community.SetMatchResultResponse>) responseObserver);
          break;
        case METHODID_DISPUTE_MATCH:
          serviceImpl.disputeMatch((chess.v1.Community.DisputeMatchRequest) request,
              (io.grpc.stub.StreamObserver<chess.v1.Community.DisputeMatchResponse>) responseObserver);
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
          getCreateTournamentMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              chess.v1.Community.CreateTournamentRequest,
              chess.v1.Community.CreateTournamentResponse>(
                service, METHODID_CREATE_TOURNAMENT)))
        .addMethod(
          getListTournamentsMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              chess.v1.Community.ListTournamentsRequest,
              chess.v1.Community.ListTournamentsResponse>(
                service, METHODID_LIST_TOURNAMENTS)))
        .addMethod(
          getGetTournamentMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              chess.v1.Community.GetTournamentRequest,
              chess.v1.Community.GetTournamentResponse>(
                service, METHODID_GET_TOURNAMENT)))
        .addMethod(
          getJoinTournamentMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              chess.v1.Community.JoinTournamentRequest,
              chess.v1.Community.JoinTournamentResponse>(
                service, METHODID_JOIN_TOURNAMENT)))
        .addMethod(
          getWithdrawTournamentMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              chess.v1.Community.WithdrawTournamentRequest,
              chess.v1.Community.WithdrawTournamentResponse>(
                service, METHODID_WITHDRAW_TOURNAMENT)))
        .addMethod(
          getCancelTournamentMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              chess.v1.Community.CancelTournamentRequest,
              chess.v1.Community.CancelTournamentResponse>(
                service, METHODID_CANCEL_TOURNAMENT)))
        .addMethod(
          getUpdateTournamentMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              chess.v1.Community.UpdateTournamentRequest,
              chess.v1.Community.UpdateTournamentResponse>(
                service, METHODID_UPDATE_TOURNAMENT)))
        .addMethod(
          getTransitionTournamentMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              chess.v1.Community.TransitionTournamentRequest,
              chess.v1.Community.TransitionTournamentResponse>(
                service, METHODID_TRANSITION_TOURNAMENT)))
        .addMethod(
          getListParticipantsMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              chess.v1.Community.ListParticipantsRequest,
              chess.v1.Community.ListParticipantsResponse>(
                service, METHODID_LIST_PARTICIPANTS)))
        .addMethod(
          getReviewRegistrationMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              chess.v1.Community.ReviewRegistrationRequest,
              chess.v1.Community.ReviewRegistrationResponse>(
                service, METHODID_REVIEW_REGISTRATION)))
        .addMethod(
          getInviteToTournamentMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              chess.v1.Community.InviteToTournamentRequest,
              chess.v1.Community.InviteToTournamentResponse>(
                service, METHODID_INVITE_TO_TOURNAMENT)))
        .addMethod(
          getDisqualifyPlayerMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              chess.v1.Community.DisqualifyPlayerRequest,
              chess.v1.Community.DisqualifyPlayerResponse>(
                service, METHODID_DISQUALIFY_PLAYER)))
        .addMethod(
          getSetSeedsMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              chess.v1.Community.SetSeedsRequest,
              chess.v1.Community.SetSeedsResponse>(
                service, METHODID_SET_SEEDS)))
        .addMethod(
          getSetOrganizerMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              chess.v1.Community.SetOrganizerRequest,
              chess.v1.Community.SetOrganizerResponse>(
                service, METHODID_SET_ORGANIZER)))
        .addMethod(
          getRemoveOrganizerMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              chess.v1.Community.RemoveOrganizerRequest,
              chess.v1.Community.RemoveOrganizerResponse>(
                service, METHODID_REMOVE_ORGANIZER)))
        .addMethod(
          getSetMatchResultMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              chess.v1.Community.SetMatchResultRequest,
              chess.v1.Community.SetMatchResultResponse>(
                service, METHODID_SET_MATCH_RESULT)))
        .addMethod(
          getDisputeMatchMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              chess.v1.Community.DisputeMatchRequest,
              chess.v1.Community.DisputeMatchResponse>(
                service, METHODID_DISPUTE_MATCH)))
        .build();
  }

  private static abstract class TournamentServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    TournamentServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return chess.v1.Community.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("TournamentService");
    }
  }

  private static final class TournamentServiceFileDescriptorSupplier
      extends TournamentServiceBaseDescriptorSupplier {
    TournamentServiceFileDescriptorSupplier() {}
  }

  private static final class TournamentServiceMethodDescriptorSupplier
      extends TournamentServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final java.lang.String methodName;

    TournamentServiceMethodDescriptorSupplier(java.lang.String methodName) {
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
      synchronized (TournamentServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new TournamentServiceFileDescriptorSupplier())
              .addMethod(getCreateTournamentMethod())
              .addMethod(getListTournamentsMethod())
              .addMethod(getGetTournamentMethod())
              .addMethod(getJoinTournamentMethod())
              .addMethod(getWithdrawTournamentMethod())
              .addMethod(getCancelTournamentMethod())
              .addMethod(getUpdateTournamentMethod())
              .addMethod(getTransitionTournamentMethod())
              .addMethod(getListParticipantsMethod())
              .addMethod(getReviewRegistrationMethod())
              .addMethod(getInviteToTournamentMethod())
              .addMethod(getDisqualifyPlayerMethod())
              .addMethod(getSetSeedsMethod())
              .addMethod(getSetOrganizerMethod())
              .addMethod(getRemoveOrganizerMethod())
              .addMethod(getSetMatchResultMethod())
              .addMethod(getDisputeMatchMethod())
              .build();
        }
      }
    }
    return result;
  }
}
