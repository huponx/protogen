package chess.v1;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 * <pre>
 * ProfileService: kid profiles under an account, the parent PIN and graduation to an account of the child's own.
 * </pre>
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.69.1)",
    comments = "Source: chess/v1/community.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class ProfileServiceGrpc {

  private ProfileServiceGrpc() {}

  public static final java.lang.String SERVICE_NAME = "chess.v1.ProfileService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<chess.v1.Community.GetProfilesRequest,
      chess.v1.Community.GetProfilesResponse> getGetProfilesMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetProfiles",
      requestType = chess.v1.Community.GetProfilesRequest.class,
      responseType = chess.v1.Community.GetProfilesResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<chess.v1.Community.GetProfilesRequest,
      chess.v1.Community.GetProfilesResponse> getGetProfilesMethod() {
    io.grpc.MethodDescriptor<chess.v1.Community.GetProfilesRequest, chess.v1.Community.GetProfilesResponse> getGetProfilesMethod;
    if ((getGetProfilesMethod = ProfileServiceGrpc.getGetProfilesMethod) == null) {
      synchronized (ProfileServiceGrpc.class) {
        if ((getGetProfilesMethod = ProfileServiceGrpc.getGetProfilesMethod) == null) {
          ProfileServiceGrpc.getGetProfilesMethod = getGetProfilesMethod =
              io.grpc.MethodDescriptor.<chess.v1.Community.GetProfilesRequest, chess.v1.Community.GetProfilesResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetProfiles"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Community.GetProfilesRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Community.GetProfilesResponse.getDefaultInstance()))
              .setSchemaDescriptor(new ProfileServiceMethodDescriptorSupplier("GetProfiles"))
              .build();
        }
      }
    }
    return getGetProfilesMethod;
  }

  private static volatile io.grpc.MethodDescriptor<chess.v1.Community.SetParentPinRequest,
      chess.v1.Community.SetParentPinResponse> getSetParentPinMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "SetParentPin",
      requestType = chess.v1.Community.SetParentPinRequest.class,
      responseType = chess.v1.Community.SetParentPinResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<chess.v1.Community.SetParentPinRequest,
      chess.v1.Community.SetParentPinResponse> getSetParentPinMethod() {
    io.grpc.MethodDescriptor<chess.v1.Community.SetParentPinRequest, chess.v1.Community.SetParentPinResponse> getSetParentPinMethod;
    if ((getSetParentPinMethod = ProfileServiceGrpc.getSetParentPinMethod) == null) {
      synchronized (ProfileServiceGrpc.class) {
        if ((getSetParentPinMethod = ProfileServiceGrpc.getSetParentPinMethod) == null) {
          ProfileServiceGrpc.getSetParentPinMethod = getSetParentPinMethod =
              io.grpc.MethodDescriptor.<chess.v1.Community.SetParentPinRequest, chess.v1.Community.SetParentPinResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "SetParentPin"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Community.SetParentPinRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Community.SetParentPinResponse.getDefaultInstance()))
              .setSchemaDescriptor(new ProfileServiceMethodDescriptorSupplier("SetParentPin"))
              .build();
        }
      }
    }
    return getSetParentPinMethod;
  }

  private static volatile io.grpc.MethodDescriptor<chess.v1.Community.CreateProfileRequest,
      chess.v1.Community.CreateProfileResponse> getCreateProfileMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CreateProfile",
      requestType = chess.v1.Community.CreateProfileRequest.class,
      responseType = chess.v1.Community.CreateProfileResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<chess.v1.Community.CreateProfileRequest,
      chess.v1.Community.CreateProfileResponse> getCreateProfileMethod() {
    io.grpc.MethodDescriptor<chess.v1.Community.CreateProfileRequest, chess.v1.Community.CreateProfileResponse> getCreateProfileMethod;
    if ((getCreateProfileMethod = ProfileServiceGrpc.getCreateProfileMethod) == null) {
      synchronized (ProfileServiceGrpc.class) {
        if ((getCreateProfileMethod = ProfileServiceGrpc.getCreateProfileMethod) == null) {
          ProfileServiceGrpc.getCreateProfileMethod = getCreateProfileMethod =
              io.grpc.MethodDescriptor.<chess.v1.Community.CreateProfileRequest, chess.v1.Community.CreateProfileResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CreateProfile"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Community.CreateProfileRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Community.CreateProfileResponse.getDefaultInstance()))
              .setSchemaDescriptor(new ProfileServiceMethodDescriptorSupplier("CreateProfile"))
              .build();
        }
      }
    }
    return getCreateProfileMethod;
  }

  private static volatile io.grpc.MethodDescriptor<chess.v1.Community.DeleteProfileRequest,
      chess.v1.Community.DeleteProfileResponse> getDeleteProfileMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "DeleteProfile",
      requestType = chess.v1.Community.DeleteProfileRequest.class,
      responseType = chess.v1.Community.DeleteProfileResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<chess.v1.Community.DeleteProfileRequest,
      chess.v1.Community.DeleteProfileResponse> getDeleteProfileMethod() {
    io.grpc.MethodDescriptor<chess.v1.Community.DeleteProfileRequest, chess.v1.Community.DeleteProfileResponse> getDeleteProfileMethod;
    if ((getDeleteProfileMethod = ProfileServiceGrpc.getDeleteProfileMethod) == null) {
      synchronized (ProfileServiceGrpc.class) {
        if ((getDeleteProfileMethod = ProfileServiceGrpc.getDeleteProfileMethod) == null) {
          ProfileServiceGrpc.getDeleteProfileMethod = getDeleteProfileMethod =
              io.grpc.MethodDescriptor.<chess.v1.Community.DeleteProfileRequest, chess.v1.Community.DeleteProfileResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "DeleteProfile"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Community.DeleteProfileRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Community.DeleteProfileResponse.getDefaultInstance()))
              .setSchemaDescriptor(new ProfileServiceMethodDescriptorSupplier("DeleteProfile"))
              .build();
        }
      }
    }
    return getDeleteProfileMethod;
  }

  private static volatile io.grpc.MethodDescriptor<chess.v1.Community.SwitchProfileRequest,
      chess.v1.Community.SwitchProfileResponse> getSwitchProfileMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "SwitchProfile",
      requestType = chess.v1.Community.SwitchProfileRequest.class,
      responseType = chess.v1.Community.SwitchProfileResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<chess.v1.Community.SwitchProfileRequest,
      chess.v1.Community.SwitchProfileResponse> getSwitchProfileMethod() {
    io.grpc.MethodDescriptor<chess.v1.Community.SwitchProfileRequest, chess.v1.Community.SwitchProfileResponse> getSwitchProfileMethod;
    if ((getSwitchProfileMethod = ProfileServiceGrpc.getSwitchProfileMethod) == null) {
      synchronized (ProfileServiceGrpc.class) {
        if ((getSwitchProfileMethod = ProfileServiceGrpc.getSwitchProfileMethod) == null) {
          ProfileServiceGrpc.getSwitchProfileMethod = getSwitchProfileMethod =
              io.grpc.MethodDescriptor.<chess.v1.Community.SwitchProfileRequest, chess.v1.Community.SwitchProfileResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "SwitchProfile"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Community.SwitchProfileRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Community.SwitchProfileResponse.getDefaultInstance()))
              .setSchemaDescriptor(new ProfileServiceMethodDescriptorSupplier("SwitchProfile"))
              .build();
        }
      }
    }
    return getSwitchProfileMethod;
  }

  private static volatile io.grpc.MethodDescriptor<chess.v1.Community.InviteGuardianRequest,
      chess.v1.Community.InviteGuardianResponse> getInviteGuardianMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "InviteGuardian",
      requestType = chess.v1.Community.InviteGuardianRequest.class,
      responseType = chess.v1.Community.InviteGuardianResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<chess.v1.Community.InviteGuardianRequest,
      chess.v1.Community.InviteGuardianResponse> getInviteGuardianMethod() {
    io.grpc.MethodDescriptor<chess.v1.Community.InviteGuardianRequest, chess.v1.Community.InviteGuardianResponse> getInviteGuardianMethod;
    if ((getInviteGuardianMethod = ProfileServiceGrpc.getInviteGuardianMethod) == null) {
      synchronized (ProfileServiceGrpc.class) {
        if ((getInviteGuardianMethod = ProfileServiceGrpc.getInviteGuardianMethod) == null) {
          ProfileServiceGrpc.getInviteGuardianMethod = getInviteGuardianMethod =
              io.grpc.MethodDescriptor.<chess.v1.Community.InviteGuardianRequest, chess.v1.Community.InviteGuardianResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "InviteGuardian"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Community.InviteGuardianRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Community.InviteGuardianResponse.getDefaultInstance()))
              .setSchemaDescriptor(new ProfileServiceMethodDescriptorSupplier("InviteGuardian"))
              .build();
        }
      }
    }
    return getInviteGuardianMethod;
  }

  private static volatile io.grpc.MethodDescriptor<chess.v1.Community.ListProfileInvitesRequest,
      chess.v1.Community.ListProfileInvitesResponse> getListProfileInvitesMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListProfileInvites",
      requestType = chess.v1.Community.ListProfileInvitesRequest.class,
      responseType = chess.v1.Community.ListProfileInvitesResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<chess.v1.Community.ListProfileInvitesRequest,
      chess.v1.Community.ListProfileInvitesResponse> getListProfileInvitesMethod() {
    io.grpc.MethodDescriptor<chess.v1.Community.ListProfileInvitesRequest, chess.v1.Community.ListProfileInvitesResponse> getListProfileInvitesMethod;
    if ((getListProfileInvitesMethod = ProfileServiceGrpc.getListProfileInvitesMethod) == null) {
      synchronized (ProfileServiceGrpc.class) {
        if ((getListProfileInvitesMethod = ProfileServiceGrpc.getListProfileInvitesMethod) == null) {
          ProfileServiceGrpc.getListProfileInvitesMethod = getListProfileInvitesMethod =
              io.grpc.MethodDescriptor.<chess.v1.Community.ListProfileInvitesRequest, chess.v1.Community.ListProfileInvitesResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListProfileInvites"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Community.ListProfileInvitesRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Community.ListProfileInvitesResponse.getDefaultInstance()))
              .setSchemaDescriptor(new ProfileServiceMethodDescriptorSupplier("ListProfileInvites"))
              .build();
        }
      }
    }
    return getListProfileInvitesMethod;
  }

  private static volatile io.grpc.MethodDescriptor<chess.v1.Community.RespondProfileInviteRequest,
      chess.v1.Community.RespondProfileInviteResponse> getRespondProfileInviteMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "RespondProfileInvite",
      requestType = chess.v1.Community.RespondProfileInviteRequest.class,
      responseType = chess.v1.Community.RespondProfileInviteResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<chess.v1.Community.RespondProfileInviteRequest,
      chess.v1.Community.RespondProfileInviteResponse> getRespondProfileInviteMethod() {
    io.grpc.MethodDescriptor<chess.v1.Community.RespondProfileInviteRequest, chess.v1.Community.RespondProfileInviteResponse> getRespondProfileInviteMethod;
    if ((getRespondProfileInviteMethod = ProfileServiceGrpc.getRespondProfileInviteMethod) == null) {
      synchronized (ProfileServiceGrpc.class) {
        if ((getRespondProfileInviteMethod = ProfileServiceGrpc.getRespondProfileInviteMethod) == null) {
          ProfileServiceGrpc.getRespondProfileInviteMethod = getRespondProfileInviteMethod =
              io.grpc.MethodDescriptor.<chess.v1.Community.RespondProfileInviteRequest, chess.v1.Community.RespondProfileInviteResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "RespondProfileInvite"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Community.RespondProfileInviteRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Community.RespondProfileInviteResponse.getDefaultInstance()))
              .setSchemaDescriptor(new ProfileServiceMethodDescriptorSupplier("RespondProfileInvite"))
              .build();
        }
      }
    }
    return getRespondProfileInviteMethod;
  }

  private static volatile io.grpc.MethodDescriptor<chess.v1.Community.CancelProfileInviteRequest,
      chess.v1.Community.CancelProfileInviteResponse> getCancelProfileInviteMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CancelProfileInvite",
      requestType = chess.v1.Community.CancelProfileInviteRequest.class,
      responseType = chess.v1.Community.CancelProfileInviteResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<chess.v1.Community.CancelProfileInviteRequest,
      chess.v1.Community.CancelProfileInviteResponse> getCancelProfileInviteMethod() {
    io.grpc.MethodDescriptor<chess.v1.Community.CancelProfileInviteRequest, chess.v1.Community.CancelProfileInviteResponse> getCancelProfileInviteMethod;
    if ((getCancelProfileInviteMethod = ProfileServiceGrpc.getCancelProfileInviteMethod) == null) {
      synchronized (ProfileServiceGrpc.class) {
        if ((getCancelProfileInviteMethod = ProfileServiceGrpc.getCancelProfileInviteMethod) == null) {
          ProfileServiceGrpc.getCancelProfileInviteMethod = getCancelProfileInviteMethod =
              io.grpc.MethodDescriptor.<chess.v1.Community.CancelProfileInviteRequest, chess.v1.Community.CancelProfileInviteResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CancelProfileInvite"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Community.CancelProfileInviteRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Community.CancelProfileInviteResponse.getDefaultInstance()))
              .setSchemaDescriptor(new ProfileServiceMethodDescriptorSupplier("CancelProfileInvite"))
              .build();
        }
      }
    }
    return getCancelProfileInviteMethod;
  }

  private static volatile io.grpc.MethodDescriptor<chess.v1.Community.RemoveGuardianRequest,
      chess.v1.Community.RemoveGuardianResponse> getRemoveGuardianMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "RemoveGuardian",
      requestType = chess.v1.Community.RemoveGuardianRequest.class,
      responseType = chess.v1.Community.RemoveGuardianResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<chess.v1.Community.RemoveGuardianRequest,
      chess.v1.Community.RemoveGuardianResponse> getRemoveGuardianMethod() {
    io.grpc.MethodDescriptor<chess.v1.Community.RemoveGuardianRequest, chess.v1.Community.RemoveGuardianResponse> getRemoveGuardianMethod;
    if ((getRemoveGuardianMethod = ProfileServiceGrpc.getRemoveGuardianMethod) == null) {
      synchronized (ProfileServiceGrpc.class) {
        if ((getRemoveGuardianMethod = ProfileServiceGrpc.getRemoveGuardianMethod) == null) {
          ProfileServiceGrpc.getRemoveGuardianMethod = getRemoveGuardianMethod =
              io.grpc.MethodDescriptor.<chess.v1.Community.RemoveGuardianRequest, chess.v1.Community.RemoveGuardianResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "RemoveGuardian"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Community.RemoveGuardianRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Community.RemoveGuardianResponse.getDefaultInstance()))
              .setSchemaDescriptor(new ProfileServiceMethodDescriptorSupplier("RemoveGuardian"))
              .build();
        }
      }
    }
    return getRemoveGuardianMethod;
  }

  private static volatile io.grpc.MethodDescriptor<chess.v1.Community.RenameProfileRequest,
      chess.v1.Community.RenameProfileResponse> getRenameProfileMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "RenameProfile",
      requestType = chess.v1.Community.RenameProfileRequest.class,
      responseType = chess.v1.Community.RenameProfileResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<chess.v1.Community.RenameProfileRequest,
      chess.v1.Community.RenameProfileResponse> getRenameProfileMethod() {
    io.grpc.MethodDescriptor<chess.v1.Community.RenameProfileRequest, chess.v1.Community.RenameProfileResponse> getRenameProfileMethod;
    if ((getRenameProfileMethod = ProfileServiceGrpc.getRenameProfileMethod) == null) {
      synchronized (ProfileServiceGrpc.class) {
        if ((getRenameProfileMethod = ProfileServiceGrpc.getRenameProfileMethod) == null) {
          ProfileServiceGrpc.getRenameProfileMethod = getRenameProfileMethod =
              io.grpc.MethodDescriptor.<chess.v1.Community.RenameProfileRequest, chess.v1.Community.RenameProfileResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "RenameProfile"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Community.RenameProfileRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Community.RenameProfileResponse.getDefaultInstance()))
              .setSchemaDescriptor(new ProfileServiceMethodDescriptorSupplier("RenameProfile"))
              .build();
        }
      }
    }
    return getRenameProfileMethod;
  }

  private static volatile io.grpc.MethodDescriptor<chess.v1.Community.CreateGraduationCodeRequest,
      chess.v1.Community.CreateGraduationCodeResponse> getCreateGraduationCodeMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CreateGraduationCode",
      requestType = chess.v1.Community.CreateGraduationCodeRequest.class,
      responseType = chess.v1.Community.CreateGraduationCodeResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<chess.v1.Community.CreateGraduationCodeRequest,
      chess.v1.Community.CreateGraduationCodeResponse> getCreateGraduationCodeMethod() {
    io.grpc.MethodDescriptor<chess.v1.Community.CreateGraduationCodeRequest, chess.v1.Community.CreateGraduationCodeResponse> getCreateGraduationCodeMethod;
    if ((getCreateGraduationCodeMethod = ProfileServiceGrpc.getCreateGraduationCodeMethod) == null) {
      synchronized (ProfileServiceGrpc.class) {
        if ((getCreateGraduationCodeMethod = ProfileServiceGrpc.getCreateGraduationCodeMethod) == null) {
          ProfileServiceGrpc.getCreateGraduationCodeMethod = getCreateGraduationCodeMethod =
              io.grpc.MethodDescriptor.<chess.v1.Community.CreateGraduationCodeRequest, chess.v1.Community.CreateGraduationCodeResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CreateGraduationCode"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Community.CreateGraduationCodeRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Community.CreateGraduationCodeResponse.getDefaultInstance()))
              .setSchemaDescriptor(new ProfileServiceMethodDescriptorSupplier("CreateGraduationCode"))
              .build();
        }
      }
    }
    return getCreateGraduationCodeMethod;
  }

  private static volatile io.grpc.MethodDescriptor<chess.v1.Community.RedeemGraduationCodeRequest,
      chess.v1.Community.RedeemGraduationCodeResponse> getRedeemGraduationCodeMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "RedeemGraduationCode",
      requestType = chess.v1.Community.RedeemGraduationCodeRequest.class,
      responseType = chess.v1.Community.RedeemGraduationCodeResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<chess.v1.Community.RedeemGraduationCodeRequest,
      chess.v1.Community.RedeemGraduationCodeResponse> getRedeemGraduationCodeMethod() {
    io.grpc.MethodDescriptor<chess.v1.Community.RedeemGraduationCodeRequest, chess.v1.Community.RedeemGraduationCodeResponse> getRedeemGraduationCodeMethod;
    if ((getRedeemGraduationCodeMethod = ProfileServiceGrpc.getRedeemGraduationCodeMethod) == null) {
      synchronized (ProfileServiceGrpc.class) {
        if ((getRedeemGraduationCodeMethod = ProfileServiceGrpc.getRedeemGraduationCodeMethod) == null) {
          ProfileServiceGrpc.getRedeemGraduationCodeMethod = getRedeemGraduationCodeMethod =
              io.grpc.MethodDescriptor.<chess.v1.Community.RedeemGraduationCodeRequest, chess.v1.Community.RedeemGraduationCodeResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "RedeemGraduationCode"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Community.RedeemGraduationCodeRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Community.RedeemGraduationCodeResponse.getDefaultInstance()))
              .setSchemaDescriptor(new ProfileServiceMethodDescriptorSupplier("RedeemGraduationCode"))
              .build();
        }
      }
    }
    return getRedeemGraduationCodeMethod;
  }

  private static volatile io.grpc.MethodDescriptor<chess.v1.Community.CreateTransferCodeRequest,
      chess.v1.Community.CreateTransferCodeResponse> getCreateTransferCodeMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CreateTransferCode",
      requestType = chess.v1.Community.CreateTransferCodeRequest.class,
      responseType = chess.v1.Community.CreateTransferCodeResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<chess.v1.Community.CreateTransferCodeRequest,
      chess.v1.Community.CreateTransferCodeResponse> getCreateTransferCodeMethod() {
    io.grpc.MethodDescriptor<chess.v1.Community.CreateTransferCodeRequest, chess.v1.Community.CreateTransferCodeResponse> getCreateTransferCodeMethod;
    if ((getCreateTransferCodeMethod = ProfileServiceGrpc.getCreateTransferCodeMethod) == null) {
      synchronized (ProfileServiceGrpc.class) {
        if ((getCreateTransferCodeMethod = ProfileServiceGrpc.getCreateTransferCodeMethod) == null) {
          ProfileServiceGrpc.getCreateTransferCodeMethod = getCreateTransferCodeMethod =
              io.grpc.MethodDescriptor.<chess.v1.Community.CreateTransferCodeRequest, chess.v1.Community.CreateTransferCodeResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CreateTransferCode"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Community.CreateTransferCodeRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Community.CreateTransferCodeResponse.getDefaultInstance()))
              .setSchemaDescriptor(new ProfileServiceMethodDescriptorSupplier("CreateTransferCode"))
              .build();
        }
      }
    }
    return getCreateTransferCodeMethod;
  }

  private static volatile io.grpc.MethodDescriptor<chess.v1.Community.RedeemTransferCodeRequest,
      chess.v1.Community.RedeemTransferCodeResponse> getRedeemTransferCodeMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "RedeemTransferCode",
      requestType = chess.v1.Community.RedeemTransferCodeRequest.class,
      responseType = chess.v1.Community.RedeemTransferCodeResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<chess.v1.Community.RedeemTransferCodeRequest,
      chess.v1.Community.RedeemTransferCodeResponse> getRedeemTransferCodeMethod() {
    io.grpc.MethodDescriptor<chess.v1.Community.RedeemTransferCodeRequest, chess.v1.Community.RedeemTransferCodeResponse> getRedeemTransferCodeMethod;
    if ((getRedeemTransferCodeMethod = ProfileServiceGrpc.getRedeemTransferCodeMethod) == null) {
      synchronized (ProfileServiceGrpc.class) {
        if ((getRedeemTransferCodeMethod = ProfileServiceGrpc.getRedeemTransferCodeMethod) == null) {
          ProfileServiceGrpc.getRedeemTransferCodeMethod = getRedeemTransferCodeMethod =
              io.grpc.MethodDescriptor.<chess.v1.Community.RedeemTransferCodeRequest, chess.v1.Community.RedeemTransferCodeResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "RedeemTransferCode"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Community.RedeemTransferCodeRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  chess.v1.Community.RedeemTransferCodeResponse.getDefaultInstance()))
              .setSchemaDescriptor(new ProfileServiceMethodDescriptorSupplier("RedeemTransferCode"))
              .build();
        }
      }
    }
    return getRedeemTransferCodeMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static ProfileServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<ProfileServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<ProfileServiceStub>() {
        @java.lang.Override
        public ProfileServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new ProfileServiceStub(channel, callOptions);
        }
      };
    return ProfileServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static ProfileServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<ProfileServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<ProfileServiceBlockingStub>() {
        @java.lang.Override
        public ProfileServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new ProfileServiceBlockingStub(channel, callOptions);
        }
      };
    return ProfileServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static ProfileServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<ProfileServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<ProfileServiceFutureStub>() {
        @java.lang.Override
        public ProfileServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new ProfileServiceFutureStub(channel, callOptions);
        }
      };
    return ProfileServiceFutureStub.newStub(factory, channel);
  }

  /**
   * <pre>
   * ProfileService: kid profiles under an account, the parent PIN and graduation to an account of the child's own.
   * </pre>
   */
  public interface AsyncService {

    /**
     * <pre>
     * GetProfiles lists the kid profiles, which one is active (empty = the adult) and whether a PIN is set.
     * </pre>
     */
    default void getProfiles(chess.v1.Community.GetProfilesRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Community.GetProfilesResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetProfilesMethod(), responseObserver);
    }

    /**
     * <pre>
     * SetParentPin sets the PIN (4-8 digits) or changes it (old_pin required once one is set). Not allowed in kid mode.
     * </pre>
     */
    default void setParentPin(chess.v1.Community.SetParentPinRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Community.SetParentPinResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getSetParentPinMethod(), responseObserver);
    }

    /**
     * <pre>
     * CreateProfile adds a kid profile (a PIN must be set first, at most 8 profiles). Not allowed in kid mode.
     * </pre>
     */
    default void createProfile(chess.v1.Community.CreateProfileRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Community.CreateProfileResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCreateProfileMethod(), responseObserver);
    }

    /**
     * <pre>
     * DeleteProfile removes a kid profile and its progress (needs the PIN). Not allowed in kid mode.
     * </pre>
     */
    default void deleteProfile(chess.v1.Community.DeleteProfileRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Community.DeleteProfileResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDeleteProfileMethod(), responseObserver);
    }

    /**
     * <pre>
     * SwitchProfile makes a kid profile active, or the adult (profile_id empty). Leaving a kid profile needs the PIN.
     * </pre>
     */
    default void switchProfile(chess.v1.Community.SwitchProfileRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Community.SwitchProfileResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getSwitchProfileMethod(), responseObserver);
    }

    /**
     * <pre>
     * InviteGuardian asks a member of a family workspace (that the owner is in too) to look after the profile as a
     * co-guardian. The owner's PIN is required. The person must accept (ListProfileInvites, RespondProfileInvite).
     * </pre>
     */
    default void inviteGuardian(chess.v1.Community.InviteGuardianRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Community.InviteGuardianResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getInviteGuardianMethod(), responseObserver);
    }

    /**
     * <pre>
     * ListProfileInvites lists the pending invites the caller can answer and the ones they sent.
     * </pre>
     */
    default void listProfileInvites(chess.v1.Community.ListProfileInvitesRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Community.ListProfileInvitesResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListProfileInvitesMethod(), responseObserver);
    }

    /**
     * <pre>
     * RespondProfileInvite accepts (a parent PIN of the caller's own must be set) or declines an invite.
     * </pre>
     */
    default void respondProfileInvite(chess.v1.Community.RespondProfileInviteRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Community.RespondProfileInviteResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getRespondProfileInviteMethod(), responseObserver);
    }

    /**
     * <pre>
     * CancelProfileInvite withdraws a pending invite of the owner.
     * </pre>
     */
    default void cancelProfileInvite(chess.v1.Community.CancelProfileInviteRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Community.CancelProfileInviteResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCancelProfileInviteMethod(), responseObserver);
    }

    /**
     * <pre>
     * RemoveGuardian ends a share: the owner removes a guardian, or a guardian leaves (user_id "me").
     * </pre>
     */
    default void removeGuardian(chess.v1.Community.RemoveGuardianRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Community.RemoveGuardianResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getRemoveGuardianMethod(), responseObserver);
    }

    /**
     * <pre>
     * RenameProfile changes the nickname: the owner or a co-guardian.
     * </pre>
     */
    default void renameProfile(chess.v1.Community.RenameProfileRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Community.RenameProfileResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getRenameProfileMethod(), responseObserver);
    }

    /**
     * <pre>
     * CreateGraduationCode makes a one-time code (7 days) the child redeems on an account of their own. Needs the PIN.
     * </pre>
     */
    default void createGraduationCode(chess.v1.Community.CreateGraduationCodeRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Community.CreateGraduationCodeResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCreateGraduationCodeMethod(), responseObserver);
    }

    /**
     * <pre>
     * RedeemGraduationCode moves the progress of a kid profile to the caller's account. Wrong codes are rate-limited.
     * </pre>
     */
    default void redeemGraduationCode(chess.v1.Community.RedeemGraduationCodeRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Community.RedeemGraduationCodeResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getRedeemGraduationCodeMethod(), responseObserver);
    }

    /**
     * <pre>
     * CreateTransferCode makes a one-time code (72 hours) with which another adult account takes the kid profile over. Needs the PIN.
     * </pre>
     */
    default void createTransferCode(chess.v1.Community.CreateTransferCodeRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Community.CreateTransferCodeResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCreateTransferCodeMethod(), responseObserver);
    }

    /**
     * <pre>
     * RedeemTransferCode makes the caller the owner of the profile with all it learned; the previous owner loses it. The caller needs a parent PIN.
     * </pre>
     */
    default void redeemTransferCode(chess.v1.Community.RedeemTransferCodeRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Community.RedeemTransferCodeResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getRedeemTransferCodeMethod(), responseObserver);
    }
  }

  /**
   * Base class for the server implementation of the service ProfileService.
   * <pre>
   * ProfileService: kid profiles under an account, the parent PIN and graduation to an account of the child's own.
   * </pre>
   */
  public static abstract class ProfileServiceImplBase
      implements io.grpc.BindableService, AsyncService {

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return ProfileServiceGrpc.bindService(this);
    }
  }

  /**
   * A stub to allow clients to do asynchronous rpc calls to service ProfileService.
   * <pre>
   * ProfileService: kid profiles under an account, the parent PIN and graduation to an account of the child's own.
   * </pre>
   */
  public static final class ProfileServiceStub
      extends io.grpc.stub.AbstractAsyncStub<ProfileServiceStub> {
    private ProfileServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ProfileServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new ProfileServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * GetProfiles lists the kid profiles, which one is active (empty = the adult) and whether a PIN is set.
     * </pre>
     */
    public void getProfiles(chess.v1.Community.GetProfilesRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Community.GetProfilesResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetProfilesMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * SetParentPin sets the PIN (4-8 digits) or changes it (old_pin required once one is set). Not allowed in kid mode.
     * </pre>
     */
    public void setParentPin(chess.v1.Community.SetParentPinRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Community.SetParentPinResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getSetParentPinMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * CreateProfile adds a kid profile (a PIN must be set first, at most 8 profiles). Not allowed in kid mode.
     * </pre>
     */
    public void createProfile(chess.v1.Community.CreateProfileRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Community.CreateProfileResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCreateProfileMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * DeleteProfile removes a kid profile and its progress (needs the PIN). Not allowed in kid mode.
     * </pre>
     */
    public void deleteProfile(chess.v1.Community.DeleteProfileRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Community.DeleteProfileResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDeleteProfileMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * SwitchProfile makes a kid profile active, or the adult (profile_id empty). Leaving a kid profile needs the PIN.
     * </pre>
     */
    public void switchProfile(chess.v1.Community.SwitchProfileRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Community.SwitchProfileResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getSwitchProfileMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * InviteGuardian asks a member of a family workspace (that the owner is in too) to look after the profile as a
     * co-guardian. The owner's PIN is required. The person must accept (ListProfileInvites, RespondProfileInvite).
     * </pre>
     */
    public void inviteGuardian(chess.v1.Community.InviteGuardianRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Community.InviteGuardianResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getInviteGuardianMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * ListProfileInvites lists the pending invites the caller can answer and the ones they sent.
     * </pre>
     */
    public void listProfileInvites(chess.v1.Community.ListProfileInvitesRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Community.ListProfileInvitesResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListProfileInvitesMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * RespondProfileInvite accepts (a parent PIN of the caller's own must be set) or declines an invite.
     * </pre>
     */
    public void respondProfileInvite(chess.v1.Community.RespondProfileInviteRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Community.RespondProfileInviteResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getRespondProfileInviteMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * CancelProfileInvite withdraws a pending invite of the owner.
     * </pre>
     */
    public void cancelProfileInvite(chess.v1.Community.CancelProfileInviteRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Community.CancelProfileInviteResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCancelProfileInviteMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * RemoveGuardian ends a share: the owner removes a guardian, or a guardian leaves (user_id "me").
     * </pre>
     */
    public void removeGuardian(chess.v1.Community.RemoveGuardianRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Community.RemoveGuardianResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getRemoveGuardianMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * RenameProfile changes the nickname: the owner or a co-guardian.
     * </pre>
     */
    public void renameProfile(chess.v1.Community.RenameProfileRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Community.RenameProfileResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getRenameProfileMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * CreateGraduationCode makes a one-time code (7 days) the child redeems on an account of their own. Needs the PIN.
     * </pre>
     */
    public void createGraduationCode(chess.v1.Community.CreateGraduationCodeRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Community.CreateGraduationCodeResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCreateGraduationCodeMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * RedeemGraduationCode moves the progress of a kid profile to the caller's account. Wrong codes are rate-limited.
     * </pre>
     */
    public void redeemGraduationCode(chess.v1.Community.RedeemGraduationCodeRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Community.RedeemGraduationCodeResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getRedeemGraduationCodeMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * CreateTransferCode makes a one-time code (72 hours) with which another adult account takes the kid profile over. Needs the PIN.
     * </pre>
     */
    public void createTransferCode(chess.v1.Community.CreateTransferCodeRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Community.CreateTransferCodeResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCreateTransferCodeMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * RedeemTransferCode makes the caller the owner of the profile with all it learned; the previous owner loses it. The caller needs a parent PIN.
     * </pre>
     */
    public void redeemTransferCode(chess.v1.Community.RedeemTransferCodeRequest request,
        io.grpc.stub.StreamObserver<chess.v1.Community.RedeemTransferCodeResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getRedeemTransferCodeMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   * A stub to allow clients to do synchronous rpc calls to service ProfileService.
   * <pre>
   * ProfileService: kid profiles under an account, the parent PIN and graduation to an account of the child's own.
   * </pre>
   */
  public static final class ProfileServiceBlockingStub
      extends io.grpc.stub.AbstractBlockingStub<ProfileServiceBlockingStub> {
    private ProfileServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ProfileServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new ProfileServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * GetProfiles lists the kid profiles, which one is active (empty = the adult) and whether a PIN is set.
     * </pre>
     */
    public chess.v1.Community.GetProfilesResponse getProfiles(chess.v1.Community.GetProfilesRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetProfilesMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * SetParentPin sets the PIN (4-8 digits) or changes it (old_pin required once one is set). Not allowed in kid mode.
     * </pre>
     */
    public chess.v1.Community.SetParentPinResponse setParentPin(chess.v1.Community.SetParentPinRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getSetParentPinMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * CreateProfile adds a kid profile (a PIN must be set first, at most 8 profiles). Not allowed in kid mode.
     * </pre>
     */
    public chess.v1.Community.CreateProfileResponse createProfile(chess.v1.Community.CreateProfileRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCreateProfileMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * DeleteProfile removes a kid profile and its progress (needs the PIN). Not allowed in kid mode.
     * </pre>
     */
    public chess.v1.Community.DeleteProfileResponse deleteProfile(chess.v1.Community.DeleteProfileRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDeleteProfileMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * SwitchProfile makes a kid profile active, or the adult (profile_id empty). Leaving a kid profile needs the PIN.
     * </pre>
     */
    public chess.v1.Community.SwitchProfileResponse switchProfile(chess.v1.Community.SwitchProfileRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getSwitchProfileMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * InviteGuardian asks a member of a family workspace (that the owner is in too) to look after the profile as a
     * co-guardian. The owner's PIN is required. The person must accept (ListProfileInvites, RespondProfileInvite).
     * </pre>
     */
    public chess.v1.Community.InviteGuardianResponse inviteGuardian(chess.v1.Community.InviteGuardianRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getInviteGuardianMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * ListProfileInvites lists the pending invites the caller can answer and the ones they sent.
     * </pre>
     */
    public chess.v1.Community.ListProfileInvitesResponse listProfileInvites(chess.v1.Community.ListProfileInvitesRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListProfileInvitesMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * RespondProfileInvite accepts (a parent PIN of the caller's own must be set) or declines an invite.
     * </pre>
     */
    public chess.v1.Community.RespondProfileInviteResponse respondProfileInvite(chess.v1.Community.RespondProfileInviteRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getRespondProfileInviteMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * CancelProfileInvite withdraws a pending invite of the owner.
     * </pre>
     */
    public chess.v1.Community.CancelProfileInviteResponse cancelProfileInvite(chess.v1.Community.CancelProfileInviteRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCancelProfileInviteMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * RemoveGuardian ends a share: the owner removes a guardian, or a guardian leaves (user_id "me").
     * </pre>
     */
    public chess.v1.Community.RemoveGuardianResponse removeGuardian(chess.v1.Community.RemoveGuardianRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getRemoveGuardianMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * RenameProfile changes the nickname: the owner or a co-guardian.
     * </pre>
     */
    public chess.v1.Community.RenameProfileResponse renameProfile(chess.v1.Community.RenameProfileRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getRenameProfileMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * CreateGraduationCode makes a one-time code (7 days) the child redeems on an account of their own. Needs the PIN.
     * </pre>
     */
    public chess.v1.Community.CreateGraduationCodeResponse createGraduationCode(chess.v1.Community.CreateGraduationCodeRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCreateGraduationCodeMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * RedeemGraduationCode moves the progress of a kid profile to the caller's account. Wrong codes are rate-limited.
     * </pre>
     */
    public chess.v1.Community.RedeemGraduationCodeResponse redeemGraduationCode(chess.v1.Community.RedeemGraduationCodeRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getRedeemGraduationCodeMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * CreateTransferCode makes a one-time code (72 hours) with which another adult account takes the kid profile over. Needs the PIN.
     * </pre>
     */
    public chess.v1.Community.CreateTransferCodeResponse createTransferCode(chess.v1.Community.CreateTransferCodeRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCreateTransferCodeMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * RedeemTransferCode makes the caller the owner of the profile with all it learned; the previous owner loses it. The caller needs a parent PIN.
     * </pre>
     */
    public chess.v1.Community.RedeemTransferCodeResponse redeemTransferCode(chess.v1.Community.RedeemTransferCodeRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getRedeemTransferCodeMethod(), getCallOptions(), request);
    }
  }

  /**
   * A stub to allow clients to do ListenableFuture-style rpc calls to service ProfileService.
   * <pre>
   * ProfileService: kid profiles under an account, the parent PIN and graduation to an account of the child's own.
   * </pre>
   */
  public static final class ProfileServiceFutureStub
      extends io.grpc.stub.AbstractFutureStub<ProfileServiceFutureStub> {
    private ProfileServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ProfileServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new ProfileServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * GetProfiles lists the kid profiles, which one is active (empty = the adult) and whether a PIN is set.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<chess.v1.Community.GetProfilesResponse> getProfiles(
        chess.v1.Community.GetProfilesRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetProfilesMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * SetParentPin sets the PIN (4-8 digits) or changes it (old_pin required once one is set). Not allowed in kid mode.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<chess.v1.Community.SetParentPinResponse> setParentPin(
        chess.v1.Community.SetParentPinRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getSetParentPinMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * CreateProfile adds a kid profile (a PIN must be set first, at most 8 profiles). Not allowed in kid mode.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<chess.v1.Community.CreateProfileResponse> createProfile(
        chess.v1.Community.CreateProfileRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCreateProfileMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * DeleteProfile removes a kid profile and its progress (needs the PIN). Not allowed in kid mode.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<chess.v1.Community.DeleteProfileResponse> deleteProfile(
        chess.v1.Community.DeleteProfileRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getDeleteProfileMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * SwitchProfile makes a kid profile active, or the adult (profile_id empty). Leaving a kid profile needs the PIN.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<chess.v1.Community.SwitchProfileResponse> switchProfile(
        chess.v1.Community.SwitchProfileRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getSwitchProfileMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * InviteGuardian asks a member of a family workspace (that the owner is in too) to look after the profile as a
     * co-guardian. The owner's PIN is required. The person must accept (ListProfileInvites, RespondProfileInvite).
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<chess.v1.Community.InviteGuardianResponse> inviteGuardian(
        chess.v1.Community.InviteGuardianRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getInviteGuardianMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * ListProfileInvites lists the pending invites the caller can answer and the ones they sent.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<chess.v1.Community.ListProfileInvitesResponse> listProfileInvites(
        chess.v1.Community.ListProfileInvitesRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListProfileInvitesMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * RespondProfileInvite accepts (a parent PIN of the caller's own must be set) or declines an invite.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<chess.v1.Community.RespondProfileInviteResponse> respondProfileInvite(
        chess.v1.Community.RespondProfileInviteRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getRespondProfileInviteMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * CancelProfileInvite withdraws a pending invite of the owner.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<chess.v1.Community.CancelProfileInviteResponse> cancelProfileInvite(
        chess.v1.Community.CancelProfileInviteRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCancelProfileInviteMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * RemoveGuardian ends a share: the owner removes a guardian, or a guardian leaves (user_id "me").
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<chess.v1.Community.RemoveGuardianResponse> removeGuardian(
        chess.v1.Community.RemoveGuardianRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getRemoveGuardianMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * RenameProfile changes the nickname: the owner or a co-guardian.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<chess.v1.Community.RenameProfileResponse> renameProfile(
        chess.v1.Community.RenameProfileRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getRenameProfileMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * CreateGraduationCode makes a one-time code (7 days) the child redeems on an account of their own. Needs the PIN.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<chess.v1.Community.CreateGraduationCodeResponse> createGraduationCode(
        chess.v1.Community.CreateGraduationCodeRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCreateGraduationCodeMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * RedeemGraduationCode moves the progress of a kid profile to the caller's account. Wrong codes are rate-limited.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<chess.v1.Community.RedeemGraduationCodeResponse> redeemGraduationCode(
        chess.v1.Community.RedeemGraduationCodeRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getRedeemGraduationCodeMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * CreateTransferCode makes a one-time code (72 hours) with which another adult account takes the kid profile over. Needs the PIN.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<chess.v1.Community.CreateTransferCodeResponse> createTransferCode(
        chess.v1.Community.CreateTransferCodeRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCreateTransferCodeMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * RedeemTransferCode makes the caller the owner of the profile with all it learned; the previous owner loses it. The caller needs a parent PIN.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<chess.v1.Community.RedeemTransferCodeResponse> redeemTransferCode(
        chess.v1.Community.RedeemTransferCodeRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getRedeemTransferCodeMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_GET_PROFILES = 0;
  private static final int METHODID_SET_PARENT_PIN = 1;
  private static final int METHODID_CREATE_PROFILE = 2;
  private static final int METHODID_DELETE_PROFILE = 3;
  private static final int METHODID_SWITCH_PROFILE = 4;
  private static final int METHODID_INVITE_GUARDIAN = 5;
  private static final int METHODID_LIST_PROFILE_INVITES = 6;
  private static final int METHODID_RESPOND_PROFILE_INVITE = 7;
  private static final int METHODID_CANCEL_PROFILE_INVITE = 8;
  private static final int METHODID_REMOVE_GUARDIAN = 9;
  private static final int METHODID_RENAME_PROFILE = 10;
  private static final int METHODID_CREATE_GRADUATION_CODE = 11;
  private static final int METHODID_REDEEM_GRADUATION_CODE = 12;
  private static final int METHODID_CREATE_TRANSFER_CODE = 13;
  private static final int METHODID_REDEEM_TRANSFER_CODE = 14;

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
        case METHODID_GET_PROFILES:
          serviceImpl.getProfiles((chess.v1.Community.GetProfilesRequest) request,
              (io.grpc.stub.StreamObserver<chess.v1.Community.GetProfilesResponse>) responseObserver);
          break;
        case METHODID_SET_PARENT_PIN:
          serviceImpl.setParentPin((chess.v1.Community.SetParentPinRequest) request,
              (io.grpc.stub.StreamObserver<chess.v1.Community.SetParentPinResponse>) responseObserver);
          break;
        case METHODID_CREATE_PROFILE:
          serviceImpl.createProfile((chess.v1.Community.CreateProfileRequest) request,
              (io.grpc.stub.StreamObserver<chess.v1.Community.CreateProfileResponse>) responseObserver);
          break;
        case METHODID_DELETE_PROFILE:
          serviceImpl.deleteProfile((chess.v1.Community.DeleteProfileRequest) request,
              (io.grpc.stub.StreamObserver<chess.v1.Community.DeleteProfileResponse>) responseObserver);
          break;
        case METHODID_SWITCH_PROFILE:
          serviceImpl.switchProfile((chess.v1.Community.SwitchProfileRequest) request,
              (io.grpc.stub.StreamObserver<chess.v1.Community.SwitchProfileResponse>) responseObserver);
          break;
        case METHODID_INVITE_GUARDIAN:
          serviceImpl.inviteGuardian((chess.v1.Community.InviteGuardianRequest) request,
              (io.grpc.stub.StreamObserver<chess.v1.Community.InviteGuardianResponse>) responseObserver);
          break;
        case METHODID_LIST_PROFILE_INVITES:
          serviceImpl.listProfileInvites((chess.v1.Community.ListProfileInvitesRequest) request,
              (io.grpc.stub.StreamObserver<chess.v1.Community.ListProfileInvitesResponse>) responseObserver);
          break;
        case METHODID_RESPOND_PROFILE_INVITE:
          serviceImpl.respondProfileInvite((chess.v1.Community.RespondProfileInviteRequest) request,
              (io.grpc.stub.StreamObserver<chess.v1.Community.RespondProfileInviteResponse>) responseObserver);
          break;
        case METHODID_CANCEL_PROFILE_INVITE:
          serviceImpl.cancelProfileInvite((chess.v1.Community.CancelProfileInviteRequest) request,
              (io.grpc.stub.StreamObserver<chess.v1.Community.CancelProfileInviteResponse>) responseObserver);
          break;
        case METHODID_REMOVE_GUARDIAN:
          serviceImpl.removeGuardian((chess.v1.Community.RemoveGuardianRequest) request,
              (io.grpc.stub.StreamObserver<chess.v1.Community.RemoveGuardianResponse>) responseObserver);
          break;
        case METHODID_RENAME_PROFILE:
          serviceImpl.renameProfile((chess.v1.Community.RenameProfileRequest) request,
              (io.grpc.stub.StreamObserver<chess.v1.Community.RenameProfileResponse>) responseObserver);
          break;
        case METHODID_CREATE_GRADUATION_CODE:
          serviceImpl.createGraduationCode((chess.v1.Community.CreateGraduationCodeRequest) request,
              (io.grpc.stub.StreamObserver<chess.v1.Community.CreateGraduationCodeResponse>) responseObserver);
          break;
        case METHODID_REDEEM_GRADUATION_CODE:
          serviceImpl.redeemGraduationCode((chess.v1.Community.RedeemGraduationCodeRequest) request,
              (io.grpc.stub.StreamObserver<chess.v1.Community.RedeemGraduationCodeResponse>) responseObserver);
          break;
        case METHODID_CREATE_TRANSFER_CODE:
          serviceImpl.createTransferCode((chess.v1.Community.CreateTransferCodeRequest) request,
              (io.grpc.stub.StreamObserver<chess.v1.Community.CreateTransferCodeResponse>) responseObserver);
          break;
        case METHODID_REDEEM_TRANSFER_CODE:
          serviceImpl.redeemTransferCode((chess.v1.Community.RedeemTransferCodeRequest) request,
              (io.grpc.stub.StreamObserver<chess.v1.Community.RedeemTransferCodeResponse>) responseObserver);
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
          getGetProfilesMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              chess.v1.Community.GetProfilesRequest,
              chess.v1.Community.GetProfilesResponse>(
                service, METHODID_GET_PROFILES)))
        .addMethod(
          getSetParentPinMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              chess.v1.Community.SetParentPinRequest,
              chess.v1.Community.SetParentPinResponse>(
                service, METHODID_SET_PARENT_PIN)))
        .addMethod(
          getCreateProfileMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              chess.v1.Community.CreateProfileRequest,
              chess.v1.Community.CreateProfileResponse>(
                service, METHODID_CREATE_PROFILE)))
        .addMethod(
          getDeleteProfileMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              chess.v1.Community.DeleteProfileRequest,
              chess.v1.Community.DeleteProfileResponse>(
                service, METHODID_DELETE_PROFILE)))
        .addMethod(
          getSwitchProfileMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              chess.v1.Community.SwitchProfileRequest,
              chess.v1.Community.SwitchProfileResponse>(
                service, METHODID_SWITCH_PROFILE)))
        .addMethod(
          getInviteGuardianMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              chess.v1.Community.InviteGuardianRequest,
              chess.v1.Community.InviteGuardianResponse>(
                service, METHODID_INVITE_GUARDIAN)))
        .addMethod(
          getListProfileInvitesMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              chess.v1.Community.ListProfileInvitesRequest,
              chess.v1.Community.ListProfileInvitesResponse>(
                service, METHODID_LIST_PROFILE_INVITES)))
        .addMethod(
          getRespondProfileInviteMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              chess.v1.Community.RespondProfileInviteRequest,
              chess.v1.Community.RespondProfileInviteResponse>(
                service, METHODID_RESPOND_PROFILE_INVITE)))
        .addMethod(
          getCancelProfileInviteMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              chess.v1.Community.CancelProfileInviteRequest,
              chess.v1.Community.CancelProfileInviteResponse>(
                service, METHODID_CANCEL_PROFILE_INVITE)))
        .addMethod(
          getRemoveGuardianMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              chess.v1.Community.RemoveGuardianRequest,
              chess.v1.Community.RemoveGuardianResponse>(
                service, METHODID_REMOVE_GUARDIAN)))
        .addMethod(
          getRenameProfileMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              chess.v1.Community.RenameProfileRequest,
              chess.v1.Community.RenameProfileResponse>(
                service, METHODID_RENAME_PROFILE)))
        .addMethod(
          getCreateGraduationCodeMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              chess.v1.Community.CreateGraduationCodeRequest,
              chess.v1.Community.CreateGraduationCodeResponse>(
                service, METHODID_CREATE_GRADUATION_CODE)))
        .addMethod(
          getRedeemGraduationCodeMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              chess.v1.Community.RedeemGraduationCodeRequest,
              chess.v1.Community.RedeemGraduationCodeResponse>(
                service, METHODID_REDEEM_GRADUATION_CODE)))
        .addMethod(
          getCreateTransferCodeMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              chess.v1.Community.CreateTransferCodeRequest,
              chess.v1.Community.CreateTransferCodeResponse>(
                service, METHODID_CREATE_TRANSFER_CODE)))
        .addMethod(
          getRedeemTransferCodeMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              chess.v1.Community.RedeemTransferCodeRequest,
              chess.v1.Community.RedeemTransferCodeResponse>(
                service, METHODID_REDEEM_TRANSFER_CODE)))
        .build();
  }

  private static abstract class ProfileServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    ProfileServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return chess.v1.Community.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("ProfileService");
    }
  }

  private static final class ProfileServiceFileDescriptorSupplier
      extends ProfileServiceBaseDescriptorSupplier {
    ProfileServiceFileDescriptorSupplier() {}
  }

  private static final class ProfileServiceMethodDescriptorSupplier
      extends ProfileServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final java.lang.String methodName;

    ProfileServiceMethodDescriptorSupplier(java.lang.String methodName) {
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
      synchronized (ProfileServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new ProfileServiceFileDescriptorSupplier())
              .addMethod(getGetProfilesMethod())
              .addMethod(getSetParentPinMethod())
              .addMethod(getCreateProfileMethod())
              .addMethod(getDeleteProfileMethod())
              .addMethod(getSwitchProfileMethod())
              .addMethod(getInviteGuardianMethod())
              .addMethod(getListProfileInvitesMethod())
              .addMethod(getRespondProfileInviteMethod())
              .addMethod(getCancelProfileInviteMethod())
              .addMethod(getRemoveGuardianMethod())
              .addMethod(getRenameProfileMethod())
              .addMethod(getCreateGraduationCodeMethod())
              .addMethod(getRedeemGraduationCodeMethod())
              .addMethod(getCreateTransferCodeMethod())
              .addMethod(getRedeemTransferCodeMethod())
              .build();
        }
      }
    }
    return result;
  }
}
