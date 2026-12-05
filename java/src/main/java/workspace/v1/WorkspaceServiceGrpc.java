package workspace.v1;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 * <pre>
 * WorkspaceService owns workspaces (personal and family), their members and invitations. It knows nothing about
 * the apps that use a workspace (finance, bill, ...): they keep their own rows with a workspace_id and ask
 * GetMembership who may enter. The user is the subject of the token, never a field of a request.
 * </pre>
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.69.1)",
    comments = "Source: workspace/v1/workspace.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class WorkspaceServiceGrpc {

  private WorkspaceServiceGrpc() {}

  public static final java.lang.String SERVICE_NAME = "workspace.v1.WorkspaceService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<workspace.v1.WorkspaceOuterClass.ListWorkspacesRequest,
      workspace.v1.WorkspaceOuterClass.ListWorkspacesResponse> getListWorkspacesMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListWorkspaces",
      requestType = workspace.v1.WorkspaceOuterClass.ListWorkspacesRequest.class,
      responseType = workspace.v1.WorkspaceOuterClass.ListWorkspacesResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<workspace.v1.WorkspaceOuterClass.ListWorkspacesRequest,
      workspace.v1.WorkspaceOuterClass.ListWorkspacesResponse> getListWorkspacesMethod() {
    io.grpc.MethodDescriptor<workspace.v1.WorkspaceOuterClass.ListWorkspacesRequest, workspace.v1.WorkspaceOuterClass.ListWorkspacesResponse> getListWorkspacesMethod;
    if ((getListWorkspacesMethod = WorkspaceServiceGrpc.getListWorkspacesMethod) == null) {
      synchronized (WorkspaceServiceGrpc.class) {
        if ((getListWorkspacesMethod = WorkspaceServiceGrpc.getListWorkspacesMethod) == null) {
          WorkspaceServiceGrpc.getListWorkspacesMethod = getListWorkspacesMethod =
              io.grpc.MethodDescriptor.<workspace.v1.WorkspaceOuterClass.ListWorkspacesRequest, workspace.v1.WorkspaceOuterClass.ListWorkspacesResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListWorkspaces"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  workspace.v1.WorkspaceOuterClass.ListWorkspacesRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  workspace.v1.WorkspaceOuterClass.ListWorkspacesResponse.getDefaultInstance()))
              .setSchemaDescriptor(new WorkspaceServiceMethodDescriptorSupplier("ListWorkspaces"))
              .build();
        }
      }
    }
    return getListWorkspacesMethod;
  }

  private static volatile io.grpc.MethodDescriptor<workspace.v1.WorkspaceOuterClass.GetMembershipRequest,
      workspace.v1.WorkspaceOuterClass.GetMembershipResponse> getGetMembershipMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetMembership",
      requestType = workspace.v1.WorkspaceOuterClass.GetMembershipRequest.class,
      responseType = workspace.v1.WorkspaceOuterClass.GetMembershipResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<workspace.v1.WorkspaceOuterClass.GetMembershipRequest,
      workspace.v1.WorkspaceOuterClass.GetMembershipResponse> getGetMembershipMethod() {
    io.grpc.MethodDescriptor<workspace.v1.WorkspaceOuterClass.GetMembershipRequest, workspace.v1.WorkspaceOuterClass.GetMembershipResponse> getGetMembershipMethod;
    if ((getGetMembershipMethod = WorkspaceServiceGrpc.getGetMembershipMethod) == null) {
      synchronized (WorkspaceServiceGrpc.class) {
        if ((getGetMembershipMethod = WorkspaceServiceGrpc.getGetMembershipMethod) == null) {
          WorkspaceServiceGrpc.getGetMembershipMethod = getGetMembershipMethod =
              io.grpc.MethodDescriptor.<workspace.v1.WorkspaceOuterClass.GetMembershipRequest, workspace.v1.WorkspaceOuterClass.GetMembershipResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetMembership"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  workspace.v1.WorkspaceOuterClass.GetMembershipRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  workspace.v1.WorkspaceOuterClass.GetMembershipResponse.getDefaultInstance()))
              .setSchemaDescriptor(new WorkspaceServiceMethodDescriptorSupplier("GetMembership"))
              .build();
        }
      }
    }
    return getGetMembershipMethod;
  }

  private static volatile io.grpc.MethodDescriptor<workspace.v1.WorkspaceOuterClass.CreateWorkspaceRequest,
      workspace.v1.WorkspaceOuterClass.CreateWorkspaceResponse> getCreateWorkspaceMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CreateWorkspace",
      requestType = workspace.v1.WorkspaceOuterClass.CreateWorkspaceRequest.class,
      responseType = workspace.v1.WorkspaceOuterClass.CreateWorkspaceResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<workspace.v1.WorkspaceOuterClass.CreateWorkspaceRequest,
      workspace.v1.WorkspaceOuterClass.CreateWorkspaceResponse> getCreateWorkspaceMethod() {
    io.grpc.MethodDescriptor<workspace.v1.WorkspaceOuterClass.CreateWorkspaceRequest, workspace.v1.WorkspaceOuterClass.CreateWorkspaceResponse> getCreateWorkspaceMethod;
    if ((getCreateWorkspaceMethod = WorkspaceServiceGrpc.getCreateWorkspaceMethod) == null) {
      synchronized (WorkspaceServiceGrpc.class) {
        if ((getCreateWorkspaceMethod = WorkspaceServiceGrpc.getCreateWorkspaceMethod) == null) {
          WorkspaceServiceGrpc.getCreateWorkspaceMethod = getCreateWorkspaceMethod =
              io.grpc.MethodDescriptor.<workspace.v1.WorkspaceOuterClass.CreateWorkspaceRequest, workspace.v1.WorkspaceOuterClass.CreateWorkspaceResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CreateWorkspace"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  workspace.v1.WorkspaceOuterClass.CreateWorkspaceRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  workspace.v1.WorkspaceOuterClass.CreateWorkspaceResponse.getDefaultInstance()))
              .setSchemaDescriptor(new WorkspaceServiceMethodDescriptorSupplier("CreateWorkspace"))
              .build();
        }
      }
    }
    return getCreateWorkspaceMethod;
  }

  private static volatile io.grpc.MethodDescriptor<workspace.v1.WorkspaceOuterClass.UpdateWorkspaceRequest,
      workspace.v1.WorkspaceOuterClass.UpdateWorkspaceResponse> getUpdateWorkspaceMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "UpdateWorkspace",
      requestType = workspace.v1.WorkspaceOuterClass.UpdateWorkspaceRequest.class,
      responseType = workspace.v1.WorkspaceOuterClass.UpdateWorkspaceResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<workspace.v1.WorkspaceOuterClass.UpdateWorkspaceRequest,
      workspace.v1.WorkspaceOuterClass.UpdateWorkspaceResponse> getUpdateWorkspaceMethod() {
    io.grpc.MethodDescriptor<workspace.v1.WorkspaceOuterClass.UpdateWorkspaceRequest, workspace.v1.WorkspaceOuterClass.UpdateWorkspaceResponse> getUpdateWorkspaceMethod;
    if ((getUpdateWorkspaceMethod = WorkspaceServiceGrpc.getUpdateWorkspaceMethod) == null) {
      synchronized (WorkspaceServiceGrpc.class) {
        if ((getUpdateWorkspaceMethod = WorkspaceServiceGrpc.getUpdateWorkspaceMethod) == null) {
          WorkspaceServiceGrpc.getUpdateWorkspaceMethod = getUpdateWorkspaceMethod =
              io.grpc.MethodDescriptor.<workspace.v1.WorkspaceOuterClass.UpdateWorkspaceRequest, workspace.v1.WorkspaceOuterClass.UpdateWorkspaceResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UpdateWorkspace"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  workspace.v1.WorkspaceOuterClass.UpdateWorkspaceRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  workspace.v1.WorkspaceOuterClass.UpdateWorkspaceResponse.getDefaultInstance()))
              .setSchemaDescriptor(new WorkspaceServiceMethodDescriptorSupplier("UpdateWorkspace"))
              .build();
        }
      }
    }
    return getUpdateWorkspaceMethod;
  }

  private static volatile io.grpc.MethodDescriptor<workspace.v1.WorkspaceOuterClass.DeleteWorkspaceRequest,
      workspace.v1.WorkspaceOuterClass.DeleteWorkspaceResponse> getDeleteWorkspaceMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "DeleteWorkspace",
      requestType = workspace.v1.WorkspaceOuterClass.DeleteWorkspaceRequest.class,
      responseType = workspace.v1.WorkspaceOuterClass.DeleteWorkspaceResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<workspace.v1.WorkspaceOuterClass.DeleteWorkspaceRequest,
      workspace.v1.WorkspaceOuterClass.DeleteWorkspaceResponse> getDeleteWorkspaceMethod() {
    io.grpc.MethodDescriptor<workspace.v1.WorkspaceOuterClass.DeleteWorkspaceRequest, workspace.v1.WorkspaceOuterClass.DeleteWorkspaceResponse> getDeleteWorkspaceMethod;
    if ((getDeleteWorkspaceMethod = WorkspaceServiceGrpc.getDeleteWorkspaceMethod) == null) {
      synchronized (WorkspaceServiceGrpc.class) {
        if ((getDeleteWorkspaceMethod = WorkspaceServiceGrpc.getDeleteWorkspaceMethod) == null) {
          WorkspaceServiceGrpc.getDeleteWorkspaceMethod = getDeleteWorkspaceMethod =
              io.grpc.MethodDescriptor.<workspace.v1.WorkspaceOuterClass.DeleteWorkspaceRequest, workspace.v1.WorkspaceOuterClass.DeleteWorkspaceResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "DeleteWorkspace"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  workspace.v1.WorkspaceOuterClass.DeleteWorkspaceRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  workspace.v1.WorkspaceOuterClass.DeleteWorkspaceResponse.getDefaultInstance()))
              .setSchemaDescriptor(new WorkspaceServiceMethodDescriptorSupplier("DeleteWorkspace"))
              .build();
        }
      }
    }
    return getDeleteWorkspaceMethod;
  }

  private static volatile io.grpc.MethodDescriptor<workspace.v1.WorkspaceOuterClass.ResetWorkspaceRequest,
      workspace.v1.WorkspaceOuterClass.ResetWorkspaceResponse> getResetWorkspaceMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ResetWorkspace",
      requestType = workspace.v1.WorkspaceOuterClass.ResetWorkspaceRequest.class,
      responseType = workspace.v1.WorkspaceOuterClass.ResetWorkspaceResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<workspace.v1.WorkspaceOuterClass.ResetWorkspaceRequest,
      workspace.v1.WorkspaceOuterClass.ResetWorkspaceResponse> getResetWorkspaceMethod() {
    io.grpc.MethodDescriptor<workspace.v1.WorkspaceOuterClass.ResetWorkspaceRequest, workspace.v1.WorkspaceOuterClass.ResetWorkspaceResponse> getResetWorkspaceMethod;
    if ((getResetWorkspaceMethod = WorkspaceServiceGrpc.getResetWorkspaceMethod) == null) {
      synchronized (WorkspaceServiceGrpc.class) {
        if ((getResetWorkspaceMethod = WorkspaceServiceGrpc.getResetWorkspaceMethod) == null) {
          WorkspaceServiceGrpc.getResetWorkspaceMethod = getResetWorkspaceMethod =
              io.grpc.MethodDescriptor.<workspace.v1.WorkspaceOuterClass.ResetWorkspaceRequest, workspace.v1.WorkspaceOuterClass.ResetWorkspaceResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ResetWorkspace"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  workspace.v1.WorkspaceOuterClass.ResetWorkspaceRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  workspace.v1.WorkspaceOuterClass.ResetWorkspaceResponse.getDefaultInstance()))
              .setSchemaDescriptor(new WorkspaceServiceMethodDescriptorSupplier("ResetWorkspace"))
              .build();
        }
      }
    }
    return getResetWorkspaceMethod;
  }

  private static volatile io.grpc.MethodDescriptor<workspace.v1.WorkspaceOuterClass.ListMembersRequest,
      workspace.v1.WorkspaceOuterClass.ListMembersResponse> getListMembersMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListMembers",
      requestType = workspace.v1.WorkspaceOuterClass.ListMembersRequest.class,
      responseType = workspace.v1.WorkspaceOuterClass.ListMembersResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<workspace.v1.WorkspaceOuterClass.ListMembersRequest,
      workspace.v1.WorkspaceOuterClass.ListMembersResponse> getListMembersMethod() {
    io.grpc.MethodDescriptor<workspace.v1.WorkspaceOuterClass.ListMembersRequest, workspace.v1.WorkspaceOuterClass.ListMembersResponse> getListMembersMethod;
    if ((getListMembersMethod = WorkspaceServiceGrpc.getListMembersMethod) == null) {
      synchronized (WorkspaceServiceGrpc.class) {
        if ((getListMembersMethod = WorkspaceServiceGrpc.getListMembersMethod) == null) {
          WorkspaceServiceGrpc.getListMembersMethod = getListMembersMethod =
              io.grpc.MethodDescriptor.<workspace.v1.WorkspaceOuterClass.ListMembersRequest, workspace.v1.WorkspaceOuterClass.ListMembersResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListMembers"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  workspace.v1.WorkspaceOuterClass.ListMembersRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  workspace.v1.WorkspaceOuterClass.ListMembersResponse.getDefaultInstance()))
              .setSchemaDescriptor(new WorkspaceServiceMethodDescriptorSupplier("ListMembers"))
              .build();
        }
      }
    }
    return getListMembersMethod;
  }

  private static volatile io.grpc.MethodDescriptor<workspace.v1.WorkspaceOuterClass.UpdateMemberRoleRequest,
      workspace.v1.WorkspaceOuterClass.UpdateMemberRoleResponse> getUpdateMemberRoleMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "UpdateMemberRole",
      requestType = workspace.v1.WorkspaceOuterClass.UpdateMemberRoleRequest.class,
      responseType = workspace.v1.WorkspaceOuterClass.UpdateMemberRoleResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<workspace.v1.WorkspaceOuterClass.UpdateMemberRoleRequest,
      workspace.v1.WorkspaceOuterClass.UpdateMemberRoleResponse> getUpdateMemberRoleMethod() {
    io.grpc.MethodDescriptor<workspace.v1.WorkspaceOuterClass.UpdateMemberRoleRequest, workspace.v1.WorkspaceOuterClass.UpdateMemberRoleResponse> getUpdateMemberRoleMethod;
    if ((getUpdateMemberRoleMethod = WorkspaceServiceGrpc.getUpdateMemberRoleMethod) == null) {
      synchronized (WorkspaceServiceGrpc.class) {
        if ((getUpdateMemberRoleMethod = WorkspaceServiceGrpc.getUpdateMemberRoleMethod) == null) {
          WorkspaceServiceGrpc.getUpdateMemberRoleMethod = getUpdateMemberRoleMethod =
              io.grpc.MethodDescriptor.<workspace.v1.WorkspaceOuterClass.UpdateMemberRoleRequest, workspace.v1.WorkspaceOuterClass.UpdateMemberRoleResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UpdateMemberRole"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  workspace.v1.WorkspaceOuterClass.UpdateMemberRoleRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  workspace.v1.WorkspaceOuterClass.UpdateMemberRoleResponse.getDefaultInstance()))
              .setSchemaDescriptor(new WorkspaceServiceMethodDescriptorSupplier("UpdateMemberRole"))
              .build();
        }
      }
    }
    return getUpdateMemberRoleMethod;
  }

  private static volatile io.grpc.MethodDescriptor<workspace.v1.WorkspaceOuterClass.TransferOwnershipRequest,
      workspace.v1.WorkspaceOuterClass.TransferOwnershipResponse> getTransferOwnershipMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "TransferOwnership",
      requestType = workspace.v1.WorkspaceOuterClass.TransferOwnershipRequest.class,
      responseType = workspace.v1.WorkspaceOuterClass.TransferOwnershipResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<workspace.v1.WorkspaceOuterClass.TransferOwnershipRequest,
      workspace.v1.WorkspaceOuterClass.TransferOwnershipResponse> getTransferOwnershipMethod() {
    io.grpc.MethodDescriptor<workspace.v1.WorkspaceOuterClass.TransferOwnershipRequest, workspace.v1.WorkspaceOuterClass.TransferOwnershipResponse> getTransferOwnershipMethod;
    if ((getTransferOwnershipMethod = WorkspaceServiceGrpc.getTransferOwnershipMethod) == null) {
      synchronized (WorkspaceServiceGrpc.class) {
        if ((getTransferOwnershipMethod = WorkspaceServiceGrpc.getTransferOwnershipMethod) == null) {
          WorkspaceServiceGrpc.getTransferOwnershipMethod = getTransferOwnershipMethod =
              io.grpc.MethodDescriptor.<workspace.v1.WorkspaceOuterClass.TransferOwnershipRequest, workspace.v1.WorkspaceOuterClass.TransferOwnershipResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "TransferOwnership"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  workspace.v1.WorkspaceOuterClass.TransferOwnershipRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  workspace.v1.WorkspaceOuterClass.TransferOwnershipResponse.getDefaultInstance()))
              .setSchemaDescriptor(new WorkspaceServiceMethodDescriptorSupplier("TransferOwnership"))
              .build();
        }
      }
    }
    return getTransferOwnershipMethod;
  }

  private static volatile io.grpc.MethodDescriptor<workspace.v1.WorkspaceOuterClass.RemoveMemberRequest,
      workspace.v1.WorkspaceOuterClass.RemoveMemberResponse> getRemoveMemberMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "RemoveMember",
      requestType = workspace.v1.WorkspaceOuterClass.RemoveMemberRequest.class,
      responseType = workspace.v1.WorkspaceOuterClass.RemoveMemberResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<workspace.v1.WorkspaceOuterClass.RemoveMemberRequest,
      workspace.v1.WorkspaceOuterClass.RemoveMemberResponse> getRemoveMemberMethod() {
    io.grpc.MethodDescriptor<workspace.v1.WorkspaceOuterClass.RemoveMemberRequest, workspace.v1.WorkspaceOuterClass.RemoveMemberResponse> getRemoveMemberMethod;
    if ((getRemoveMemberMethod = WorkspaceServiceGrpc.getRemoveMemberMethod) == null) {
      synchronized (WorkspaceServiceGrpc.class) {
        if ((getRemoveMemberMethod = WorkspaceServiceGrpc.getRemoveMemberMethod) == null) {
          WorkspaceServiceGrpc.getRemoveMemberMethod = getRemoveMemberMethod =
              io.grpc.MethodDescriptor.<workspace.v1.WorkspaceOuterClass.RemoveMemberRequest, workspace.v1.WorkspaceOuterClass.RemoveMemberResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "RemoveMember"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  workspace.v1.WorkspaceOuterClass.RemoveMemberRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  workspace.v1.WorkspaceOuterClass.RemoveMemberResponse.getDefaultInstance()))
              .setSchemaDescriptor(new WorkspaceServiceMethodDescriptorSupplier("RemoveMember"))
              .build();
        }
      }
    }
    return getRemoveMemberMethod;
  }

  private static volatile io.grpc.MethodDescriptor<workspace.v1.WorkspaceOuterClass.LeaveWorkspaceRequest,
      workspace.v1.WorkspaceOuterClass.LeaveWorkspaceResponse> getLeaveWorkspaceMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "LeaveWorkspace",
      requestType = workspace.v1.WorkspaceOuterClass.LeaveWorkspaceRequest.class,
      responseType = workspace.v1.WorkspaceOuterClass.LeaveWorkspaceResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<workspace.v1.WorkspaceOuterClass.LeaveWorkspaceRequest,
      workspace.v1.WorkspaceOuterClass.LeaveWorkspaceResponse> getLeaveWorkspaceMethod() {
    io.grpc.MethodDescriptor<workspace.v1.WorkspaceOuterClass.LeaveWorkspaceRequest, workspace.v1.WorkspaceOuterClass.LeaveWorkspaceResponse> getLeaveWorkspaceMethod;
    if ((getLeaveWorkspaceMethod = WorkspaceServiceGrpc.getLeaveWorkspaceMethod) == null) {
      synchronized (WorkspaceServiceGrpc.class) {
        if ((getLeaveWorkspaceMethod = WorkspaceServiceGrpc.getLeaveWorkspaceMethod) == null) {
          WorkspaceServiceGrpc.getLeaveWorkspaceMethod = getLeaveWorkspaceMethod =
              io.grpc.MethodDescriptor.<workspace.v1.WorkspaceOuterClass.LeaveWorkspaceRequest, workspace.v1.WorkspaceOuterClass.LeaveWorkspaceResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "LeaveWorkspace"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  workspace.v1.WorkspaceOuterClass.LeaveWorkspaceRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  workspace.v1.WorkspaceOuterClass.LeaveWorkspaceResponse.getDefaultInstance()))
              .setSchemaDescriptor(new WorkspaceServiceMethodDescriptorSupplier("LeaveWorkspace"))
              .build();
        }
      }
    }
    return getLeaveWorkspaceMethod;
  }

  private static volatile io.grpc.MethodDescriptor<workspace.v1.WorkspaceOuterClass.CreateInviteRequest,
      workspace.v1.WorkspaceOuterClass.CreateInviteResponse> getCreateInviteMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CreateInvite",
      requestType = workspace.v1.WorkspaceOuterClass.CreateInviteRequest.class,
      responseType = workspace.v1.WorkspaceOuterClass.CreateInviteResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<workspace.v1.WorkspaceOuterClass.CreateInviteRequest,
      workspace.v1.WorkspaceOuterClass.CreateInviteResponse> getCreateInviteMethod() {
    io.grpc.MethodDescriptor<workspace.v1.WorkspaceOuterClass.CreateInviteRequest, workspace.v1.WorkspaceOuterClass.CreateInviteResponse> getCreateInviteMethod;
    if ((getCreateInviteMethod = WorkspaceServiceGrpc.getCreateInviteMethod) == null) {
      synchronized (WorkspaceServiceGrpc.class) {
        if ((getCreateInviteMethod = WorkspaceServiceGrpc.getCreateInviteMethod) == null) {
          WorkspaceServiceGrpc.getCreateInviteMethod = getCreateInviteMethod =
              io.grpc.MethodDescriptor.<workspace.v1.WorkspaceOuterClass.CreateInviteRequest, workspace.v1.WorkspaceOuterClass.CreateInviteResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CreateInvite"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  workspace.v1.WorkspaceOuterClass.CreateInviteRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  workspace.v1.WorkspaceOuterClass.CreateInviteResponse.getDefaultInstance()))
              .setSchemaDescriptor(new WorkspaceServiceMethodDescriptorSupplier("CreateInvite"))
              .build();
        }
      }
    }
    return getCreateInviteMethod;
  }

  private static volatile io.grpc.MethodDescriptor<workspace.v1.WorkspaceOuterClass.ListInvitesRequest,
      workspace.v1.WorkspaceOuterClass.ListInvitesResponse> getListInvitesMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListInvites",
      requestType = workspace.v1.WorkspaceOuterClass.ListInvitesRequest.class,
      responseType = workspace.v1.WorkspaceOuterClass.ListInvitesResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<workspace.v1.WorkspaceOuterClass.ListInvitesRequest,
      workspace.v1.WorkspaceOuterClass.ListInvitesResponse> getListInvitesMethod() {
    io.grpc.MethodDescriptor<workspace.v1.WorkspaceOuterClass.ListInvitesRequest, workspace.v1.WorkspaceOuterClass.ListInvitesResponse> getListInvitesMethod;
    if ((getListInvitesMethod = WorkspaceServiceGrpc.getListInvitesMethod) == null) {
      synchronized (WorkspaceServiceGrpc.class) {
        if ((getListInvitesMethod = WorkspaceServiceGrpc.getListInvitesMethod) == null) {
          WorkspaceServiceGrpc.getListInvitesMethod = getListInvitesMethod =
              io.grpc.MethodDescriptor.<workspace.v1.WorkspaceOuterClass.ListInvitesRequest, workspace.v1.WorkspaceOuterClass.ListInvitesResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListInvites"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  workspace.v1.WorkspaceOuterClass.ListInvitesRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  workspace.v1.WorkspaceOuterClass.ListInvitesResponse.getDefaultInstance()))
              .setSchemaDescriptor(new WorkspaceServiceMethodDescriptorSupplier("ListInvites"))
              .build();
        }
      }
    }
    return getListInvitesMethod;
  }

  private static volatile io.grpc.MethodDescriptor<workspace.v1.WorkspaceOuterClass.RevokeInviteRequest,
      workspace.v1.WorkspaceOuterClass.RevokeInviteResponse> getRevokeInviteMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "RevokeInvite",
      requestType = workspace.v1.WorkspaceOuterClass.RevokeInviteRequest.class,
      responseType = workspace.v1.WorkspaceOuterClass.RevokeInviteResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<workspace.v1.WorkspaceOuterClass.RevokeInviteRequest,
      workspace.v1.WorkspaceOuterClass.RevokeInviteResponse> getRevokeInviteMethod() {
    io.grpc.MethodDescriptor<workspace.v1.WorkspaceOuterClass.RevokeInviteRequest, workspace.v1.WorkspaceOuterClass.RevokeInviteResponse> getRevokeInviteMethod;
    if ((getRevokeInviteMethod = WorkspaceServiceGrpc.getRevokeInviteMethod) == null) {
      synchronized (WorkspaceServiceGrpc.class) {
        if ((getRevokeInviteMethod = WorkspaceServiceGrpc.getRevokeInviteMethod) == null) {
          WorkspaceServiceGrpc.getRevokeInviteMethod = getRevokeInviteMethod =
              io.grpc.MethodDescriptor.<workspace.v1.WorkspaceOuterClass.RevokeInviteRequest, workspace.v1.WorkspaceOuterClass.RevokeInviteResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "RevokeInvite"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  workspace.v1.WorkspaceOuterClass.RevokeInviteRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  workspace.v1.WorkspaceOuterClass.RevokeInviteResponse.getDefaultInstance()))
              .setSchemaDescriptor(new WorkspaceServiceMethodDescriptorSupplier("RevokeInvite"))
              .build();
        }
      }
    }
    return getRevokeInviteMethod;
  }

  private static volatile io.grpc.MethodDescriptor<workspace.v1.WorkspaceOuterClass.ResendInviteRequest,
      workspace.v1.WorkspaceOuterClass.ResendInviteResponse> getResendInviteMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ResendInvite",
      requestType = workspace.v1.WorkspaceOuterClass.ResendInviteRequest.class,
      responseType = workspace.v1.WorkspaceOuterClass.ResendInviteResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<workspace.v1.WorkspaceOuterClass.ResendInviteRequest,
      workspace.v1.WorkspaceOuterClass.ResendInviteResponse> getResendInviteMethod() {
    io.grpc.MethodDescriptor<workspace.v1.WorkspaceOuterClass.ResendInviteRequest, workspace.v1.WorkspaceOuterClass.ResendInviteResponse> getResendInviteMethod;
    if ((getResendInviteMethod = WorkspaceServiceGrpc.getResendInviteMethod) == null) {
      synchronized (WorkspaceServiceGrpc.class) {
        if ((getResendInviteMethod = WorkspaceServiceGrpc.getResendInviteMethod) == null) {
          WorkspaceServiceGrpc.getResendInviteMethod = getResendInviteMethod =
              io.grpc.MethodDescriptor.<workspace.v1.WorkspaceOuterClass.ResendInviteRequest, workspace.v1.WorkspaceOuterClass.ResendInviteResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ResendInvite"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  workspace.v1.WorkspaceOuterClass.ResendInviteRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  workspace.v1.WorkspaceOuterClass.ResendInviteResponse.getDefaultInstance()))
              .setSchemaDescriptor(new WorkspaceServiceMethodDescriptorSupplier("ResendInvite"))
              .build();
        }
      }
    }
    return getResendInviteMethod;
  }

  private static volatile io.grpc.MethodDescriptor<workspace.v1.WorkspaceOuterClass.AcceptInviteRequest,
      workspace.v1.WorkspaceOuterClass.AcceptInviteResponse> getAcceptInviteMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "AcceptInvite",
      requestType = workspace.v1.WorkspaceOuterClass.AcceptInviteRequest.class,
      responseType = workspace.v1.WorkspaceOuterClass.AcceptInviteResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<workspace.v1.WorkspaceOuterClass.AcceptInviteRequest,
      workspace.v1.WorkspaceOuterClass.AcceptInviteResponse> getAcceptInviteMethod() {
    io.grpc.MethodDescriptor<workspace.v1.WorkspaceOuterClass.AcceptInviteRequest, workspace.v1.WorkspaceOuterClass.AcceptInviteResponse> getAcceptInviteMethod;
    if ((getAcceptInviteMethod = WorkspaceServiceGrpc.getAcceptInviteMethod) == null) {
      synchronized (WorkspaceServiceGrpc.class) {
        if ((getAcceptInviteMethod = WorkspaceServiceGrpc.getAcceptInviteMethod) == null) {
          WorkspaceServiceGrpc.getAcceptInviteMethod = getAcceptInviteMethod =
              io.grpc.MethodDescriptor.<workspace.v1.WorkspaceOuterClass.AcceptInviteRequest, workspace.v1.WorkspaceOuterClass.AcceptInviteResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "AcceptInvite"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  workspace.v1.WorkspaceOuterClass.AcceptInviteRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  workspace.v1.WorkspaceOuterClass.AcceptInviteResponse.getDefaultInstance()))
              .setSchemaDescriptor(new WorkspaceServiceMethodDescriptorSupplier("AcceptInvite"))
              .build();
        }
      }
    }
    return getAcceptInviteMethod;
  }

  private static volatile io.grpc.MethodDescriptor<workspace.v1.WorkspaceOuterClass.GetWorkspaceLimitsRequest,
      workspace.v1.WorkspaceOuterClass.GetWorkspaceLimitsResponse> getGetWorkspaceLimitsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetWorkspaceLimits",
      requestType = workspace.v1.WorkspaceOuterClass.GetWorkspaceLimitsRequest.class,
      responseType = workspace.v1.WorkspaceOuterClass.GetWorkspaceLimitsResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<workspace.v1.WorkspaceOuterClass.GetWorkspaceLimitsRequest,
      workspace.v1.WorkspaceOuterClass.GetWorkspaceLimitsResponse> getGetWorkspaceLimitsMethod() {
    io.grpc.MethodDescriptor<workspace.v1.WorkspaceOuterClass.GetWorkspaceLimitsRequest, workspace.v1.WorkspaceOuterClass.GetWorkspaceLimitsResponse> getGetWorkspaceLimitsMethod;
    if ((getGetWorkspaceLimitsMethod = WorkspaceServiceGrpc.getGetWorkspaceLimitsMethod) == null) {
      synchronized (WorkspaceServiceGrpc.class) {
        if ((getGetWorkspaceLimitsMethod = WorkspaceServiceGrpc.getGetWorkspaceLimitsMethod) == null) {
          WorkspaceServiceGrpc.getGetWorkspaceLimitsMethod = getGetWorkspaceLimitsMethod =
              io.grpc.MethodDescriptor.<workspace.v1.WorkspaceOuterClass.GetWorkspaceLimitsRequest, workspace.v1.WorkspaceOuterClass.GetWorkspaceLimitsResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetWorkspaceLimits"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  workspace.v1.WorkspaceOuterClass.GetWorkspaceLimitsRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  workspace.v1.WorkspaceOuterClass.GetWorkspaceLimitsResponse.getDefaultInstance()))
              .setSchemaDescriptor(new WorkspaceServiceMethodDescriptorSupplier("GetWorkspaceLimits"))
              .build();
        }
      }
    }
    return getGetWorkspaceLimitsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<workspace.v1.WorkspaceOuterClass.SetWorkspaceLimitsRequest,
      workspace.v1.WorkspaceOuterClass.SetWorkspaceLimitsResponse> getSetWorkspaceLimitsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "SetWorkspaceLimits",
      requestType = workspace.v1.WorkspaceOuterClass.SetWorkspaceLimitsRequest.class,
      responseType = workspace.v1.WorkspaceOuterClass.SetWorkspaceLimitsResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<workspace.v1.WorkspaceOuterClass.SetWorkspaceLimitsRequest,
      workspace.v1.WorkspaceOuterClass.SetWorkspaceLimitsResponse> getSetWorkspaceLimitsMethod() {
    io.grpc.MethodDescriptor<workspace.v1.WorkspaceOuterClass.SetWorkspaceLimitsRequest, workspace.v1.WorkspaceOuterClass.SetWorkspaceLimitsResponse> getSetWorkspaceLimitsMethod;
    if ((getSetWorkspaceLimitsMethod = WorkspaceServiceGrpc.getSetWorkspaceLimitsMethod) == null) {
      synchronized (WorkspaceServiceGrpc.class) {
        if ((getSetWorkspaceLimitsMethod = WorkspaceServiceGrpc.getSetWorkspaceLimitsMethod) == null) {
          WorkspaceServiceGrpc.getSetWorkspaceLimitsMethod = getSetWorkspaceLimitsMethod =
              io.grpc.MethodDescriptor.<workspace.v1.WorkspaceOuterClass.SetWorkspaceLimitsRequest, workspace.v1.WorkspaceOuterClass.SetWorkspaceLimitsResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "SetWorkspaceLimits"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  workspace.v1.WorkspaceOuterClass.SetWorkspaceLimitsRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  workspace.v1.WorkspaceOuterClass.SetWorkspaceLimitsResponse.getDefaultInstance()))
              .setSchemaDescriptor(new WorkspaceServiceMethodDescriptorSupplier("SetWorkspaceLimits"))
              .build();
        }
      }
    }
    return getSetWorkspaceLimitsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<workspace.v1.WorkspaceOuterClass.ListUserLimitsRequest,
      workspace.v1.WorkspaceOuterClass.ListUserLimitsResponse> getListUserLimitsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListUserLimits",
      requestType = workspace.v1.WorkspaceOuterClass.ListUserLimitsRequest.class,
      responseType = workspace.v1.WorkspaceOuterClass.ListUserLimitsResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<workspace.v1.WorkspaceOuterClass.ListUserLimitsRequest,
      workspace.v1.WorkspaceOuterClass.ListUserLimitsResponse> getListUserLimitsMethod() {
    io.grpc.MethodDescriptor<workspace.v1.WorkspaceOuterClass.ListUserLimitsRequest, workspace.v1.WorkspaceOuterClass.ListUserLimitsResponse> getListUserLimitsMethod;
    if ((getListUserLimitsMethod = WorkspaceServiceGrpc.getListUserLimitsMethod) == null) {
      synchronized (WorkspaceServiceGrpc.class) {
        if ((getListUserLimitsMethod = WorkspaceServiceGrpc.getListUserLimitsMethod) == null) {
          WorkspaceServiceGrpc.getListUserLimitsMethod = getListUserLimitsMethod =
              io.grpc.MethodDescriptor.<workspace.v1.WorkspaceOuterClass.ListUserLimitsRequest, workspace.v1.WorkspaceOuterClass.ListUserLimitsResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListUserLimits"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  workspace.v1.WorkspaceOuterClass.ListUserLimitsRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  workspace.v1.WorkspaceOuterClass.ListUserLimitsResponse.getDefaultInstance()))
              .setSchemaDescriptor(new WorkspaceServiceMethodDescriptorSupplier("ListUserLimits"))
              .build();
        }
      }
    }
    return getListUserLimitsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<workspace.v1.WorkspaceOuterClass.GetUserLimitRequest,
      workspace.v1.WorkspaceOuterClass.GetUserLimitResponse> getGetUserLimitMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetUserLimit",
      requestType = workspace.v1.WorkspaceOuterClass.GetUserLimitRequest.class,
      responseType = workspace.v1.WorkspaceOuterClass.GetUserLimitResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<workspace.v1.WorkspaceOuterClass.GetUserLimitRequest,
      workspace.v1.WorkspaceOuterClass.GetUserLimitResponse> getGetUserLimitMethod() {
    io.grpc.MethodDescriptor<workspace.v1.WorkspaceOuterClass.GetUserLimitRequest, workspace.v1.WorkspaceOuterClass.GetUserLimitResponse> getGetUserLimitMethod;
    if ((getGetUserLimitMethod = WorkspaceServiceGrpc.getGetUserLimitMethod) == null) {
      synchronized (WorkspaceServiceGrpc.class) {
        if ((getGetUserLimitMethod = WorkspaceServiceGrpc.getGetUserLimitMethod) == null) {
          WorkspaceServiceGrpc.getGetUserLimitMethod = getGetUserLimitMethod =
              io.grpc.MethodDescriptor.<workspace.v1.WorkspaceOuterClass.GetUserLimitRequest, workspace.v1.WorkspaceOuterClass.GetUserLimitResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetUserLimit"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  workspace.v1.WorkspaceOuterClass.GetUserLimitRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  workspace.v1.WorkspaceOuterClass.GetUserLimitResponse.getDefaultInstance()))
              .setSchemaDescriptor(new WorkspaceServiceMethodDescriptorSupplier("GetUserLimit"))
              .build();
        }
      }
    }
    return getGetUserLimitMethod;
  }

  private static volatile io.grpc.MethodDescriptor<workspace.v1.WorkspaceOuterClass.SetUserLimitRequest,
      workspace.v1.WorkspaceOuterClass.SetUserLimitResponse> getSetUserLimitMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "SetUserLimit",
      requestType = workspace.v1.WorkspaceOuterClass.SetUserLimitRequest.class,
      responseType = workspace.v1.WorkspaceOuterClass.SetUserLimitResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<workspace.v1.WorkspaceOuterClass.SetUserLimitRequest,
      workspace.v1.WorkspaceOuterClass.SetUserLimitResponse> getSetUserLimitMethod() {
    io.grpc.MethodDescriptor<workspace.v1.WorkspaceOuterClass.SetUserLimitRequest, workspace.v1.WorkspaceOuterClass.SetUserLimitResponse> getSetUserLimitMethod;
    if ((getSetUserLimitMethod = WorkspaceServiceGrpc.getSetUserLimitMethod) == null) {
      synchronized (WorkspaceServiceGrpc.class) {
        if ((getSetUserLimitMethod = WorkspaceServiceGrpc.getSetUserLimitMethod) == null) {
          WorkspaceServiceGrpc.getSetUserLimitMethod = getSetUserLimitMethod =
              io.grpc.MethodDescriptor.<workspace.v1.WorkspaceOuterClass.SetUserLimitRequest, workspace.v1.WorkspaceOuterClass.SetUserLimitResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "SetUserLimit"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  workspace.v1.WorkspaceOuterClass.SetUserLimitRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  workspace.v1.WorkspaceOuterClass.SetUserLimitResponse.getDefaultInstance()))
              .setSchemaDescriptor(new WorkspaceServiceMethodDescriptorSupplier("SetUserLimit"))
              .build();
        }
      }
    }
    return getSetUserLimitMethod;
  }

  private static volatile io.grpc.MethodDescriptor<workspace.v1.WorkspaceOuterClass.GetWorkspaceInfoRequest,
      workspace.v1.WorkspaceOuterClass.GetWorkspaceInfoResponse> getGetWorkspaceInfoMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetWorkspaceInfo",
      requestType = workspace.v1.WorkspaceOuterClass.GetWorkspaceInfoRequest.class,
      responseType = workspace.v1.WorkspaceOuterClass.GetWorkspaceInfoResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<workspace.v1.WorkspaceOuterClass.GetWorkspaceInfoRequest,
      workspace.v1.WorkspaceOuterClass.GetWorkspaceInfoResponse> getGetWorkspaceInfoMethod() {
    io.grpc.MethodDescriptor<workspace.v1.WorkspaceOuterClass.GetWorkspaceInfoRequest, workspace.v1.WorkspaceOuterClass.GetWorkspaceInfoResponse> getGetWorkspaceInfoMethod;
    if ((getGetWorkspaceInfoMethod = WorkspaceServiceGrpc.getGetWorkspaceInfoMethod) == null) {
      synchronized (WorkspaceServiceGrpc.class) {
        if ((getGetWorkspaceInfoMethod = WorkspaceServiceGrpc.getGetWorkspaceInfoMethod) == null) {
          WorkspaceServiceGrpc.getGetWorkspaceInfoMethod = getGetWorkspaceInfoMethod =
              io.grpc.MethodDescriptor.<workspace.v1.WorkspaceOuterClass.GetWorkspaceInfoRequest, workspace.v1.WorkspaceOuterClass.GetWorkspaceInfoResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetWorkspaceInfo"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  workspace.v1.WorkspaceOuterClass.GetWorkspaceInfoRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  workspace.v1.WorkspaceOuterClass.GetWorkspaceInfoResponse.getDefaultInstance()))
              .setSchemaDescriptor(new WorkspaceServiceMethodDescriptorSupplier("GetWorkspaceInfo"))
              .build();
        }
      }
    }
    return getGetWorkspaceInfoMethod;
  }

  private static volatile io.grpc.MethodDescriptor<workspace.v1.WorkspaceOuterClass.ListWorkspaceMembersRequest,
      workspace.v1.WorkspaceOuterClass.ListWorkspaceMembersResponse> getListWorkspaceMembersMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListWorkspaceMembers",
      requestType = workspace.v1.WorkspaceOuterClass.ListWorkspaceMembersRequest.class,
      responseType = workspace.v1.WorkspaceOuterClass.ListWorkspaceMembersResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<workspace.v1.WorkspaceOuterClass.ListWorkspaceMembersRequest,
      workspace.v1.WorkspaceOuterClass.ListWorkspaceMembersResponse> getListWorkspaceMembersMethod() {
    io.grpc.MethodDescriptor<workspace.v1.WorkspaceOuterClass.ListWorkspaceMembersRequest, workspace.v1.WorkspaceOuterClass.ListWorkspaceMembersResponse> getListWorkspaceMembersMethod;
    if ((getListWorkspaceMembersMethod = WorkspaceServiceGrpc.getListWorkspaceMembersMethod) == null) {
      synchronized (WorkspaceServiceGrpc.class) {
        if ((getListWorkspaceMembersMethod = WorkspaceServiceGrpc.getListWorkspaceMembersMethod) == null) {
          WorkspaceServiceGrpc.getListWorkspaceMembersMethod = getListWorkspaceMembersMethod =
              io.grpc.MethodDescriptor.<workspace.v1.WorkspaceOuterClass.ListWorkspaceMembersRequest, workspace.v1.WorkspaceOuterClass.ListWorkspaceMembersResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListWorkspaceMembers"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  workspace.v1.WorkspaceOuterClass.ListWorkspaceMembersRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  workspace.v1.WorkspaceOuterClass.ListWorkspaceMembersResponse.getDefaultInstance()))
              .setSchemaDescriptor(new WorkspaceServiceMethodDescriptorSupplier("ListWorkspaceMembers"))
              .build();
        }
      }
    }
    return getListWorkspaceMembersMethod;
  }

  private static volatile io.grpc.MethodDescriptor<workspace.v1.WorkspaceOuterClass.IsWorkspaceMemberRequest,
      workspace.v1.WorkspaceOuterClass.IsWorkspaceMemberResponse> getIsWorkspaceMemberMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "IsWorkspaceMember",
      requestType = workspace.v1.WorkspaceOuterClass.IsWorkspaceMemberRequest.class,
      responseType = workspace.v1.WorkspaceOuterClass.IsWorkspaceMemberResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<workspace.v1.WorkspaceOuterClass.IsWorkspaceMemberRequest,
      workspace.v1.WorkspaceOuterClass.IsWorkspaceMemberResponse> getIsWorkspaceMemberMethod() {
    io.grpc.MethodDescriptor<workspace.v1.WorkspaceOuterClass.IsWorkspaceMemberRequest, workspace.v1.WorkspaceOuterClass.IsWorkspaceMemberResponse> getIsWorkspaceMemberMethod;
    if ((getIsWorkspaceMemberMethod = WorkspaceServiceGrpc.getIsWorkspaceMemberMethod) == null) {
      synchronized (WorkspaceServiceGrpc.class) {
        if ((getIsWorkspaceMemberMethod = WorkspaceServiceGrpc.getIsWorkspaceMemberMethod) == null) {
          WorkspaceServiceGrpc.getIsWorkspaceMemberMethod = getIsWorkspaceMemberMethod =
              io.grpc.MethodDescriptor.<workspace.v1.WorkspaceOuterClass.IsWorkspaceMemberRequest, workspace.v1.WorkspaceOuterClass.IsWorkspaceMemberResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "IsWorkspaceMember"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  workspace.v1.WorkspaceOuterClass.IsWorkspaceMemberRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  workspace.v1.WorkspaceOuterClass.IsWorkspaceMemberResponse.getDefaultInstance()))
              .setSchemaDescriptor(new WorkspaceServiceMethodDescriptorSupplier("IsWorkspaceMember"))
              .build();
        }
      }
    }
    return getIsWorkspaceMemberMethod;
  }

  private static volatile io.grpc.MethodDescriptor<workspace.v1.WorkspaceOuterClass.BatchGetWorkspacesRequest,
      workspace.v1.WorkspaceOuterClass.BatchGetWorkspacesResponse> getBatchGetWorkspacesMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "BatchGetWorkspaces",
      requestType = workspace.v1.WorkspaceOuterClass.BatchGetWorkspacesRequest.class,
      responseType = workspace.v1.WorkspaceOuterClass.BatchGetWorkspacesResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<workspace.v1.WorkspaceOuterClass.BatchGetWorkspacesRequest,
      workspace.v1.WorkspaceOuterClass.BatchGetWorkspacesResponse> getBatchGetWorkspacesMethod() {
    io.grpc.MethodDescriptor<workspace.v1.WorkspaceOuterClass.BatchGetWorkspacesRequest, workspace.v1.WorkspaceOuterClass.BatchGetWorkspacesResponse> getBatchGetWorkspacesMethod;
    if ((getBatchGetWorkspacesMethod = WorkspaceServiceGrpc.getBatchGetWorkspacesMethod) == null) {
      synchronized (WorkspaceServiceGrpc.class) {
        if ((getBatchGetWorkspacesMethod = WorkspaceServiceGrpc.getBatchGetWorkspacesMethod) == null) {
          WorkspaceServiceGrpc.getBatchGetWorkspacesMethod = getBatchGetWorkspacesMethod =
              io.grpc.MethodDescriptor.<workspace.v1.WorkspaceOuterClass.BatchGetWorkspacesRequest, workspace.v1.WorkspaceOuterClass.BatchGetWorkspacesResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "BatchGetWorkspaces"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  workspace.v1.WorkspaceOuterClass.BatchGetWorkspacesRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  workspace.v1.WorkspaceOuterClass.BatchGetWorkspacesResponse.getDefaultInstance()))
              .setSchemaDescriptor(new WorkspaceServiceMethodDescriptorSupplier("BatchGetWorkspaces"))
              .build();
        }
      }
    }
    return getBatchGetWorkspacesMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static WorkspaceServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<WorkspaceServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<WorkspaceServiceStub>() {
        @java.lang.Override
        public WorkspaceServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new WorkspaceServiceStub(channel, callOptions);
        }
      };
    return WorkspaceServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static WorkspaceServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<WorkspaceServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<WorkspaceServiceBlockingStub>() {
        @java.lang.Override
        public WorkspaceServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new WorkspaceServiceBlockingStub(channel, callOptions);
        }
      };
    return WorkspaceServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static WorkspaceServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<WorkspaceServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<WorkspaceServiceFutureStub>() {
        @java.lang.Override
        public WorkspaceServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new WorkspaceServiceFutureStub(channel, callOptions);
        }
      };
    return WorkspaceServiceFutureStub.newStub(factory, channel);
  }

  /**
   * <pre>
   * WorkspaceService owns workspaces (personal and family), their members and invitations. It knows nothing about
   * the apps that use a workspace (finance, bill, ...): they keep their own rows with a workspace_id and ask
   * GetMembership who may enter. The user is the subject of the token, never a field of a request.
   * </pre>
   */
  public interface AsyncService {

    /**
     * <pre>
     * ListWorkspaces lists the workspaces of the caller. The personal workspace is created here on the first call
     * (once per user, also under concurrent calls). Permission: workspace:workspace:read.
     * </pre>
     */
    default void listWorkspaces(workspace.v1.WorkspaceOuterClass.ListWorkspacesRequest request,
        io.grpc.stub.StreamObserver<workspace.v1.WorkspaceOuterClass.ListWorkspacesResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListWorkspacesMethod(), responseObserver);
    }

    /**
     * <pre>
     * GetMembership tells the role of the caller in one workspace. NOT_FOUND when the caller is not a member (the
     * same answer as for an unknown id). Permission: workspace:workspace:read.
     * </pre>
     */
    default void getMembership(workspace.v1.WorkspaceOuterClass.GetMembershipRequest request,
        io.grpc.stub.StreamObserver<workspace.v1.WorkspaceOuterClass.GetMembershipResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetMembershipMethod(), responseObserver);
    }

    /**
     * <pre>
     * CreateWorkspace creates a family workspace; the caller becomes its owner. FAILED_PRECONDITION
     * (MAX_WORKSPACES_REACHED) when the caller is in too many. Permission: workspace:workspace:write.
     * </pre>
     */
    default void createWorkspace(workspace.v1.WorkspaceOuterClass.CreateWorkspaceRequest request,
        io.grpc.stub.StreamObserver<workspace.v1.WorkspaceOuterClass.CreateWorkspaceResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCreateWorkspaceMethod(), responseObserver);
    }

    /**
     * <pre>
     * UpdateWorkspace renames a workspace (owner or admin). Permission: workspace:workspace:write.
     * </pre>
     */
    default void updateWorkspace(workspace.v1.WorkspaceOuterClass.UpdateWorkspaceRequest request,
        io.grpc.stub.StreamObserver<workspace.v1.WorkspaceOuterClass.UpdateWorkspaceResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUpdateWorkspaceMethod(), responseObserver);
    }

    /**
     * <pre>
     * DeleteWorkspace deletes a family workspace and, by cascade, the rows every app keeps in it (owner only; the
     * personal workspace cannot be deleted). Permission: workspace:workspace:write.
     * </pre>
     */
    default void deleteWorkspace(workspace.v1.WorkspaceOuterClass.DeleteWorkspaceRequest request,
        io.grpc.stub.StreamObserver<workspace.v1.WorkspaceOuterClass.DeleteWorkspaceResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDeleteWorkspaceMethod(), responseObserver);
    }

    /**
     * <pre>
     * ResetWorkspace clears the data of the personal workspace of the caller (owner only): Finance, Billing and
     * Integration, in that order of dependency; the workspace and its membership stay. confirm must be "RESET". Safe to
     * repeat after a failure in the middle. Permission: workspace:workspace:write.
     * </pre>
     */
    default void resetWorkspace(workspace.v1.WorkspaceOuterClass.ResetWorkspaceRequest request,
        io.grpc.stub.StreamObserver<workspace.v1.WorkspaceOuterClass.ResetWorkspaceResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getResetWorkspaceMethod(), responseObserver);
    }

    /**
     * <pre>
     * ListMembers lists the members of a workspace of the caller. Permission: workspace:workspace:read.
     * </pre>
     */
    default void listMembers(workspace.v1.WorkspaceOuterClass.ListMembersRequest request,
        io.grpc.stub.StreamObserver<workspace.v1.WorkspaceOuterClass.ListMembersResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListMembersMethod(), responseObserver);
    }

    /**
     * <pre>
     * UpdateMemberRole changes a member between admin and member (owner only). Permission: workspace:workspace:write.
     * </pre>
     */
    default void updateMemberRole(workspace.v1.WorkspaceOuterClass.UpdateMemberRoleRequest request,
        io.grpc.stub.StreamObserver<workspace.v1.WorkspaceOuterClass.UpdateMemberRoleResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUpdateMemberRoleMethod(), responseObserver);
    }

    /**
     * <pre>
     * TransferOwnership makes another member the owner; the caller becomes an admin (owner only).
     * Permission: workspace:workspace:write.
     * </pre>
     */
    default void transferOwnership(workspace.v1.WorkspaceOuterClass.TransferOwnershipRequest request,
        io.grpc.stub.StreamObserver<workspace.v1.WorkspaceOuterClass.TransferOwnershipResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getTransferOwnershipMethod(), responseObserver);
    }

    /**
     * <pre>
     * RemoveMember removes a member (the owner removes anyone else, an admin removes members). Permission:
     * workspace:workspace:write.
     * </pre>
     */
    default void removeMember(workspace.v1.WorkspaceOuterClass.RemoveMemberRequest request,
        io.grpc.stub.StreamObserver<workspace.v1.WorkspaceOuterClass.RemoveMemberResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getRemoveMemberMethod(), responseObserver);
    }

    /**
     * <pre>
     * LeaveWorkspace removes the caller from a family workspace. The owner must transfer ownership first. A workspace
     * whose last member left is deleted. Permission: workspace:workspace:write.
     * </pre>
     */
    default void leaveWorkspace(workspace.v1.WorkspaceOuterClass.LeaveWorkspaceRequest request,
        io.grpc.stub.StreamObserver<workspace.v1.WorkspaceOuterClass.LeaveWorkspaceResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getLeaveWorkspaceMethod(), responseObserver);
    }

    /**
     * <pre>
     * CreateInvite creates an invitation of a family workspace (owner or admin; only the owner invites an admin).
     * Without an email it returns a link, shown once. With an email the link is also sent by email, and only a
     * verified account with that email can accept it. Permission: workspace:workspace:write.
     * </pre>
     */
    default void createInvite(workspace.v1.WorkspaceOuterClass.CreateInviteRequest request,
        io.grpc.stub.StreamObserver<workspace.v1.WorkspaceOuterClass.CreateInviteResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCreateInviteMethod(), responseObserver);
    }

    /**
     * <pre>
     * ListInvites lists the invitations of a workspace (owner or admin). Permission: workspace:workspace:read.
     * </pre>
     */
    default void listInvites(workspace.v1.WorkspaceOuterClass.ListInvitesRequest request,
        io.grpc.stub.StreamObserver<workspace.v1.WorkspaceOuterClass.ListInvitesResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListInvitesMethod(), responseObserver);
    }

    /**
     * <pre>
     * RevokeInvite revokes a pending invitation. Permission: workspace:workspace:write.
     * </pre>
     */
    default void revokeInvite(workspace.v1.WorkspaceOuterClass.RevokeInviteRequest request,
        io.grpc.stub.StreamObserver<workspace.v1.WorkspaceOuterClass.RevokeInviteResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getRevokeInviteMethod(), responseObserver);
    }

    /**
     * <pre>
     * ResendInvite sends the email of a pending invitation again with a new link (the old one stops working).
     * Permission: workspace:workspace:write.
     * </pre>
     */
    default void resendInvite(workspace.v1.WorkspaceOuterClass.ResendInviteRequest request,
        io.grpc.stub.StreamObserver<workspace.v1.WorkspaceOuterClass.ResendInviteResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getResendInviteMethod(), responseObserver);
    }

    /**
     * <pre>
     * AcceptInvite joins the workspace of an invitation. An invitation with an email is accepted only by a verified
     * account with that email; every other case answers NOT_FOUND like an unknown or expired token. Accepting while
     * already a member answers OK. Permission: workspace:workspace:write.
     * </pre>
     */
    default void acceptInvite(workspace.v1.WorkspaceOuterClass.AcceptInviteRequest request,
        io.grpc.stub.StreamObserver<workspace.v1.WorkspaceOuterClass.AcceptInviteResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getAcceptInviteMethod(), responseObserver);
    }

    /**
     * <pre>
     * GetWorkspaceLimits returns the most family workspaces a user may be in: the value set for everybody and the one the
     * service starts with. Permission: workspace:limits:read.
     * </pre>
     */
    default void getWorkspaceLimits(workspace.v1.WorkspaceOuterClass.GetWorkspaceLimitsRequest request,
        io.grpc.stub.StreamObserver<workspace.v1.WorkspaceOuterClass.GetWorkspaceLimitsResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetWorkspaceLimitsMethod(), responseObserver);
    }

    /**
     * <pre>
     * SetWorkspaceLimits sets the limit for everybody (0 removes it: the value the service starts with applies). A lower
     * limit never removes a workspace a user is already in; it only stops the next one. Permission: workspace:limits:write.
     * </pre>
     */
    default void setWorkspaceLimits(workspace.v1.WorkspaceOuterClass.SetWorkspaceLimitsRequest request,
        io.grpc.stub.StreamObserver<workspace.v1.WorkspaceOuterClass.SetWorkspaceLimitsResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getSetWorkspaceLimitsMethod(), responseObserver);
    }

    /**
     * <pre>
     * ListUserLimits lists the users that have a limit of their own. Permission: workspace:limits:read.
     * </pre>
     */
    default void listUserLimits(workspace.v1.WorkspaceOuterClass.ListUserLimitsRequest request,
        io.grpc.stub.StreamObserver<workspace.v1.WorkspaceOuterClass.ListUserLimitsResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListUserLimitsMethod(), responseObserver);
    }

    /**
     * <pre>
     * GetUserLimit returns the family workspaces a user is in, the limit set for them and the limit in effect.
     * Permission: workspace:limits:read.
     * </pre>
     */
    default void getUserLimit(workspace.v1.WorkspaceOuterClass.GetUserLimitRequest request,
        io.grpc.stub.StreamObserver<workspace.v1.WorkspaceOuterClass.GetUserLimitResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetUserLimitMethod(), responseObserver);
    }

    /**
     * <pre>
     * SetUserLimit sets the limit of one user (0 removes it: the limit for everybody applies). Permission:
     * workspace:limits:write.
     * </pre>
     */
    default void setUserLimit(workspace.v1.WorkspaceOuterClass.SetUserLimitRequest request,
        io.grpc.stub.StreamObserver<workspace.v1.WorkspaceOuterClass.SetUserLimitResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getSetUserLimitMethod(), responseObserver);
    }

    /**
     * <pre>
     * GetWorkspaceInfo returns the name and kind of a workspace, whoever asks (no caller membership). Internal (no
     * gateway route): called by finance and billing. NOT_FOUND for an unknown id. Permission: workspace:directory:read.
     * </pre>
     */
    default void getWorkspaceInfo(workspace.v1.WorkspaceOuterClass.GetWorkspaceInfoRequest request,
        io.grpc.stub.StreamObserver<workspace.v1.WorkspaceOuterClass.GetWorkspaceInfoResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetWorkspaceInfoMethod(), responseObserver);
    }

    /**
     * <pre>
     * ListWorkspaceMembers lists the members of a workspace with their roles, whoever asks. Internal. An unknown id gives
     * an empty list. Permission: workspace:directory:read.
     * </pre>
     */
    default void listWorkspaceMembers(workspace.v1.WorkspaceOuterClass.ListWorkspaceMembersRequest request,
        io.grpc.stub.StreamObserver<workspace.v1.WorkspaceOuterClass.ListWorkspaceMembersResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListWorkspaceMembersMethod(), responseObserver);
    }

    /**
     * <pre>
     * IsWorkspaceMember tells whether a user is a member of a workspace. Internal. Permission: workspace:directory:read.
     * </pre>
     */
    default void isWorkspaceMember(workspace.v1.WorkspaceOuterClass.IsWorkspaceMemberRequest request,
        io.grpc.stub.StreamObserver<workspace.v1.WorkspaceOuterClass.IsWorkspaceMemberResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getIsWorkspaceMemberMethod(), responseObserver);
    }

    /**
     * <pre>
     * BatchGetWorkspaces returns the info and the members of up to 500 workspaces, for workers that handle many of them.
     * Unknown ids are left out. Internal. Permission: workspace:directory:read.
     * </pre>
     */
    default void batchGetWorkspaces(workspace.v1.WorkspaceOuterClass.BatchGetWorkspacesRequest request,
        io.grpc.stub.StreamObserver<workspace.v1.WorkspaceOuterClass.BatchGetWorkspacesResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getBatchGetWorkspacesMethod(), responseObserver);
    }
  }

  /**
   * Base class for the server implementation of the service WorkspaceService.
   * <pre>
   * WorkspaceService owns workspaces (personal and family), their members and invitations. It knows nothing about
   * the apps that use a workspace (finance, bill, ...): they keep their own rows with a workspace_id and ask
   * GetMembership who may enter. The user is the subject of the token, never a field of a request.
   * </pre>
   */
  public static abstract class WorkspaceServiceImplBase
      implements io.grpc.BindableService, AsyncService {

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return WorkspaceServiceGrpc.bindService(this);
    }
  }

  /**
   * A stub to allow clients to do asynchronous rpc calls to service WorkspaceService.
   * <pre>
   * WorkspaceService owns workspaces (personal and family), their members and invitations. It knows nothing about
   * the apps that use a workspace (finance, bill, ...): they keep their own rows with a workspace_id and ask
   * GetMembership who may enter. The user is the subject of the token, never a field of a request.
   * </pre>
   */
  public static final class WorkspaceServiceStub
      extends io.grpc.stub.AbstractAsyncStub<WorkspaceServiceStub> {
    private WorkspaceServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected WorkspaceServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new WorkspaceServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * ListWorkspaces lists the workspaces of the caller. The personal workspace is created here on the first call
     * (once per user, also under concurrent calls). Permission: workspace:workspace:read.
     * </pre>
     */
    public void listWorkspaces(workspace.v1.WorkspaceOuterClass.ListWorkspacesRequest request,
        io.grpc.stub.StreamObserver<workspace.v1.WorkspaceOuterClass.ListWorkspacesResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListWorkspacesMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * GetMembership tells the role of the caller in one workspace. NOT_FOUND when the caller is not a member (the
     * same answer as for an unknown id). Permission: workspace:workspace:read.
     * </pre>
     */
    public void getMembership(workspace.v1.WorkspaceOuterClass.GetMembershipRequest request,
        io.grpc.stub.StreamObserver<workspace.v1.WorkspaceOuterClass.GetMembershipResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetMembershipMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * CreateWorkspace creates a family workspace; the caller becomes its owner. FAILED_PRECONDITION
     * (MAX_WORKSPACES_REACHED) when the caller is in too many. Permission: workspace:workspace:write.
     * </pre>
     */
    public void createWorkspace(workspace.v1.WorkspaceOuterClass.CreateWorkspaceRequest request,
        io.grpc.stub.StreamObserver<workspace.v1.WorkspaceOuterClass.CreateWorkspaceResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCreateWorkspaceMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * UpdateWorkspace renames a workspace (owner or admin). Permission: workspace:workspace:write.
     * </pre>
     */
    public void updateWorkspace(workspace.v1.WorkspaceOuterClass.UpdateWorkspaceRequest request,
        io.grpc.stub.StreamObserver<workspace.v1.WorkspaceOuterClass.UpdateWorkspaceResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUpdateWorkspaceMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * DeleteWorkspace deletes a family workspace and, by cascade, the rows every app keeps in it (owner only; the
     * personal workspace cannot be deleted). Permission: workspace:workspace:write.
     * </pre>
     */
    public void deleteWorkspace(workspace.v1.WorkspaceOuterClass.DeleteWorkspaceRequest request,
        io.grpc.stub.StreamObserver<workspace.v1.WorkspaceOuterClass.DeleteWorkspaceResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDeleteWorkspaceMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * ResetWorkspace clears the data of the personal workspace of the caller (owner only): Finance, Billing and
     * Integration, in that order of dependency; the workspace and its membership stay. confirm must be "RESET". Safe to
     * repeat after a failure in the middle. Permission: workspace:workspace:write.
     * </pre>
     */
    public void resetWorkspace(workspace.v1.WorkspaceOuterClass.ResetWorkspaceRequest request,
        io.grpc.stub.StreamObserver<workspace.v1.WorkspaceOuterClass.ResetWorkspaceResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getResetWorkspaceMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * ListMembers lists the members of a workspace of the caller. Permission: workspace:workspace:read.
     * </pre>
     */
    public void listMembers(workspace.v1.WorkspaceOuterClass.ListMembersRequest request,
        io.grpc.stub.StreamObserver<workspace.v1.WorkspaceOuterClass.ListMembersResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListMembersMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * UpdateMemberRole changes a member between admin and member (owner only). Permission: workspace:workspace:write.
     * </pre>
     */
    public void updateMemberRole(workspace.v1.WorkspaceOuterClass.UpdateMemberRoleRequest request,
        io.grpc.stub.StreamObserver<workspace.v1.WorkspaceOuterClass.UpdateMemberRoleResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUpdateMemberRoleMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * TransferOwnership makes another member the owner; the caller becomes an admin (owner only).
     * Permission: workspace:workspace:write.
     * </pre>
     */
    public void transferOwnership(workspace.v1.WorkspaceOuterClass.TransferOwnershipRequest request,
        io.grpc.stub.StreamObserver<workspace.v1.WorkspaceOuterClass.TransferOwnershipResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getTransferOwnershipMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * RemoveMember removes a member (the owner removes anyone else, an admin removes members). Permission:
     * workspace:workspace:write.
     * </pre>
     */
    public void removeMember(workspace.v1.WorkspaceOuterClass.RemoveMemberRequest request,
        io.grpc.stub.StreamObserver<workspace.v1.WorkspaceOuterClass.RemoveMemberResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getRemoveMemberMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * LeaveWorkspace removes the caller from a family workspace. The owner must transfer ownership first. A workspace
     * whose last member left is deleted. Permission: workspace:workspace:write.
     * </pre>
     */
    public void leaveWorkspace(workspace.v1.WorkspaceOuterClass.LeaveWorkspaceRequest request,
        io.grpc.stub.StreamObserver<workspace.v1.WorkspaceOuterClass.LeaveWorkspaceResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getLeaveWorkspaceMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * CreateInvite creates an invitation of a family workspace (owner or admin; only the owner invites an admin).
     * Without an email it returns a link, shown once. With an email the link is also sent by email, and only a
     * verified account with that email can accept it. Permission: workspace:workspace:write.
     * </pre>
     */
    public void createInvite(workspace.v1.WorkspaceOuterClass.CreateInviteRequest request,
        io.grpc.stub.StreamObserver<workspace.v1.WorkspaceOuterClass.CreateInviteResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCreateInviteMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * ListInvites lists the invitations of a workspace (owner or admin). Permission: workspace:workspace:read.
     * </pre>
     */
    public void listInvites(workspace.v1.WorkspaceOuterClass.ListInvitesRequest request,
        io.grpc.stub.StreamObserver<workspace.v1.WorkspaceOuterClass.ListInvitesResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListInvitesMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * RevokeInvite revokes a pending invitation. Permission: workspace:workspace:write.
     * </pre>
     */
    public void revokeInvite(workspace.v1.WorkspaceOuterClass.RevokeInviteRequest request,
        io.grpc.stub.StreamObserver<workspace.v1.WorkspaceOuterClass.RevokeInviteResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getRevokeInviteMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * ResendInvite sends the email of a pending invitation again with a new link (the old one stops working).
     * Permission: workspace:workspace:write.
     * </pre>
     */
    public void resendInvite(workspace.v1.WorkspaceOuterClass.ResendInviteRequest request,
        io.grpc.stub.StreamObserver<workspace.v1.WorkspaceOuterClass.ResendInviteResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getResendInviteMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * AcceptInvite joins the workspace of an invitation. An invitation with an email is accepted only by a verified
     * account with that email; every other case answers NOT_FOUND like an unknown or expired token. Accepting while
     * already a member answers OK. Permission: workspace:workspace:write.
     * </pre>
     */
    public void acceptInvite(workspace.v1.WorkspaceOuterClass.AcceptInviteRequest request,
        io.grpc.stub.StreamObserver<workspace.v1.WorkspaceOuterClass.AcceptInviteResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getAcceptInviteMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * GetWorkspaceLimits returns the most family workspaces a user may be in: the value set for everybody and the one the
     * service starts with. Permission: workspace:limits:read.
     * </pre>
     */
    public void getWorkspaceLimits(workspace.v1.WorkspaceOuterClass.GetWorkspaceLimitsRequest request,
        io.grpc.stub.StreamObserver<workspace.v1.WorkspaceOuterClass.GetWorkspaceLimitsResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetWorkspaceLimitsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * SetWorkspaceLimits sets the limit for everybody (0 removes it: the value the service starts with applies). A lower
     * limit never removes a workspace a user is already in; it only stops the next one. Permission: workspace:limits:write.
     * </pre>
     */
    public void setWorkspaceLimits(workspace.v1.WorkspaceOuterClass.SetWorkspaceLimitsRequest request,
        io.grpc.stub.StreamObserver<workspace.v1.WorkspaceOuterClass.SetWorkspaceLimitsResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getSetWorkspaceLimitsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * ListUserLimits lists the users that have a limit of their own. Permission: workspace:limits:read.
     * </pre>
     */
    public void listUserLimits(workspace.v1.WorkspaceOuterClass.ListUserLimitsRequest request,
        io.grpc.stub.StreamObserver<workspace.v1.WorkspaceOuterClass.ListUserLimitsResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListUserLimitsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * GetUserLimit returns the family workspaces a user is in, the limit set for them and the limit in effect.
     * Permission: workspace:limits:read.
     * </pre>
     */
    public void getUserLimit(workspace.v1.WorkspaceOuterClass.GetUserLimitRequest request,
        io.grpc.stub.StreamObserver<workspace.v1.WorkspaceOuterClass.GetUserLimitResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetUserLimitMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * SetUserLimit sets the limit of one user (0 removes it: the limit for everybody applies). Permission:
     * workspace:limits:write.
     * </pre>
     */
    public void setUserLimit(workspace.v1.WorkspaceOuterClass.SetUserLimitRequest request,
        io.grpc.stub.StreamObserver<workspace.v1.WorkspaceOuterClass.SetUserLimitResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getSetUserLimitMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * GetWorkspaceInfo returns the name and kind of a workspace, whoever asks (no caller membership). Internal (no
     * gateway route): called by finance and billing. NOT_FOUND for an unknown id. Permission: workspace:directory:read.
     * </pre>
     */
    public void getWorkspaceInfo(workspace.v1.WorkspaceOuterClass.GetWorkspaceInfoRequest request,
        io.grpc.stub.StreamObserver<workspace.v1.WorkspaceOuterClass.GetWorkspaceInfoResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetWorkspaceInfoMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * ListWorkspaceMembers lists the members of a workspace with their roles, whoever asks. Internal. An unknown id gives
     * an empty list. Permission: workspace:directory:read.
     * </pre>
     */
    public void listWorkspaceMembers(workspace.v1.WorkspaceOuterClass.ListWorkspaceMembersRequest request,
        io.grpc.stub.StreamObserver<workspace.v1.WorkspaceOuterClass.ListWorkspaceMembersResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListWorkspaceMembersMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * IsWorkspaceMember tells whether a user is a member of a workspace. Internal. Permission: workspace:directory:read.
     * </pre>
     */
    public void isWorkspaceMember(workspace.v1.WorkspaceOuterClass.IsWorkspaceMemberRequest request,
        io.grpc.stub.StreamObserver<workspace.v1.WorkspaceOuterClass.IsWorkspaceMemberResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getIsWorkspaceMemberMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * BatchGetWorkspaces returns the info and the members of up to 500 workspaces, for workers that handle many of them.
     * Unknown ids are left out. Internal. Permission: workspace:directory:read.
     * </pre>
     */
    public void batchGetWorkspaces(workspace.v1.WorkspaceOuterClass.BatchGetWorkspacesRequest request,
        io.grpc.stub.StreamObserver<workspace.v1.WorkspaceOuterClass.BatchGetWorkspacesResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getBatchGetWorkspacesMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   * A stub to allow clients to do synchronous rpc calls to service WorkspaceService.
   * <pre>
   * WorkspaceService owns workspaces (personal and family), their members and invitations. It knows nothing about
   * the apps that use a workspace (finance, bill, ...): they keep their own rows with a workspace_id and ask
   * GetMembership who may enter. The user is the subject of the token, never a field of a request.
   * </pre>
   */
  public static final class WorkspaceServiceBlockingStub
      extends io.grpc.stub.AbstractBlockingStub<WorkspaceServiceBlockingStub> {
    private WorkspaceServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected WorkspaceServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new WorkspaceServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * ListWorkspaces lists the workspaces of the caller. The personal workspace is created here on the first call
     * (once per user, also under concurrent calls). Permission: workspace:workspace:read.
     * </pre>
     */
    public workspace.v1.WorkspaceOuterClass.ListWorkspacesResponse listWorkspaces(workspace.v1.WorkspaceOuterClass.ListWorkspacesRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListWorkspacesMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * GetMembership tells the role of the caller in one workspace. NOT_FOUND when the caller is not a member (the
     * same answer as for an unknown id). Permission: workspace:workspace:read.
     * </pre>
     */
    public workspace.v1.WorkspaceOuterClass.GetMembershipResponse getMembership(workspace.v1.WorkspaceOuterClass.GetMembershipRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetMembershipMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * CreateWorkspace creates a family workspace; the caller becomes its owner. FAILED_PRECONDITION
     * (MAX_WORKSPACES_REACHED) when the caller is in too many. Permission: workspace:workspace:write.
     * </pre>
     */
    public workspace.v1.WorkspaceOuterClass.CreateWorkspaceResponse createWorkspace(workspace.v1.WorkspaceOuterClass.CreateWorkspaceRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCreateWorkspaceMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * UpdateWorkspace renames a workspace (owner or admin). Permission: workspace:workspace:write.
     * </pre>
     */
    public workspace.v1.WorkspaceOuterClass.UpdateWorkspaceResponse updateWorkspace(workspace.v1.WorkspaceOuterClass.UpdateWorkspaceRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUpdateWorkspaceMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * DeleteWorkspace deletes a family workspace and, by cascade, the rows every app keeps in it (owner only; the
     * personal workspace cannot be deleted). Permission: workspace:workspace:write.
     * </pre>
     */
    public workspace.v1.WorkspaceOuterClass.DeleteWorkspaceResponse deleteWorkspace(workspace.v1.WorkspaceOuterClass.DeleteWorkspaceRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDeleteWorkspaceMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * ResetWorkspace clears the data of the personal workspace of the caller (owner only): Finance, Billing and
     * Integration, in that order of dependency; the workspace and its membership stay. confirm must be "RESET". Safe to
     * repeat after a failure in the middle. Permission: workspace:workspace:write.
     * </pre>
     */
    public workspace.v1.WorkspaceOuterClass.ResetWorkspaceResponse resetWorkspace(workspace.v1.WorkspaceOuterClass.ResetWorkspaceRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getResetWorkspaceMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * ListMembers lists the members of a workspace of the caller. Permission: workspace:workspace:read.
     * </pre>
     */
    public workspace.v1.WorkspaceOuterClass.ListMembersResponse listMembers(workspace.v1.WorkspaceOuterClass.ListMembersRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListMembersMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * UpdateMemberRole changes a member between admin and member (owner only). Permission: workspace:workspace:write.
     * </pre>
     */
    public workspace.v1.WorkspaceOuterClass.UpdateMemberRoleResponse updateMemberRole(workspace.v1.WorkspaceOuterClass.UpdateMemberRoleRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUpdateMemberRoleMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * TransferOwnership makes another member the owner; the caller becomes an admin (owner only).
     * Permission: workspace:workspace:write.
     * </pre>
     */
    public workspace.v1.WorkspaceOuterClass.TransferOwnershipResponse transferOwnership(workspace.v1.WorkspaceOuterClass.TransferOwnershipRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getTransferOwnershipMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * RemoveMember removes a member (the owner removes anyone else, an admin removes members). Permission:
     * workspace:workspace:write.
     * </pre>
     */
    public workspace.v1.WorkspaceOuterClass.RemoveMemberResponse removeMember(workspace.v1.WorkspaceOuterClass.RemoveMemberRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getRemoveMemberMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * LeaveWorkspace removes the caller from a family workspace. The owner must transfer ownership first. A workspace
     * whose last member left is deleted. Permission: workspace:workspace:write.
     * </pre>
     */
    public workspace.v1.WorkspaceOuterClass.LeaveWorkspaceResponse leaveWorkspace(workspace.v1.WorkspaceOuterClass.LeaveWorkspaceRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getLeaveWorkspaceMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * CreateInvite creates an invitation of a family workspace (owner or admin; only the owner invites an admin).
     * Without an email it returns a link, shown once. With an email the link is also sent by email, and only a
     * verified account with that email can accept it. Permission: workspace:workspace:write.
     * </pre>
     */
    public workspace.v1.WorkspaceOuterClass.CreateInviteResponse createInvite(workspace.v1.WorkspaceOuterClass.CreateInviteRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCreateInviteMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * ListInvites lists the invitations of a workspace (owner or admin). Permission: workspace:workspace:read.
     * </pre>
     */
    public workspace.v1.WorkspaceOuterClass.ListInvitesResponse listInvites(workspace.v1.WorkspaceOuterClass.ListInvitesRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListInvitesMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * RevokeInvite revokes a pending invitation. Permission: workspace:workspace:write.
     * </pre>
     */
    public workspace.v1.WorkspaceOuterClass.RevokeInviteResponse revokeInvite(workspace.v1.WorkspaceOuterClass.RevokeInviteRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getRevokeInviteMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * ResendInvite sends the email of a pending invitation again with a new link (the old one stops working).
     * Permission: workspace:workspace:write.
     * </pre>
     */
    public workspace.v1.WorkspaceOuterClass.ResendInviteResponse resendInvite(workspace.v1.WorkspaceOuterClass.ResendInviteRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getResendInviteMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * AcceptInvite joins the workspace of an invitation. An invitation with an email is accepted only by a verified
     * account with that email; every other case answers NOT_FOUND like an unknown or expired token. Accepting while
     * already a member answers OK. Permission: workspace:workspace:write.
     * </pre>
     */
    public workspace.v1.WorkspaceOuterClass.AcceptInviteResponse acceptInvite(workspace.v1.WorkspaceOuterClass.AcceptInviteRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getAcceptInviteMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * GetWorkspaceLimits returns the most family workspaces a user may be in: the value set for everybody and the one the
     * service starts with. Permission: workspace:limits:read.
     * </pre>
     */
    public workspace.v1.WorkspaceOuterClass.GetWorkspaceLimitsResponse getWorkspaceLimits(workspace.v1.WorkspaceOuterClass.GetWorkspaceLimitsRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetWorkspaceLimitsMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * SetWorkspaceLimits sets the limit for everybody (0 removes it: the value the service starts with applies). A lower
     * limit never removes a workspace a user is already in; it only stops the next one. Permission: workspace:limits:write.
     * </pre>
     */
    public workspace.v1.WorkspaceOuterClass.SetWorkspaceLimitsResponse setWorkspaceLimits(workspace.v1.WorkspaceOuterClass.SetWorkspaceLimitsRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getSetWorkspaceLimitsMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * ListUserLimits lists the users that have a limit of their own. Permission: workspace:limits:read.
     * </pre>
     */
    public workspace.v1.WorkspaceOuterClass.ListUserLimitsResponse listUserLimits(workspace.v1.WorkspaceOuterClass.ListUserLimitsRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListUserLimitsMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * GetUserLimit returns the family workspaces a user is in, the limit set for them and the limit in effect.
     * Permission: workspace:limits:read.
     * </pre>
     */
    public workspace.v1.WorkspaceOuterClass.GetUserLimitResponse getUserLimit(workspace.v1.WorkspaceOuterClass.GetUserLimitRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetUserLimitMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * SetUserLimit sets the limit of one user (0 removes it: the limit for everybody applies). Permission:
     * workspace:limits:write.
     * </pre>
     */
    public workspace.v1.WorkspaceOuterClass.SetUserLimitResponse setUserLimit(workspace.v1.WorkspaceOuterClass.SetUserLimitRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getSetUserLimitMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * GetWorkspaceInfo returns the name and kind of a workspace, whoever asks (no caller membership). Internal (no
     * gateway route): called by finance and billing. NOT_FOUND for an unknown id. Permission: workspace:directory:read.
     * </pre>
     */
    public workspace.v1.WorkspaceOuterClass.GetWorkspaceInfoResponse getWorkspaceInfo(workspace.v1.WorkspaceOuterClass.GetWorkspaceInfoRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetWorkspaceInfoMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * ListWorkspaceMembers lists the members of a workspace with their roles, whoever asks. Internal. An unknown id gives
     * an empty list. Permission: workspace:directory:read.
     * </pre>
     */
    public workspace.v1.WorkspaceOuterClass.ListWorkspaceMembersResponse listWorkspaceMembers(workspace.v1.WorkspaceOuterClass.ListWorkspaceMembersRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListWorkspaceMembersMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * IsWorkspaceMember tells whether a user is a member of a workspace. Internal. Permission: workspace:directory:read.
     * </pre>
     */
    public workspace.v1.WorkspaceOuterClass.IsWorkspaceMemberResponse isWorkspaceMember(workspace.v1.WorkspaceOuterClass.IsWorkspaceMemberRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getIsWorkspaceMemberMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * BatchGetWorkspaces returns the info and the members of up to 500 workspaces, for workers that handle many of them.
     * Unknown ids are left out. Internal. Permission: workspace:directory:read.
     * </pre>
     */
    public workspace.v1.WorkspaceOuterClass.BatchGetWorkspacesResponse batchGetWorkspaces(workspace.v1.WorkspaceOuterClass.BatchGetWorkspacesRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getBatchGetWorkspacesMethod(), getCallOptions(), request);
    }
  }

  /**
   * A stub to allow clients to do ListenableFuture-style rpc calls to service WorkspaceService.
   * <pre>
   * WorkspaceService owns workspaces (personal and family), their members and invitations. It knows nothing about
   * the apps that use a workspace (finance, bill, ...): they keep their own rows with a workspace_id and ask
   * GetMembership who may enter. The user is the subject of the token, never a field of a request.
   * </pre>
   */
  public static final class WorkspaceServiceFutureStub
      extends io.grpc.stub.AbstractFutureStub<WorkspaceServiceFutureStub> {
    private WorkspaceServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected WorkspaceServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new WorkspaceServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * ListWorkspaces lists the workspaces of the caller. The personal workspace is created here on the first call
     * (once per user, also under concurrent calls). Permission: workspace:workspace:read.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<workspace.v1.WorkspaceOuterClass.ListWorkspacesResponse> listWorkspaces(
        workspace.v1.WorkspaceOuterClass.ListWorkspacesRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListWorkspacesMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * GetMembership tells the role of the caller in one workspace. NOT_FOUND when the caller is not a member (the
     * same answer as for an unknown id). Permission: workspace:workspace:read.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<workspace.v1.WorkspaceOuterClass.GetMembershipResponse> getMembership(
        workspace.v1.WorkspaceOuterClass.GetMembershipRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetMembershipMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * CreateWorkspace creates a family workspace; the caller becomes its owner. FAILED_PRECONDITION
     * (MAX_WORKSPACES_REACHED) when the caller is in too many. Permission: workspace:workspace:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<workspace.v1.WorkspaceOuterClass.CreateWorkspaceResponse> createWorkspace(
        workspace.v1.WorkspaceOuterClass.CreateWorkspaceRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCreateWorkspaceMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * UpdateWorkspace renames a workspace (owner or admin). Permission: workspace:workspace:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<workspace.v1.WorkspaceOuterClass.UpdateWorkspaceResponse> updateWorkspace(
        workspace.v1.WorkspaceOuterClass.UpdateWorkspaceRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUpdateWorkspaceMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * DeleteWorkspace deletes a family workspace and, by cascade, the rows every app keeps in it (owner only; the
     * personal workspace cannot be deleted). Permission: workspace:workspace:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<workspace.v1.WorkspaceOuterClass.DeleteWorkspaceResponse> deleteWorkspace(
        workspace.v1.WorkspaceOuterClass.DeleteWorkspaceRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getDeleteWorkspaceMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * ResetWorkspace clears the data of the personal workspace of the caller (owner only): Finance, Billing and
     * Integration, in that order of dependency; the workspace and its membership stay. confirm must be "RESET". Safe to
     * repeat after a failure in the middle. Permission: workspace:workspace:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<workspace.v1.WorkspaceOuterClass.ResetWorkspaceResponse> resetWorkspace(
        workspace.v1.WorkspaceOuterClass.ResetWorkspaceRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getResetWorkspaceMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * ListMembers lists the members of a workspace of the caller. Permission: workspace:workspace:read.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<workspace.v1.WorkspaceOuterClass.ListMembersResponse> listMembers(
        workspace.v1.WorkspaceOuterClass.ListMembersRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListMembersMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * UpdateMemberRole changes a member between admin and member (owner only). Permission: workspace:workspace:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<workspace.v1.WorkspaceOuterClass.UpdateMemberRoleResponse> updateMemberRole(
        workspace.v1.WorkspaceOuterClass.UpdateMemberRoleRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUpdateMemberRoleMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * TransferOwnership makes another member the owner; the caller becomes an admin (owner only).
     * Permission: workspace:workspace:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<workspace.v1.WorkspaceOuterClass.TransferOwnershipResponse> transferOwnership(
        workspace.v1.WorkspaceOuterClass.TransferOwnershipRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getTransferOwnershipMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * RemoveMember removes a member (the owner removes anyone else, an admin removes members). Permission:
     * workspace:workspace:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<workspace.v1.WorkspaceOuterClass.RemoveMemberResponse> removeMember(
        workspace.v1.WorkspaceOuterClass.RemoveMemberRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getRemoveMemberMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * LeaveWorkspace removes the caller from a family workspace. The owner must transfer ownership first. A workspace
     * whose last member left is deleted. Permission: workspace:workspace:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<workspace.v1.WorkspaceOuterClass.LeaveWorkspaceResponse> leaveWorkspace(
        workspace.v1.WorkspaceOuterClass.LeaveWorkspaceRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getLeaveWorkspaceMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * CreateInvite creates an invitation of a family workspace (owner or admin; only the owner invites an admin).
     * Without an email it returns a link, shown once. With an email the link is also sent by email, and only a
     * verified account with that email can accept it. Permission: workspace:workspace:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<workspace.v1.WorkspaceOuterClass.CreateInviteResponse> createInvite(
        workspace.v1.WorkspaceOuterClass.CreateInviteRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCreateInviteMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * ListInvites lists the invitations of a workspace (owner or admin). Permission: workspace:workspace:read.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<workspace.v1.WorkspaceOuterClass.ListInvitesResponse> listInvites(
        workspace.v1.WorkspaceOuterClass.ListInvitesRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListInvitesMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * RevokeInvite revokes a pending invitation. Permission: workspace:workspace:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<workspace.v1.WorkspaceOuterClass.RevokeInviteResponse> revokeInvite(
        workspace.v1.WorkspaceOuterClass.RevokeInviteRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getRevokeInviteMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * ResendInvite sends the email of a pending invitation again with a new link (the old one stops working).
     * Permission: workspace:workspace:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<workspace.v1.WorkspaceOuterClass.ResendInviteResponse> resendInvite(
        workspace.v1.WorkspaceOuterClass.ResendInviteRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getResendInviteMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * AcceptInvite joins the workspace of an invitation. An invitation with an email is accepted only by a verified
     * account with that email; every other case answers NOT_FOUND like an unknown or expired token. Accepting while
     * already a member answers OK. Permission: workspace:workspace:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<workspace.v1.WorkspaceOuterClass.AcceptInviteResponse> acceptInvite(
        workspace.v1.WorkspaceOuterClass.AcceptInviteRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getAcceptInviteMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * GetWorkspaceLimits returns the most family workspaces a user may be in: the value set for everybody and the one the
     * service starts with. Permission: workspace:limits:read.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<workspace.v1.WorkspaceOuterClass.GetWorkspaceLimitsResponse> getWorkspaceLimits(
        workspace.v1.WorkspaceOuterClass.GetWorkspaceLimitsRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetWorkspaceLimitsMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * SetWorkspaceLimits sets the limit for everybody (0 removes it: the value the service starts with applies). A lower
     * limit never removes a workspace a user is already in; it only stops the next one. Permission: workspace:limits:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<workspace.v1.WorkspaceOuterClass.SetWorkspaceLimitsResponse> setWorkspaceLimits(
        workspace.v1.WorkspaceOuterClass.SetWorkspaceLimitsRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getSetWorkspaceLimitsMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * ListUserLimits lists the users that have a limit of their own. Permission: workspace:limits:read.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<workspace.v1.WorkspaceOuterClass.ListUserLimitsResponse> listUserLimits(
        workspace.v1.WorkspaceOuterClass.ListUserLimitsRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListUserLimitsMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * GetUserLimit returns the family workspaces a user is in, the limit set for them and the limit in effect.
     * Permission: workspace:limits:read.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<workspace.v1.WorkspaceOuterClass.GetUserLimitResponse> getUserLimit(
        workspace.v1.WorkspaceOuterClass.GetUserLimitRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetUserLimitMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * SetUserLimit sets the limit of one user (0 removes it: the limit for everybody applies). Permission:
     * workspace:limits:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<workspace.v1.WorkspaceOuterClass.SetUserLimitResponse> setUserLimit(
        workspace.v1.WorkspaceOuterClass.SetUserLimitRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getSetUserLimitMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * GetWorkspaceInfo returns the name and kind of a workspace, whoever asks (no caller membership). Internal (no
     * gateway route): called by finance and billing. NOT_FOUND for an unknown id. Permission: workspace:directory:read.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<workspace.v1.WorkspaceOuterClass.GetWorkspaceInfoResponse> getWorkspaceInfo(
        workspace.v1.WorkspaceOuterClass.GetWorkspaceInfoRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetWorkspaceInfoMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * ListWorkspaceMembers lists the members of a workspace with their roles, whoever asks. Internal. An unknown id gives
     * an empty list. Permission: workspace:directory:read.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<workspace.v1.WorkspaceOuterClass.ListWorkspaceMembersResponse> listWorkspaceMembers(
        workspace.v1.WorkspaceOuterClass.ListWorkspaceMembersRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListWorkspaceMembersMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * IsWorkspaceMember tells whether a user is a member of a workspace. Internal. Permission: workspace:directory:read.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<workspace.v1.WorkspaceOuterClass.IsWorkspaceMemberResponse> isWorkspaceMember(
        workspace.v1.WorkspaceOuterClass.IsWorkspaceMemberRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getIsWorkspaceMemberMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * BatchGetWorkspaces returns the info and the members of up to 500 workspaces, for workers that handle many of them.
     * Unknown ids are left out. Internal. Permission: workspace:directory:read.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<workspace.v1.WorkspaceOuterClass.BatchGetWorkspacesResponse> batchGetWorkspaces(
        workspace.v1.WorkspaceOuterClass.BatchGetWorkspacesRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getBatchGetWorkspacesMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_LIST_WORKSPACES = 0;
  private static final int METHODID_GET_MEMBERSHIP = 1;
  private static final int METHODID_CREATE_WORKSPACE = 2;
  private static final int METHODID_UPDATE_WORKSPACE = 3;
  private static final int METHODID_DELETE_WORKSPACE = 4;
  private static final int METHODID_RESET_WORKSPACE = 5;
  private static final int METHODID_LIST_MEMBERS = 6;
  private static final int METHODID_UPDATE_MEMBER_ROLE = 7;
  private static final int METHODID_TRANSFER_OWNERSHIP = 8;
  private static final int METHODID_REMOVE_MEMBER = 9;
  private static final int METHODID_LEAVE_WORKSPACE = 10;
  private static final int METHODID_CREATE_INVITE = 11;
  private static final int METHODID_LIST_INVITES = 12;
  private static final int METHODID_REVOKE_INVITE = 13;
  private static final int METHODID_RESEND_INVITE = 14;
  private static final int METHODID_ACCEPT_INVITE = 15;
  private static final int METHODID_GET_WORKSPACE_LIMITS = 16;
  private static final int METHODID_SET_WORKSPACE_LIMITS = 17;
  private static final int METHODID_LIST_USER_LIMITS = 18;
  private static final int METHODID_GET_USER_LIMIT = 19;
  private static final int METHODID_SET_USER_LIMIT = 20;
  private static final int METHODID_GET_WORKSPACE_INFO = 21;
  private static final int METHODID_LIST_WORKSPACE_MEMBERS = 22;
  private static final int METHODID_IS_WORKSPACE_MEMBER = 23;
  private static final int METHODID_BATCH_GET_WORKSPACES = 24;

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
        case METHODID_LIST_WORKSPACES:
          serviceImpl.listWorkspaces((workspace.v1.WorkspaceOuterClass.ListWorkspacesRequest) request,
              (io.grpc.stub.StreamObserver<workspace.v1.WorkspaceOuterClass.ListWorkspacesResponse>) responseObserver);
          break;
        case METHODID_GET_MEMBERSHIP:
          serviceImpl.getMembership((workspace.v1.WorkspaceOuterClass.GetMembershipRequest) request,
              (io.grpc.stub.StreamObserver<workspace.v1.WorkspaceOuterClass.GetMembershipResponse>) responseObserver);
          break;
        case METHODID_CREATE_WORKSPACE:
          serviceImpl.createWorkspace((workspace.v1.WorkspaceOuterClass.CreateWorkspaceRequest) request,
              (io.grpc.stub.StreamObserver<workspace.v1.WorkspaceOuterClass.CreateWorkspaceResponse>) responseObserver);
          break;
        case METHODID_UPDATE_WORKSPACE:
          serviceImpl.updateWorkspace((workspace.v1.WorkspaceOuterClass.UpdateWorkspaceRequest) request,
              (io.grpc.stub.StreamObserver<workspace.v1.WorkspaceOuterClass.UpdateWorkspaceResponse>) responseObserver);
          break;
        case METHODID_DELETE_WORKSPACE:
          serviceImpl.deleteWorkspace((workspace.v1.WorkspaceOuterClass.DeleteWorkspaceRequest) request,
              (io.grpc.stub.StreamObserver<workspace.v1.WorkspaceOuterClass.DeleteWorkspaceResponse>) responseObserver);
          break;
        case METHODID_RESET_WORKSPACE:
          serviceImpl.resetWorkspace((workspace.v1.WorkspaceOuterClass.ResetWorkspaceRequest) request,
              (io.grpc.stub.StreamObserver<workspace.v1.WorkspaceOuterClass.ResetWorkspaceResponse>) responseObserver);
          break;
        case METHODID_LIST_MEMBERS:
          serviceImpl.listMembers((workspace.v1.WorkspaceOuterClass.ListMembersRequest) request,
              (io.grpc.stub.StreamObserver<workspace.v1.WorkspaceOuterClass.ListMembersResponse>) responseObserver);
          break;
        case METHODID_UPDATE_MEMBER_ROLE:
          serviceImpl.updateMemberRole((workspace.v1.WorkspaceOuterClass.UpdateMemberRoleRequest) request,
              (io.grpc.stub.StreamObserver<workspace.v1.WorkspaceOuterClass.UpdateMemberRoleResponse>) responseObserver);
          break;
        case METHODID_TRANSFER_OWNERSHIP:
          serviceImpl.transferOwnership((workspace.v1.WorkspaceOuterClass.TransferOwnershipRequest) request,
              (io.grpc.stub.StreamObserver<workspace.v1.WorkspaceOuterClass.TransferOwnershipResponse>) responseObserver);
          break;
        case METHODID_REMOVE_MEMBER:
          serviceImpl.removeMember((workspace.v1.WorkspaceOuterClass.RemoveMemberRequest) request,
              (io.grpc.stub.StreamObserver<workspace.v1.WorkspaceOuterClass.RemoveMemberResponse>) responseObserver);
          break;
        case METHODID_LEAVE_WORKSPACE:
          serviceImpl.leaveWorkspace((workspace.v1.WorkspaceOuterClass.LeaveWorkspaceRequest) request,
              (io.grpc.stub.StreamObserver<workspace.v1.WorkspaceOuterClass.LeaveWorkspaceResponse>) responseObserver);
          break;
        case METHODID_CREATE_INVITE:
          serviceImpl.createInvite((workspace.v1.WorkspaceOuterClass.CreateInviteRequest) request,
              (io.grpc.stub.StreamObserver<workspace.v1.WorkspaceOuterClass.CreateInviteResponse>) responseObserver);
          break;
        case METHODID_LIST_INVITES:
          serviceImpl.listInvites((workspace.v1.WorkspaceOuterClass.ListInvitesRequest) request,
              (io.grpc.stub.StreamObserver<workspace.v1.WorkspaceOuterClass.ListInvitesResponse>) responseObserver);
          break;
        case METHODID_REVOKE_INVITE:
          serviceImpl.revokeInvite((workspace.v1.WorkspaceOuterClass.RevokeInviteRequest) request,
              (io.grpc.stub.StreamObserver<workspace.v1.WorkspaceOuterClass.RevokeInviteResponse>) responseObserver);
          break;
        case METHODID_RESEND_INVITE:
          serviceImpl.resendInvite((workspace.v1.WorkspaceOuterClass.ResendInviteRequest) request,
              (io.grpc.stub.StreamObserver<workspace.v1.WorkspaceOuterClass.ResendInviteResponse>) responseObserver);
          break;
        case METHODID_ACCEPT_INVITE:
          serviceImpl.acceptInvite((workspace.v1.WorkspaceOuterClass.AcceptInviteRequest) request,
              (io.grpc.stub.StreamObserver<workspace.v1.WorkspaceOuterClass.AcceptInviteResponse>) responseObserver);
          break;
        case METHODID_GET_WORKSPACE_LIMITS:
          serviceImpl.getWorkspaceLimits((workspace.v1.WorkspaceOuterClass.GetWorkspaceLimitsRequest) request,
              (io.grpc.stub.StreamObserver<workspace.v1.WorkspaceOuterClass.GetWorkspaceLimitsResponse>) responseObserver);
          break;
        case METHODID_SET_WORKSPACE_LIMITS:
          serviceImpl.setWorkspaceLimits((workspace.v1.WorkspaceOuterClass.SetWorkspaceLimitsRequest) request,
              (io.grpc.stub.StreamObserver<workspace.v1.WorkspaceOuterClass.SetWorkspaceLimitsResponse>) responseObserver);
          break;
        case METHODID_LIST_USER_LIMITS:
          serviceImpl.listUserLimits((workspace.v1.WorkspaceOuterClass.ListUserLimitsRequest) request,
              (io.grpc.stub.StreamObserver<workspace.v1.WorkspaceOuterClass.ListUserLimitsResponse>) responseObserver);
          break;
        case METHODID_GET_USER_LIMIT:
          serviceImpl.getUserLimit((workspace.v1.WorkspaceOuterClass.GetUserLimitRequest) request,
              (io.grpc.stub.StreamObserver<workspace.v1.WorkspaceOuterClass.GetUserLimitResponse>) responseObserver);
          break;
        case METHODID_SET_USER_LIMIT:
          serviceImpl.setUserLimit((workspace.v1.WorkspaceOuterClass.SetUserLimitRequest) request,
              (io.grpc.stub.StreamObserver<workspace.v1.WorkspaceOuterClass.SetUserLimitResponse>) responseObserver);
          break;
        case METHODID_GET_WORKSPACE_INFO:
          serviceImpl.getWorkspaceInfo((workspace.v1.WorkspaceOuterClass.GetWorkspaceInfoRequest) request,
              (io.grpc.stub.StreamObserver<workspace.v1.WorkspaceOuterClass.GetWorkspaceInfoResponse>) responseObserver);
          break;
        case METHODID_LIST_WORKSPACE_MEMBERS:
          serviceImpl.listWorkspaceMembers((workspace.v1.WorkspaceOuterClass.ListWorkspaceMembersRequest) request,
              (io.grpc.stub.StreamObserver<workspace.v1.WorkspaceOuterClass.ListWorkspaceMembersResponse>) responseObserver);
          break;
        case METHODID_IS_WORKSPACE_MEMBER:
          serviceImpl.isWorkspaceMember((workspace.v1.WorkspaceOuterClass.IsWorkspaceMemberRequest) request,
              (io.grpc.stub.StreamObserver<workspace.v1.WorkspaceOuterClass.IsWorkspaceMemberResponse>) responseObserver);
          break;
        case METHODID_BATCH_GET_WORKSPACES:
          serviceImpl.batchGetWorkspaces((workspace.v1.WorkspaceOuterClass.BatchGetWorkspacesRequest) request,
              (io.grpc.stub.StreamObserver<workspace.v1.WorkspaceOuterClass.BatchGetWorkspacesResponse>) responseObserver);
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
          getListWorkspacesMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              workspace.v1.WorkspaceOuterClass.ListWorkspacesRequest,
              workspace.v1.WorkspaceOuterClass.ListWorkspacesResponse>(
                service, METHODID_LIST_WORKSPACES)))
        .addMethod(
          getGetMembershipMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              workspace.v1.WorkspaceOuterClass.GetMembershipRequest,
              workspace.v1.WorkspaceOuterClass.GetMembershipResponse>(
                service, METHODID_GET_MEMBERSHIP)))
        .addMethod(
          getCreateWorkspaceMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              workspace.v1.WorkspaceOuterClass.CreateWorkspaceRequest,
              workspace.v1.WorkspaceOuterClass.CreateWorkspaceResponse>(
                service, METHODID_CREATE_WORKSPACE)))
        .addMethod(
          getUpdateWorkspaceMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              workspace.v1.WorkspaceOuterClass.UpdateWorkspaceRequest,
              workspace.v1.WorkspaceOuterClass.UpdateWorkspaceResponse>(
                service, METHODID_UPDATE_WORKSPACE)))
        .addMethod(
          getDeleteWorkspaceMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              workspace.v1.WorkspaceOuterClass.DeleteWorkspaceRequest,
              workspace.v1.WorkspaceOuterClass.DeleteWorkspaceResponse>(
                service, METHODID_DELETE_WORKSPACE)))
        .addMethod(
          getResetWorkspaceMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              workspace.v1.WorkspaceOuterClass.ResetWorkspaceRequest,
              workspace.v1.WorkspaceOuterClass.ResetWorkspaceResponse>(
                service, METHODID_RESET_WORKSPACE)))
        .addMethod(
          getListMembersMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              workspace.v1.WorkspaceOuterClass.ListMembersRequest,
              workspace.v1.WorkspaceOuterClass.ListMembersResponse>(
                service, METHODID_LIST_MEMBERS)))
        .addMethod(
          getUpdateMemberRoleMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              workspace.v1.WorkspaceOuterClass.UpdateMemberRoleRequest,
              workspace.v1.WorkspaceOuterClass.UpdateMemberRoleResponse>(
                service, METHODID_UPDATE_MEMBER_ROLE)))
        .addMethod(
          getTransferOwnershipMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              workspace.v1.WorkspaceOuterClass.TransferOwnershipRequest,
              workspace.v1.WorkspaceOuterClass.TransferOwnershipResponse>(
                service, METHODID_TRANSFER_OWNERSHIP)))
        .addMethod(
          getRemoveMemberMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              workspace.v1.WorkspaceOuterClass.RemoveMemberRequest,
              workspace.v1.WorkspaceOuterClass.RemoveMemberResponse>(
                service, METHODID_REMOVE_MEMBER)))
        .addMethod(
          getLeaveWorkspaceMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              workspace.v1.WorkspaceOuterClass.LeaveWorkspaceRequest,
              workspace.v1.WorkspaceOuterClass.LeaveWorkspaceResponse>(
                service, METHODID_LEAVE_WORKSPACE)))
        .addMethod(
          getCreateInviteMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              workspace.v1.WorkspaceOuterClass.CreateInviteRequest,
              workspace.v1.WorkspaceOuterClass.CreateInviteResponse>(
                service, METHODID_CREATE_INVITE)))
        .addMethod(
          getListInvitesMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              workspace.v1.WorkspaceOuterClass.ListInvitesRequest,
              workspace.v1.WorkspaceOuterClass.ListInvitesResponse>(
                service, METHODID_LIST_INVITES)))
        .addMethod(
          getRevokeInviteMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              workspace.v1.WorkspaceOuterClass.RevokeInviteRequest,
              workspace.v1.WorkspaceOuterClass.RevokeInviteResponse>(
                service, METHODID_REVOKE_INVITE)))
        .addMethod(
          getResendInviteMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              workspace.v1.WorkspaceOuterClass.ResendInviteRequest,
              workspace.v1.WorkspaceOuterClass.ResendInviteResponse>(
                service, METHODID_RESEND_INVITE)))
        .addMethod(
          getAcceptInviteMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              workspace.v1.WorkspaceOuterClass.AcceptInviteRequest,
              workspace.v1.WorkspaceOuterClass.AcceptInviteResponse>(
                service, METHODID_ACCEPT_INVITE)))
        .addMethod(
          getGetWorkspaceLimitsMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              workspace.v1.WorkspaceOuterClass.GetWorkspaceLimitsRequest,
              workspace.v1.WorkspaceOuterClass.GetWorkspaceLimitsResponse>(
                service, METHODID_GET_WORKSPACE_LIMITS)))
        .addMethod(
          getSetWorkspaceLimitsMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              workspace.v1.WorkspaceOuterClass.SetWorkspaceLimitsRequest,
              workspace.v1.WorkspaceOuterClass.SetWorkspaceLimitsResponse>(
                service, METHODID_SET_WORKSPACE_LIMITS)))
        .addMethod(
          getListUserLimitsMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              workspace.v1.WorkspaceOuterClass.ListUserLimitsRequest,
              workspace.v1.WorkspaceOuterClass.ListUserLimitsResponse>(
                service, METHODID_LIST_USER_LIMITS)))
        .addMethod(
          getGetUserLimitMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              workspace.v1.WorkspaceOuterClass.GetUserLimitRequest,
              workspace.v1.WorkspaceOuterClass.GetUserLimitResponse>(
                service, METHODID_GET_USER_LIMIT)))
        .addMethod(
          getSetUserLimitMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              workspace.v1.WorkspaceOuterClass.SetUserLimitRequest,
              workspace.v1.WorkspaceOuterClass.SetUserLimitResponse>(
                service, METHODID_SET_USER_LIMIT)))
        .addMethod(
          getGetWorkspaceInfoMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              workspace.v1.WorkspaceOuterClass.GetWorkspaceInfoRequest,
              workspace.v1.WorkspaceOuterClass.GetWorkspaceInfoResponse>(
                service, METHODID_GET_WORKSPACE_INFO)))
        .addMethod(
          getListWorkspaceMembersMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              workspace.v1.WorkspaceOuterClass.ListWorkspaceMembersRequest,
              workspace.v1.WorkspaceOuterClass.ListWorkspaceMembersResponse>(
                service, METHODID_LIST_WORKSPACE_MEMBERS)))
        .addMethod(
          getIsWorkspaceMemberMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              workspace.v1.WorkspaceOuterClass.IsWorkspaceMemberRequest,
              workspace.v1.WorkspaceOuterClass.IsWorkspaceMemberResponse>(
                service, METHODID_IS_WORKSPACE_MEMBER)))
        .addMethod(
          getBatchGetWorkspacesMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              workspace.v1.WorkspaceOuterClass.BatchGetWorkspacesRequest,
              workspace.v1.WorkspaceOuterClass.BatchGetWorkspacesResponse>(
                service, METHODID_BATCH_GET_WORKSPACES)))
        .build();
  }

  private static abstract class WorkspaceServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    WorkspaceServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return workspace.v1.WorkspaceOuterClass.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("WorkspaceService");
    }
  }

  private static final class WorkspaceServiceFileDescriptorSupplier
      extends WorkspaceServiceBaseDescriptorSupplier {
    WorkspaceServiceFileDescriptorSupplier() {}
  }

  private static final class WorkspaceServiceMethodDescriptorSupplier
      extends WorkspaceServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final java.lang.String methodName;

    WorkspaceServiceMethodDescriptorSupplier(java.lang.String methodName) {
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
      synchronized (WorkspaceServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new WorkspaceServiceFileDescriptorSupplier())
              .addMethod(getListWorkspacesMethod())
              .addMethod(getGetMembershipMethod())
              .addMethod(getCreateWorkspaceMethod())
              .addMethod(getUpdateWorkspaceMethod())
              .addMethod(getDeleteWorkspaceMethod())
              .addMethod(getResetWorkspaceMethod())
              .addMethod(getListMembersMethod())
              .addMethod(getUpdateMemberRoleMethod())
              .addMethod(getTransferOwnershipMethod())
              .addMethod(getRemoveMemberMethod())
              .addMethod(getLeaveWorkspaceMethod())
              .addMethod(getCreateInviteMethod())
              .addMethod(getListInvitesMethod())
              .addMethod(getRevokeInviteMethod())
              .addMethod(getResendInviteMethod())
              .addMethod(getAcceptInviteMethod())
              .addMethod(getGetWorkspaceLimitsMethod())
              .addMethod(getSetWorkspaceLimitsMethod())
              .addMethod(getListUserLimitsMethod())
              .addMethod(getGetUserLimitMethod())
              .addMethod(getSetUserLimitMethod())
              .addMethod(getGetWorkspaceInfoMethod())
              .addMethod(getListWorkspaceMembersMethod())
              .addMethod(getIsWorkspaceMemberMethod())
              .addMethod(getBatchGetWorkspacesMethod())
              .build();
        }
      }
    }
    return result;
  }
}
