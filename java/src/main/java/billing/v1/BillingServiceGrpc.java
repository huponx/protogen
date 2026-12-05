package billing.v1;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 * <pre>
 * BillingService keeps the bills of a workspace (money to pay and money to collect), the recurring templates that
 * generate them, the payments (linked to Finance transactions) and the adjustments of the amount owed.
 * Codes are lowercase strings so that the stored value, the API and the web translation keys are the same:
 *   direction: payable | receivable          visibility: shared | personal
 *   discount kind: fixed | percent           recurrence unit: day | week | month | year
 *   status (derived): upcoming | due_today | overdue | partially_paid | settled | skipped | cancelled
 *   adjustment type: actual_billed | discount_percent | discount_fixed | surcharge | waiver | correction | reversal
 * Dates are YYYY-MM-DD. Errors carry a stable `reason` (see reasons.json of the service) and params.
 * </pre>
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.69.1)",
    comments = "Source: billing/v1/billing.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class BillingServiceGrpc {

  private BillingServiceGrpc() {}

  public static final java.lang.String SERVICE_NAME = "billing.v1.BillingService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<billing.v1.Billing.ListBillsRequest,
      billing.v1.Billing.ListBillsResponse> getListBillsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListBills",
      requestType = billing.v1.Billing.ListBillsRequest.class,
      responseType = billing.v1.Billing.ListBillsResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<billing.v1.Billing.ListBillsRequest,
      billing.v1.Billing.ListBillsResponse> getListBillsMethod() {
    io.grpc.MethodDescriptor<billing.v1.Billing.ListBillsRequest, billing.v1.Billing.ListBillsResponse> getListBillsMethod;
    if ((getListBillsMethod = BillingServiceGrpc.getListBillsMethod) == null) {
      synchronized (BillingServiceGrpc.class) {
        if ((getListBillsMethod = BillingServiceGrpc.getListBillsMethod) == null) {
          BillingServiceGrpc.getListBillsMethod = getListBillsMethod =
              io.grpc.MethodDescriptor.<billing.v1.Billing.ListBillsRequest, billing.v1.Billing.ListBillsResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListBills"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  billing.v1.Billing.ListBillsRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  billing.v1.Billing.ListBillsResponse.getDefaultInstance()))
              .setSchemaDescriptor(new BillingServiceMethodDescriptorSupplier("ListBills"))
              .build();
        }
      }
    }
    return getListBillsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<billing.v1.Billing.GetBillRequest,
      billing.v1.Billing.GetBillResponse> getGetBillMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetBill",
      requestType = billing.v1.Billing.GetBillRequest.class,
      responseType = billing.v1.Billing.GetBillResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<billing.v1.Billing.GetBillRequest,
      billing.v1.Billing.GetBillResponse> getGetBillMethod() {
    io.grpc.MethodDescriptor<billing.v1.Billing.GetBillRequest, billing.v1.Billing.GetBillResponse> getGetBillMethod;
    if ((getGetBillMethod = BillingServiceGrpc.getGetBillMethod) == null) {
      synchronized (BillingServiceGrpc.class) {
        if ((getGetBillMethod = BillingServiceGrpc.getGetBillMethod) == null) {
          BillingServiceGrpc.getGetBillMethod = getGetBillMethod =
              io.grpc.MethodDescriptor.<billing.v1.Billing.GetBillRequest, billing.v1.Billing.GetBillResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetBill"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  billing.v1.Billing.GetBillRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  billing.v1.Billing.GetBillResponse.getDefaultInstance()))
              .setSchemaDescriptor(new BillingServiceMethodDescriptorSupplier("GetBill"))
              .build();
        }
      }
    }
    return getGetBillMethod;
  }

  private static volatile io.grpc.MethodDescriptor<billing.v1.Billing.CreateBillRequest,
      billing.v1.Billing.CreateBillResponse> getCreateBillMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CreateBill",
      requestType = billing.v1.Billing.CreateBillRequest.class,
      responseType = billing.v1.Billing.CreateBillResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<billing.v1.Billing.CreateBillRequest,
      billing.v1.Billing.CreateBillResponse> getCreateBillMethod() {
    io.grpc.MethodDescriptor<billing.v1.Billing.CreateBillRequest, billing.v1.Billing.CreateBillResponse> getCreateBillMethod;
    if ((getCreateBillMethod = BillingServiceGrpc.getCreateBillMethod) == null) {
      synchronized (BillingServiceGrpc.class) {
        if ((getCreateBillMethod = BillingServiceGrpc.getCreateBillMethod) == null) {
          BillingServiceGrpc.getCreateBillMethod = getCreateBillMethod =
              io.grpc.MethodDescriptor.<billing.v1.Billing.CreateBillRequest, billing.v1.Billing.CreateBillResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CreateBill"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  billing.v1.Billing.CreateBillRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  billing.v1.Billing.CreateBillResponse.getDefaultInstance()))
              .setSchemaDescriptor(new BillingServiceMethodDescriptorSupplier("CreateBill"))
              .build();
        }
      }
    }
    return getCreateBillMethod;
  }

  private static volatile io.grpc.MethodDescriptor<billing.v1.Billing.UpdateBillItemsRequest,
      billing.v1.Billing.UpdateBillItemsResponse> getUpdateBillItemsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "UpdateBillItems",
      requestType = billing.v1.Billing.UpdateBillItemsRequest.class,
      responseType = billing.v1.Billing.UpdateBillItemsResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<billing.v1.Billing.UpdateBillItemsRequest,
      billing.v1.Billing.UpdateBillItemsResponse> getUpdateBillItemsMethod() {
    io.grpc.MethodDescriptor<billing.v1.Billing.UpdateBillItemsRequest, billing.v1.Billing.UpdateBillItemsResponse> getUpdateBillItemsMethod;
    if ((getUpdateBillItemsMethod = BillingServiceGrpc.getUpdateBillItemsMethod) == null) {
      synchronized (BillingServiceGrpc.class) {
        if ((getUpdateBillItemsMethod = BillingServiceGrpc.getUpdateBillItemsMethod) == null) {
          BillingServiceGrpc.getUpdateBillItemsMethod = getUpdateBillItemsMethod =
              io.grpc.MethodDescriptor.<billing.v1.Billing.UpdateBillItemsRequest, billing.v1.Billing.UpdateBillItemsResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UpdateBillItems"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  billing.v1.Billing.UpdateBillItemsRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  billing.v1.Billing.UpdateBillItemsResponse.getDefaultInstance()))
              .setSchemaDescriptor(new BillingServiceMethodDescriptorSupplier("UpdateBillItems"))
              .build();
        }
      }
    }
    return getUpdateBillItemsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<billing.v1.Billing.UpdateBillRequest,
      billing.v1.Billing.UpdateBillResponse> getUpdateBillMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "UpdateBill",
      requestType = billing.v1.Billing.UpdateBillRequest.class,
      responseType = billing.v1.Billing.UpdateBillResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<billing.v1.Billing.UpdateBillRequest,
      billing.v1.Billing.UpdateBillResponse> getUpdateBillMethod() {
    io.grpc.MethodDescriptor<billing.v1.Billing.UpdateBillRequest, billing.v1.Billing.UpdateBillResponse> getUpdateBillMethod;
    if ((getUpdateBillMethod = BillingServiceGrpc.getUpdateBillMethod) == null) {
      synchronized (BillingServiceGrpc.class) {
        if ((getUpdateBillMethod = BillingServiceGrpc.getUpdateBillMethod) == null) {
          BillingServiceGrpc.getUpdateBillMethod = getUpdateBillMethod =
              io.grpc.MethodDescriptor.<billing.v1.Billing.UpdateBillRequest, billing.v1.Billing.UpdateBillResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UpdateBill"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  billing.v1.Billing.UpdateBillRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  billing.v1.Billing.UpdateBillResponse.getDefaultInstance()))
              .setSchemaDescriptor(new BillingServiceMethodDescriptorSupplier("UpdateBill"))
              .build();
        }
      }
    }
    return getUpdateBillMethod;
  }

  private static volatile io.grpc.MethodDescriptor<billing.v1.Billing.SkipBillRequest,
      billing.v1.Billing.SkipBillResponse> getSkipBillMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "SkipBill",
      requestType = billing.v1.Billing.SkipBillRequest.class,
      responseType = billing.v1.Billing.SkipBillResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<billing.v1.Billing.SkipBillRequest,
      billing.v1.Billing.SkipBillResponse> getSkipBillMethod() {
    io.grpc.MethodDescriptor<billing.v1.Billing.SkipBillRequest, billing.v1.Billing.SkipBillResponse> getSkipBillMethod;
    if ((getSkipBillMethod = BillingServiceGrpc.getSkipBillMethod) == null) {
      synchronized (BillingServiceGrpc.class) {
        if ((getSkipBillMethod = BillingServiceGrpc.getSkipBillMethod) == null) {
          BillingServiceGrpc.getSkipBillMethod = getSkipBillMethod =
              io.grpc.MethodDescriptor.<billing.v1.Billing.SkipBillRequest, billing.v1.Billing.SkipBillResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "SkipBill"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  billing.v1.Billing.SkipBillRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  billing.v1.Billing.SkipBillResponse.getDefaultInstance()))
              .setSchemaDescriptor(new BillingServiceMethodDescriptorSupplier("SkipBill"))
              .build();
        }
      }
    }
    return getSkipBillMethod;
  }

  private static volatile io.grpc.MethodDescriptor<billing.v1.Billing.CancelBillRequest,
      billing.v1.Billing.CancelBillResponse> getCancelBillMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CancelBill",
      requestType = billing.v1.Billing.CancelBillRequest.class,
      responseType = billing.v1.Billing.CancelBillResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<billing.v1.Billing.CancelBillRequest,
      billing.v1.Billing.CancelBillResponse> getCancelBillMethod() {
    io.grpc.MethodDescriptor<billing.v1.Billing.CancelBillRequest, billing.v1.Billing.CancelBillResponse> getCancelBillMethod;
    if ((getCancelBillMethod = BillingServiceGrpc.getCancelBillMethod) == null) {
      synchronized (BillingServiceGrpc.class) {
        if ((getCancelBillMethod = BillingServiceGrpc.getCancelBillMethod) == null) {
          BillingServiceGrpc.getCancelBillMethod = getCancelBillMethod =
              io.grpc.MethodDescriptor.<billing.v1.Billing.CancelBillRequest, billing.v1.Billing.CancelBillResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CancelBill"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  billing.v1.Billing.CancelBillRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  billing.v1.Billing.CancelBillResponse.getDefaultInstance()))
              .setSchemaDescriptor(new BillingServiceMethodDescriptorSupplier("CancelBill"))
              .build();
        }
      }
    }
    return getCancelBillMethod;
  }

  private static volatile io.grpc.MethodDescriptor<billing.v1.Billing.TransferBillOwnerRequest,
      billing.v1.Billing.TransferBillOwnerResponse> getTransferBillOwnerMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "TransferBillOwner",
      requestType = billing.v1.Billing.TransferBillOwnerRequest.class,
      responseType = billing.v1.Billing.TransferBillOwnerResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<billing.v1.Billing.TransferBillOwnerRequest,
      billing.v1.Billing.TransferBillOwnerResponse> getTransferBillOwnerMethod() {
    io.grpc.MethodDescriptor<billing.v1.Billing.TransferBillOwnerRequest, billing.v1.Billing.TransferBillOwnerResponse> getTransferBillOwnerMethod;
    if ((getTransferBillOwnerMethod = BillingServiceGrpc.getTransferBillOwnerMethod) == null) {
      synchronized (BillingServiceGrpc.class) {
        if ((getTransferBillOwnerMethod = BillingServiceGrpc.getTransferBillOwnerMethod) == null) {
          BillingServiceGrpc.getTransferBillOwnerMethod = getTransferBillOwnerMethod =
              io.grpc.MethodDescriptor.<billing.v1.Billing.TransferBillOwnerRequest, billing.v1.Billing.TransferBillOwnerResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "TransferBillOwner"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  billing.v1.Billing.TransferBillOwnerRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  billing.v1.Billing.TransferBillOwnerResponse.getDefaultInstance()))
              .setSchemaDescriptor(new BillingServiceMethodDescriptorSupplier("TransferBillOwner"))
              .build();
        }
      }
    }
    return getTransferBillOwnerMethod;
  }

  private static volatile io.grpc.MethodDescriptor<billing.v1.Billing.CountOwnedBillsRequest,
      billing.v1.Billing.CountOwnedBillsResponse> getCountOwnedBillsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CountOwnedBills",
      requestType = billing.v1.Billing.CountOwnedBillsRequest.class,
      responseType = billing.v1.Billing.CountOwnedBillsResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<billing.v1.Billing.CountOwnedBillsRequest,
      billing.v1.Billing.CountOwnedBillsResponse> getCountOwnedBillsMethod() {
    io.grpc.MethodDescriptor<billing.v1.Billing.CountOwnedBillsRequest, billing.v1.Billing.CountOwnedBillsResponse> getCountOwnedBillsMethod;
    if ((getCountOwnedBillsMethod = BillingServiceGrpc.getCountOwnedBillsMethod) == null) {
      synchronized (BillingServiceGrpc.class) {
        if ((getCountOwnedBillsMethod = BillingServiceGrpc.getCountOwnedBillsMethod) == null) {
          BillingServiceGrpc.getCountOwnedBillsMethod = getCountOwnedBillsMethod =
              io.grpc.MethodDescriptor.<billing.v1.Billing.CountOwnedBillsRequest, billing.v1.Billing.CountOwnedBillsResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CountOwnedBills"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  billing.v1.Billing.CountOwnedBillsRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  billing.v1.Billing.CountOwnedBillsResponse.getDefaultInstance()))
              .setSchemaDescriptor(new BillingServiceMethodDescriptorSupplier("CountOwnedBills"))
              .build();
        }
      }
    }
    return getCountOwnedBillsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<billing.v1.Billing.ResetWorkspaceDataRequest,
      billing.v1.Billing.ResetWorkspaceDataResponse> getResetWorkspaceDataMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ResetWorkspaceData",
      requestType = billing.v1.Billing.ResetWorkspaceDataRequest.class,
      responseType = billing.v1.Billing.ResetWorkspaceDataResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<billing.v1.Billing.ResetWorkspaceDataRequest,
      billing.v1.Billing.ResetWorkspaceDataResponse> getResetWorkspaceDataMethod() {
    io.grpc.MethodDescriptor<billing.v1.Billing.ResetWorkspaceDataRequest, billing.v1.Billing.ResetWorkspaceDataResponse> getResetWorkspaceDataMethod;
    if ((getResetWorkspaceDataMethod = BillingServiceGrpc.getResetWorkspaceDataMethod) == null) {
      synchronized (BillingServiceGrpc.class) {
        if ((getResetWorkspaceDataMethod = BillingServiceGrpc.getResetWorkspaceDataMethod) == null) {
          BillingServiceGrpc.getResetWorkspaceDataMethod = getResetWorkspaceDataMethod =
              io.grpc.MethodDescriptor.<billing.v1.Billing.ResetWorkspaceDataRequest, billing.v1.Billing.ResetWorkspaceDataResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ResetWorkspaceData"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  billing.v1.Billing.ResetWorkspaceDataRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  billing.v1.Billing.ResetWorkspaceDataResponse.getDefaultInstance()))
              .setSchemaDescriptor(new BillingServiceMethodDescriptorSupplier("ResetWorkspaceData"))
              .build();
        }
      }
    }
    return getResetWorkspaceDataMethod;
  }

  private static volatile io.grpc.MethodDescriptor<billing.v1.Billing.RecordPaymentRequest,
      billing.v1.Billing.RecordPaymentResponse> getRecordPaymentMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "RecordPayment",
      requestType = billing.v1.Billing.RecordPaymentRequest.class,
      responseType = billing.v1.Billing.RecordPaymentResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<billing.v1.Billing.RecordPaymentRequest,
      billing.v1.Billing.RecordPaymentResponse> getRecordPaymentMethod() {
    io.grpc.MethodDescriptor<billing.v1.Billing.RecordPaymentRequest, billing.v1.Billing.RecordPaymentResponse> getRecordPaymentMethod;
    if ((getRecordPaymentMethod = BillingServiceGrpc.getRecordPaymentMethod) == null) {
      synchronized (BillingServiceGrpc.class) {
        if ((getRecordPaymentMethod = BillingServiceGrpc.getRecordPaymentMethod) == null) {
          BillingServiceGrpc.getRecordPaymentMethod = getRecordPaymentMethod =
              io.grpc.MethodDescriptor.<billing.v1.Billing.RecordPaymentRequest, billing.v1.Billing.RecordPaymentResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "RecordPayment"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  billing.v1.Billing.RecordPaymentRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  billing.v1.Billing.RecordPaymentResponse.getDefaultInstance()))
              .setSchemaDescriptor(new BillingServiceMethodDescriptorSupplier("RecordPayment"))
              .build();
        }
      }
    }
    return getRecordPaymentMethod;
  }

  private static volatile io.grpc.MethodDescriptor<billing.v1.Billing.VoidPaymentRequest,
      billing.v1.Billing.VoidPaymentResponse> getVoidPaymentMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "VoidPayment",
      requestType = billing.v1.Billing.VoidPaymentRequest.class,
      responseType = billing.v1.Billing.VoidPaymentResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<billing.v1.Billing.VoidPaymentRequest,
      billing.v1.Billing.VoidPaymentResponse> getVoidPaymentMethod() {
    io.grpc.MethodDescriptor<billing.v1.Billing.VoidPaymentRequest, billing.v1.Billing.VoidPaymentResponse> getVoidPaymentMethod;
    if ((getVoidPaymentMethod = BillingServiceGrpc.getVoidPaymentMethod) == null) {
      synchronized (BillingServiceGrpc.class) {
        if ((getVoidPaymentMethod = BillingServiceGrpc.getVoidPaymentMethod) == null) {
          BillingServiceGrpc.getVoidPaymentMethod = getVoidPaymentMethod =
              io.grpc.MethodDescriptor.<billing.v1.Billing.VoidPaymentRequest, billing.v1.Billing.VoidPaymentResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "VoidPayment"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  billing.v1.Billing.VoidPaymentRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  billing.v1.Billing.VoidPaymentResponse.getDefaultInstance()))
              .setSchemaDescriptor(new BillingServiceMethodDescriptorSupplier("VoidPayment"))
              .build();
        }
      }
    }
    return getVoidPaymentMethod;
  }

  private static volatile io.grpc.MethodDescriptor<billing.v1.Billing.ResolvePaymentRequest,
      billing.v1.Billing.ResolvePaymentResponse> getResolvePaymentMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ResolvePayment",
      requestType = billing.v1.Billing.ResolvePaymentRequest.class,
      responseType = billing.v1.Billing.ResolvePaymentResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<billing.v1.Billing.ResolvePaymentRequest,
      billing.v1.Billing.ResolvePaymentResponse> getResolvePaymentMethod() {
    io.grpc.MethodDescriptor<billing.v1.Billing.ResolvePaymentRequest, billing.v1.Billing.ResolvePaymentResponse> getResolvePaymentMethod;
    if ((getResolvePaymentMethod = BillingServiceGrpc.getResolvePaymentMethod) == null) {
      synchronized (BillingServiceGrpc.class) {
        if ((getResolvePaymentMethod = BillingServiceGrpc.getResolvePaymentMethod) == null) {
          BillingServiceGrpc.getResolvePaymentMethod = getResolvePaymentMethod =
              io.grpc.MethodDescriptor.<billing.v1.Billing.ResolvePaymentRequest, billing.v1.Billing.ResolvePaymentResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ResolvePayment"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  billing.v1.Billing.ResolvePaymentRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  billing.v1.Billing.ResolvePaymentResponse.getDefaultInstance()))
              .setSchemaDescriptor(new BillingServiceMethodDescriptorSupplier("ResolvePayment"))
              .build();
        }
      }
    }
    return getResolvePaymentMethod;
  }

  private static volatile io.grpc.MethodDescriptor<billing.v1.Billing.ListPaymentsRequest,
      billing.v1.Billing.ListPaymentsResponse> getListPaymentsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListPayments",
      requestType = billing.v1.Billing.ListPaymentsRequest.class,
      responseType = billing.v1.Billing.ListPaymentsResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<billing.v1.Billing.ListPaymentsRequest,
      billing.v1.Billing.ListPaymentsResponse> getListPaymentsMethod() {
    io.grpc.MethodDescriptor<billing.v1.Billing.ListPaymentsRequest, billing.v1.Billing.ListPaymentsResponse> getListPaymentsMethod;
    if ((getListPaymentsMethod = BillingServiceGrpc.getListPaymentsMethod) == null) {
      synchronized (BillingServiceGrpc.class) {
        if ((getListPaymentsMethod = BillingServiceGrpc.getListPaymentsMethod) == null) {
          BillingServiceGrpc.getListPaymentsMethod = getListPaymentsMethod =
              io.grpc.MethodDescriptor.<billing.v1.Billing.ListPaymentsRequest, billing.v1.Billing.ListPaymentsResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListPayments"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  billing.v1.Billing.ListPaymentsRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  billing.v1.Billing.ListPaymentsResponse.getDefaultInstance()))
              .setSchemaDescriptor(new BillingServiceMethodDescriptorSupplier("ListPayments"))
              .build();
        }
      }
    }
    return getListPaymentsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<billing.v1.Billing.AdjustBillRequest,
      billing.v1.Billing.AdjustBillResponse> getAdjustBillMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "AdjustBill",
      requestType = billing.v1.Billing.AdjustBillRequest.class,
      responseType = billing.v1.Billing.AdjustBillResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<billing.v1.Billing.AdjustBillRequest,
      billing.v1.Billing.AdjustBillResponse> getAdjustBillMethod() {
    io.grpc.MethodDescriptor<billing.v1.Billing.AdjustBillRequest, billing.v1.Billing.AdjustBillResponse> getAdjustBillMethod;
    if ((getAdjustBillMethod = BillingServiceGrpc.getAdjustBillMethod) == null) {
      synchronized (BillingServiceGrpc.class) {
        if ((getAdjustBillMethod = BillingServiceGrpc.getAdjustBillMethod) == null) {
          BillingServiceGrpc.getAdjustBillMethod = getAdjustBillMethod =
              io.grpc.MethodDescriptor.<billing.v1.Billing.AdjustBillRequest, billing.v1.Billing.AdjustBillResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "AdjustBill"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  billing.v1.Billing.AdjustBillRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  billing.v1.Billing.AdjustBillResponse.getDefaultInstance()))
              .setSchemaDescriptor(new BillingServiceMethodDescriptorSupplier("AdjustBill"))
              .build();
        }
      }
    }
    return getAdjustBillMethod;
  }

  private static volatile io.grpc.MethodDescriptor<billing.v1.Billing.ReverseAdjustmentRequest,
      billing.v1.Billing.ReverseAdjustmentResponse> getReverseAdjustmentMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ReverseAdjustment",
      requestType = billing.v1.Billing.ReverseAdjustmentRequest.class,
      responseType = billing.v1.Billing.ReverseAdjustmentResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<billing.v1.Billing.ReverseAdjustmentRequest,
      billing.v1.Billing.ReverseAdjustmentResponse> getReverseAdjustmentMethod() {
    io.grpc.MethodDescriptor<billing.v1.Billing.ReverseAdjustmentRequest, billing.v1.Billing.ReverseAdjustmentResponse> getReverseAdjustmentMethod;
    if ((getReverseAdjustmentMethod = BillingServiceGrpc.getReverseAdjustmentMethod) == null) {
      synchronized (BillingServiceGrpc.class) {
        if ((getReverseAdjustmentMethod = BillingServiceGrpc.getReverseAdjustmentMethod) == null) {
          BillingServiceGrpc.getReverseAdjustmentMethod = getReverseAdjustmentMethod =
              io.grpc.MethodDescriptor.<billing.v1.Billing.ReverseAdjustmentRequest, billing.v1.Billing.ReverseAdjustmentResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ReverseAdjustment"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  billing.v1.Billing.ReverseAdjustmentRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  billing.v1.Billing.ReverseAdjustmentResponse.getDefaultInstance()))
              .setSchemaDescriptor(new BillingServiceMethodDescriptorSupplier("ReverseAdjustment"))
              .build();
        }
      }
    }
    return getReverseAdjustmentMethod;
  }

  private static volatile io.grpc.MethodDescriptor<billing.v1.Billing.ListAdjustmentsRequest,
      billing.v1.Billing.ListAdjustmentsResponse> getListAdjustmentsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListAdjustments",
      requestType = billing.v1.Billing.ListAdjustmentsRequest.class,
      responseType = billing.v1.Billing.ListAdjustmentsResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<billing.v1.Billing.ListAdjustmentsRequest,
      billing.v1.Billing.ListAdjustmentsResponse> getListAdjustmentsMethod() {
    io.grpc.MethodDescriptor<billing.v1.Billing.ListAdjustmentsRequest, billing.v1.Billing.ListAdjustmentsResponse> getListAdjustmentsMethod;
    if ((getListAdjustmentsMethod = BillingServiceGrpc.getListAdjustmentsMethod) == null) {
      synchronized (BillingServiceGrpc.class) {
        if ((getListAdjustmentsMethod = BillingServiceGrpc.getListAdjustmentsMethod) == null) {
          BillingServiceGrpc.getListAdjustmentsMethod = getListAdjustmentsMethod =
              io.grpc.MethodDescriptor.<billing.v1.Billing.ListAdjustmentsRequest, billing.v1.Billing.ListAdjustmentsResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListAdjustments"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  billing.v1.Billing.ListAdjustmentsRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  billing.v1.Billing.ListAdjustmentsResponse.getDefaultInstance()))
              .setSchemaDescriptor(new BillingServiceMethodDescriptorSupplier("ListAdjustments"))
              .build();
        }
      }
    }
    return getListAdjustmentsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<billing.v1.Billing.ListPaymentOperationsRequest,
      billing.v1.Billing.ListPaymentOperationsResponse> getListPaymentOperationsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListPaymentOperations",
      requestType = billing.v1.Billing.ListPaymentOperationsRequest.class,
      responseType = billing.v1.Billing.ListPaymentOperationsResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<billing.v1.Billing.ListPaymentOperationsRequest,
      billing.v1.Billing.ListPaymentOperationsResponse> getListPaymentOperationsMethod() {
    io.grpc.MethodDescriptor<billing.v1.Billing.ListPaymentOperationsRequest, billing.v1.Billing.ListPaymentOperationsResponse> getListPaymentOperationsMethod;
    if ((getListPaymentOperationsMethod = BillingServiceGrpc.getListPaymentOperationsMethod) == null) {
      synchronized (BillingServiceGrpc.class) {
        if ((getListPaymentOperationsMethod = BillingServiceGrpc.getListPaymentOperationsMethod) == null) {
          BillingServiceGrpc.getListPaymentOperationsMethod = getListPaymentOperationsMethod =
              io.grpc.MethodDescriptor.<billing.v1.Billing.ListPaymentOperationsRequest, billing.v1.Billing.ListPaymentOperationsResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListPaymentOperations"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  billing.v1.Billing.ListPaymentOperationsRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  billing.v1.Billing.ListPaymentOperationsResponse.getDefaultInstance()))
              .setSchemaDescriptor(new BillingServiceMethodDescriptorSupplier("ListPaymentOperations"))
              .build();
        }
      }
    }
    return getListPaymentOperationsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<billing.v1.Billing.ListReviewsRequest,
      billing.v1.Billing.ListReviewsResponse> getListReviewsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListReviews",
      requestType = billing.v1.Billing.ListReviewsRequest.class,
      responseType = billing.v1.Billing.ListReviewsResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<billing.v1.Billing.ListReviewsRequest,
      billing.v1.Billing.ListReviewsResponse> getListReviewsMethod() {
    io.grpc.MethodDescriptor<billing.v1.Billing.ListReviewsRequest, billing.v1.Billing.ListReviewsResponse> getListReviewsMethod;
    if ((getListReviewsMethod = BillingServiceGrpc.getListReviewsMethod) == null) {
      synchronized (BillingServiceGrpc.class) {
        if ((getListReviewsMethod = BillingServiceGrpc.getListReviewsMethod) == null) {
          BillingServiceGrpc.getListReviewsMethod = getListReviewsMethod =
              io.grpc.MethodDescriptor.<billing.v1.Billing.ListReviewsRequest, billing.v1.Billing.ListReviewsResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListReviews"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  billing.v1.Billing.ListReviewsRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  billing.v1.Billing.ListReviewsResponse.getDefaultInstance()))
              .setSchemaDescriptor(new BillingServiceMethodDescriptorSupplier("ListReviews"))
              .build();
        }
      }
    }
    return getListReviewsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<billing.v1.Billing.ListTemplatesRequest,
      billing.v1.Billing.ListTemplatesResponse> getListTemplatesMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListTemplates",
      requestType = billing.v1.Billing.ListTemplatesRequest.class,
      responseType = billing.v1.Billing.ListTemplatesResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<billing.v1.Billing.ListTemplatesRequest,
      billing.v1.Billing.ListTemplatesResponse> getListTemplatesMethod() {
    io.grpc.MethodDescriptor<billing.v1.Billing.ListTemplatesRequest, billing.v1.Billing.ListTemplatesResponse> getListTemplatesMethod;
    if ((getListTemplatesMethod = BillingServiceGrpc.getListTemplatesMethod) == null) {
      synchronized (BillingServiceGrpc.class) {
        if ((getListTemplatesMethod = BillingServiceGrpc.getListTemplatesMethod) == null) {
          BillingServiceGrpc.getListTemplatesMethod = getListTemplatesMethod =
              io.grpc.MethodDescriptor.<billing.v1.Billing.ListTemplatesRequest, billing.v1.Billing.ListTemplatesResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListTemplates"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  billing.v1.Billing.ListTemplatesRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  billing.v1.Billing.ListTemplatesResponse.getDefaultInstance()))
              .setSchemaDescriptor(new BillingServiceMethodDescriptorSupplier("ListTemplates"))
              .build();
        }
      }
    }
    return getListTemplatesMethod;
  }

  private static volatile io.grpc.MethodDescriptor<billing.v1.Billing.GetTemplateRequest,
      billing.v1.Billing.GetTemplateResponse> getGetTemplateMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetTemplate",
      requestType = billing.v1.Billing.GetTemplateRequest.class,
      responseType = billing.v1.Billing.GetTemplateResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<billing.v1.Billing.GetTemplateRequest,
      billing.v1.Billing.GetTemplateResponse> getGetTemplateMethod() {
    io.grpc.MethodDescriptor<billing.v1.Billing.GetTemplateRequest, billing.v1.Billing.GetTemplateResponse> getGetTemplateMethod;
    if ((getGetTemplateMethod = BillingServiceGrpc.getGetTemplateMethod) == null) {
      synchronized (BillingServiceGrpc.class) {
        if ((getGetTemplateMethod = BillingServiceGrpc.getGetTemplateMethod) == null) {
          BillingServiceGrpc.getGetTemplateMethod = getGetTemplateMethod =
              io.grpc.MethodDescriptor.<billing.v1.Billing.GetTemplateRequest, billing.v1.Billing.GetTemplateResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetTemplate"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  billing.v1.Billing.GetTemplateRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  billing.v1.Billing.GetTemplateResponse.getDefaultInstance()))
              .setSchemaDescriptor(new BillingServiceMethodDescriptorSupplier("GetTemplate"))
              .build();
        }
      }
    }
    return getGetTemplateMethod;
  }

  private static volatile io.grpc.MethodDescriptor<billing.v1.Billing.CreateTemplateRequest,
      billing.v1.Billing.CreateTemplateResponse> getCreateTemplateMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CreateTemplate",
      requestType = billing.v1.Billing.CreateTemplateRequest.class,
      responseType = billing.v1.Billing.CreateTemplateResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<billing.v1.Billing.CreateTemplateRequest,
      billing.v1.Billing.CreateTemplateResponse> getCreateTemplateMethod() {
    io.grpc.MethodDescriptor<billing.v1.Billing.CreateTemplateRequest, billing.v1.Billing.CreateTemplateResponse> getCreateTemplateMethod;
    if ((getCreateTemplateMethod = BillingServiceGrpc.getCreateTemplateMethod) == null) {
      synchronized (BillingServiceGrpc.class) {
        if ((getCreateTemplateMethod = BillingServiceGrpc.getCreateTemplateMethod) == null) {
          BillingServiceGrpc.getCreateTemplateMethod = getCreateTemplateMethod =
              io.grpc.MethodDescriptor.<billing.v1.Billing.CreateTemplateRequest, billing.v1.Billing.CreateTemplateResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CreateTemplate"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  billing.v1.Billing.CreateTemplateRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  billing.v1.Billing.CreateTemplateResponse.getDefaultInstance()))
              .setSchemaDescriptor(new BillingServiceMethodDescriptorSupplier("CreateTemplate"))
              .build();
        }
      }
    }
    return getCreateTemplateMethod;
  }

  private static volatile io.grpc.MethodDescriptor<billing.v1.Billing.UpdateTemplateRequest,
      billing.v1.Billing.UpdateTemplateResponse> getUpdateTemplateMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "UpdateTemplate",
      requestType = billing.v1.Billing.UpdateTemplateRequest.class,
      responseType = billing.v1.Billing.UpdateTemplateResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<billing.v1.Billing.UpdateTemplateRequest,
      billing.v1.Billing.UpdateTemplateResponse> getUpdateTemplateMethod() {
    io.grpc.MethodDescriptor<billing.v1.Billing.UpdateTemplateRequest, billing.v1.Billing.UpdateTemplateResponse> getUpdateTemplateMethod;
    if ((getUpdateTemplateMethod = BillingServiceGrpc.getUpdateTemplateMethod) == null) {
      synchronized (BillingServiceGrpc.class) {
        if ((getUpdateTemplateMethod = BillingServiceGrpc.getUpdateTemplateMethod) == null) {
          BillingServiceGrpc.getUpdateTemplateMethod = getUpdateTemplateMethod =
              io.grpc.MethodDescriptor.<billing.v1.Billing.UpdateTemplateRequest, billing.v1.Billing.UpdateTemplateResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UpdateTemplate"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  billing.v1.Billing.UpdateTemplateRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  billing.v1.Billing.UpdateTemplateResponse.getDefaultInstance()))
              .setSchemaDescriptor(new BillingServiceMethodDescriptorSupplier("UpdateTemplate"))
              .build();
        }
      }
    }
    return getUpdateTemplateMethod;
  }

  private static volatile io.grpc.MethodDescriptor<billing.v1.Billing.PauseTemplateRequest,
      billing.v1.Billing.PauseTemplateResponse> getPauseTemplateMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "PauseTemplate",
      requestType = billing.v1.Billing.PauseTemplateRequest.class,
      responseType = billing.v1.Billing.PauseTemplateResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<billing.v1.Billing.PauseTemplateRequest,
      billing.v1.Billing.PauseTemplateResponse> getPauseTemplateMethod() {
    io.grpc.MethodDescriptor<billing.v1.Billing.PauseTemplateRequest, billing.v1.Billing.PauseTemplateResponse> getPauseTemplateMethod;
    if ((getPauseTemplateMethod = BillingServiceGrpc.getPauseTemplateMethod) == null) {
      synchronized (BillingServiceGrpc.class) {
        if ((getPauseTemplateMethod = BillingServiceGrpc.getPauseTemplateMethod) == null) {
          BillingServiceGrpc.getPauseTemplateMethod = getPauseTemplateMethod =
              io.grpc.MethodDescriptor.<billing.v1.Billing.PauseTemplateRequest, billing.v1.Billing.PauseTemplateResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "PauseTemplate"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  billing.v1.Billing.PauseTemplateRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  billing.v1.Billing.PauseTemplateResponse.getDefaultInstance()))
              .setSchemaDescriptor(new BillingServiceMethodDescriptorSupplier("PauseTemplate"))
              .build();
        }
      }
    }
    return getPauseTemplateMethod;
  }

  private static volatile io.grpc.MethodDescriptor<billing.v1.Billing.ResumeTemplateRequest,
      billing.v1.Billing.ResumeTemplateResponse> getResumeTemplateMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ResumeTemplate",
      requestType = billing.v1.Billing.ResumeTemplateRequest.class,
      responseType = billing.v1.Billing.ResumeTemplateResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<billing.v1.Billing.ResumeTemplateRequest,
      billing.v1.Billing.ResumeTemplateResponse> getResumeTemplateMethod() {
    io.grpc.MethodDescriptor<billing.v1.Billing.ResumeTemplateRequest, billing.v1.Billing.ResumeTemplateResponse> getResumeTemplateMethod;
    if ((getResumeTemplateMethod = BillingServiceGrpc.getResumeTemplateMethod) == null) {
      synchronized (BillingServiceGrpc.class) {
        if ((getResumeTemplateMethod = BillingServiceGrpc.getResumeTemplateMethod) == null) {
          BillingServiceGrpc.getResumeTemplateMethod = getResumeTemplateMethod =
              io.grpc.MethodDescriptor.<billing.v1.Billing.ResumeTemplateRequest, billing.v1.Billing.ResumeTemplateResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ResumeTemplate"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  billing.v1.Billing.ResumeTemplateRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  billing.v1.Billing.ResumeTemplateResponse.getDefaultInstance()))
              .setSchemaDescriptor(new BillingServiceMethodDescriptorSupplier("ResumeTemplate"))
              .build();
        }
      }
    }
    return getResumeTemplateMethod;
  }

  private static volatile io.grpc.MethodDescriptor<billing.v1.Billing.EndTemplateRequest,
      billing.v1.Billing.EndTemplateResponse> getEndTemplateMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "EndTemplate",
      requestType = billing.v1.Billing.EndTemplateRequest.class,
      responseType = billing.v1.Billing.EndTemplateResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<billing.v1.Billing.EndTemplateRequest,
      billing.v1.Billing.EndTemplateResponse> getEndTemplateMethod() {
    io.grpc.MethodDescriptor<billing.v1.Billing.EndTemplateRequest, billing.v1.Billing.EndTemplateResponse> getEndTemplateMethod;
    if ((getEndTemplateMethod = BillingServiceGrpc.getEndTemplateMethod) == null) {
      synchronized (BillingServiceGrpc.class) {
        if ((getEndTemplateMethod = BillingServiceGrpc.getEndTemplateMethod) == null) {
          BillingServiceGrpc.getEndTemplateMethod = getEndTemplateMethod =
              io.grpc.MethodDescriptor.<billing.v1.Billing.EndTemplateRequest, billing.v1.Billing.EndTemplateResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "EndTemplate"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  billing.v1.Billing.EndTemplateRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  billing.v1.Billing.EndTemplateResponse.getDefaultInstance()))
              .setSchemaDescriptor(new BillingServiceMethodDescriptorSupplier("EndTemplate"))
              .build();
        }
      }
    }
    return getEndTemplateMethod;
  }

  private static volatile io.grpc.MethodDescriptor<billing.v1.Billing.TransferTemplateOwnerRequest,
      billing.v1.Billing.TransferTemplateOwnerResponse> getTransferTemplateOwnerMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "TransferTemplateOwner",
      requestType = billing.v1.Billing.TransferTemplateOwnerRequest.class,
      responseType = billing.v1.Billing.TransferTemplateOwnerResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<billing.v1.Billing.TransferTemplateOwnerRequest,
      billing.v1.Billing.TransferTemplateOwnerResponse> getTransferTemplateOwnerMethod() {
    io.grpc.MethodDescriptor<billing.v1.Billing.TransferTemplateOwnerRequest, billing.v1.Billing.TransferTemplateOwnerResponse> getTransferTemplateOwnerMethod;
    if ((getTransferTemplateOwnerMethod = BillingServiceGrpc.getTransferTemplateOwnerMethod) == null) {
      synchronized (BillingServiceGrpc.class) {
        if ((getTransferTemplateOwnerMethod = BillingServiceGrpc.getTransferTemplateOwnerMethod) == null) {
          BillingServiceGrpc.getTransferTemplateOwnerMethod = getTransferTemplateOwnerMethod =
              io.grpc.MethodDescriptor.<billing.v1.Billing.TransferTemplateOwnerRequest, billing.v1.Billing.TransferTemplateOwnerResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "TransferTemplateOwner"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  billing.v1.Billing.TransferTemplateOwnerRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  billing.v1.Billing.TransferTemplateOwnerResponse.getDefaultInstance()))
              .setSchemaDescriptor(new BillingServiceMethodDescriptorSupplier("TransferTemplateOwner"))
              .build();
        }
      }
    }
    return getTransferTemplateOwnerMethod;
  }

  private static volatile io.grpc.MethodDescriptor<billing.v1.Billing.GetOverviewRequest,
      billing.v1.Billing.GetOverviewResponse> getGetOverviewMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetOverview",
      requestType = billing.v1.Billing.GetOverviewRequest.class,
      responseType = billing.v1.Billing.GetOverviewResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<billing.v1.Billing.GetOverviewRequest,
      billing.v1.Billing.GetOverviewResponse> getGetOverviewMethod() {
    io.grpc.MethodDescriptor<billing.v1.Billing.GetOverviewRequest, billing.v1.Billing.GetOverviewResponse> getGetOverviewMethod;
    if ((getGetOverviewMethod = BillingServiceGrpc.getGetOverviewMethod) == null) {
      synchronized (BillingServiceGrpc.class) {
        if ((getGetOverviewMethod = BillingServiceGrpc.getGetOverviewMethod) == null) {
          BillingServiceGrpc.getGetOverviewMethod = getGetOverviewMethod =
              io.grpc.MethodDescriptor.<billing.v1.Billing.GetOverviewRequest, billing.v1.Billing.GetOverviewResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetOverview"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  billing.v1.Billing.GetOverviewRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  billing.v1.Billing.GetOverviewResponse.getDefaultInstance()))
              .setSchemaDescriptor(new BillingServiceMethodDescriptorSupplier("GetOverview"))
              .build();
        }
      }
    }
    return getGetOverviewMethod;
  }

  private static volatile io.grpc.MethodDescriptor<billing.v1.Billing.ListActivityRequest,
      billing.v1.Billing.ListActivityResponse> getListActivityMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListActivity",
      requestType = billing.v1.Billing.ListActivityRequest.class,
      responseType = billing.v1.Billing.ListActivityResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<billing.v1.Billing.ListActivityRequest,
      billing.v1.Billing.ListActivityResponse> getListActivityMethod() {
    io.grpc.MethodDescriptor<billing.v1.Billing.ListActivityRequest, billing.v1.Billing.ListActivityResponse> getListActivityMethod;
    if ((getListActivityMethod = BillingServiceGrpc.getListActivityMethod) == null) {
      synchronized (BillingServiceGrpc.class) {
        if ((getListActivityMethod = BillingServiceGrpc.getListActivityMethod) == null) {
          BillingServiceGrpc.getListActivityMethod = getListActivityMethod =
              io.grpc.MethodDescriptor.<billing.v1.Billing.ListActivityRequest, billing.v1.Billing.ListActivityResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListActivity"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  billing.v1.Billing.ListActivityRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  billing.v1.Billing.ListActivityResponse.getDefaultInstance()))
              .setSchemaDescriptor(new BillingServiceMethodDescriptorSupplier("ListActivity"))
              .build();
        }
      }
    }
    return getListActivityMethod;
  }

  private static volatile io.grpc.MethodDescriptor<billing.v1.Billing.GetReportRequest,
      billing.v1.Billing.GetReportResponse> getGetReportMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetReport",
      requestType = billing.v1.Billing.GetReportRequest.class,
      responseType = billing.v1.Billing.GetReportResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<billing.v1.Billing.GetReportRequest,
      billing.v1.Billing.GetReportResponse> getGetReportMethod() {
    io.grpc.MethodDescriptor<billing.v1.Billing.GetReportRequest, billing.v1.Billing.GetReportResponse> getGetReportMethod;
    if ((getGetReportMethod = BillingServiceGrpc.getGetReportMethod) == null) {
      synchronized (BillingServiceGrpc.class) {
        if ((getGetReportMethod = BillingServiceGrpc.getGetReportMethod) == null) {
          BillingServiceGrpc.getGetReportMethod = getGetReportMethod =
              io.grpc.MethodDescriptor.<billing.v1.Billing.GetReportRequest, billing.v1.Billing.GetReportResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetReport"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  billing.v1.Billing.GetReportRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  billing.v1.Billing.GetReportResponse.getDefaultInstance()))
              .setSchemaDescriptor(new BillingServiceMethodDescriptorSupplier("GetReport"))
              .build();
        }
      }
    }
    return getGetReportMethod;
  }

  private static volatile io.grpc.MethodDescriptor<billing.v1.Billing.StreamEventsRequest,
      billing.v1.Billing.StreamEventsResponse> getStreamEventsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "StreamEvents",
      requestType = billing.v1.Billing.StreamEventsRequest.class,
      responseType = billing.v1.Billing.StreamEventsResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.SERVER_STREAMING)
  public static io.grpc.MethodDescriptor<billing.v1.Billing.StreamEventsRequest,
      billing.v1.Billing.StreamEventsResponse> getStreamEventsMethod() {
    io.grpc.MethodDescriptor<billing.v1.Billing.StreamEventsRequest, billing.v1.Billing.StreamEventsResponse> getStreamEventsMethod;
    if ((getStreamEventsMethod = BillingServiceGrpc.getStreamEventsMethod) == null) {
      synchronized (BillingServiceGrpc.class) {
        if ((getStreamEventsMethod = BillingServiceGrpc.getStreamEventsMethod) == null) {
          BillingServiceGrpc.getStreamEventsMethod = getStreamEventsMethod =
              io.grpc.MethodDescriptor.<billing.v1.Billing.StreamEventsRequest, billing.v1.Billing.StreamEventsResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.SERVER_STREAMING)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "StreamEvents"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  billing.v1.Billing.StreamEventsRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  billing.v1.Billing.StreamEventsResponse.getDefaultInstance()))
              .setSchemaDescriptor(new BillingServiceMethodDescriptorSupplier("StreamEvents"))
              .build();
        }
      }
    }
    return getStreamEventsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<billing.v1.Billing.GetSettingsRequest,
      billing.v1.Billing.GetSettingsResponse> getGetSettingsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetSettings",
      requestType = billing.v1.Billing.GetSettingsRequest.class,
      responseType = billing.v1.Billing.GetSettingsResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<billing.v1.Billing.GetSettingsRequest,
      billing.v1.Billing.GetSettingsResponse> getGetSettingsMethod() {
    io.grpc.MethodDescriptor<billing.v1.Billing.GetSettingsRequest, billing.v1.Billing.GetSettingsResponse> getGetSettingsMethod;
    if ((getGetSettingsMethod = BillingServiceGrpc.getGetSettingsMethod) == null) {
      synchronized (BillingServiceGrpc.class) {
        if ((getGetSettingsMethod = BillingServiceGrpc.getGetSettingsMethod) == null) {
          BillingServiceGrpc.getGetSettingsMethod = getGetSettingsMethod =
              io.grpc.MethodDescriptor.<billing.v1.Billing.GetSettingsRequest, billing.v1.Billing.GetSettingsResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetSettings"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  billing.v1.Billing.GetSettingsRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  billing.v1.Billing.GetSettingsResponse.getDefaultInstance()))
              .setSchemaDescriptor(new BillingServiceMethodDescriptorSupplier("GetSettings"))
              .build();
        }
      }
    }
    return getGetSettingsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<billing.v1.Billing.UpdateSettingsRequest,
      billing.v1.Billing.UpdateSettingsResponse> getUpdateSettingsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "UpdateSettings",
      requestType = billing.v1.Billing.UpdateSettingsRequest.class,
      responseType = billing.v1.Billing.UpdateSettingsResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<billing.v1.Billing.UpdateSettingsRequest,
      billing.v1.Billing.UpdateSettingsResponse> getUpdateSettingsMethod() {
    io.grpc.MethodDescriptor<billing.v1.Billing.UpdateSettingsRequest, billing.v1.Billing.UpdateSettingsResponse> getUpdateSettingsMethod;
    if ((getUpdateSettingsMethod = BillingServiceGrpc.getUpdateSettingsMethod) == null) {
      synchronized (BillingServiceGrpc.class) {
        if ((getUpdateSettingsMethod = BillingServiceGrpc.getUpdateSettingsMethod) == null) {
          BillingServiceGrpc.getUpdateSettingsMethod = getUpdateSettingsMethod =
              io.grpc.MethodDescriptor.<billing.v1.Billing.UpdateSettingsRequest, billing.v1.Billing.UpdateSettingsResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UpdateSettings"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  billing.v1.Billing.UpdateSettingsRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  billing.v1.Billing.UpdateSettingsResponse.getDefaultInstance()))
              .setSchemaDescriptor(new BillingServiceMethodDescriptorSupplier("UpdateSettings"))
              .build();
        }
      }
    }
    return getUpdateSettingsMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static BillingServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<BillingServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<BillingServiceStub>() {
        @java.lang.Override
        public BillingServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new BillingServiceStub(channel, callOptions);
        }
      };
    return BillingServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static BillingServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<BillingServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<BillingServiceBlockingStub>() {
        @java.lang.Override
        public BillingServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new BillingServiceBlockingStub(channel, callOptions);
        }
      };
    return BillingServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static BillingServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<BillingServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<BillingServiceFutureStub>() {
        @java.lang.Override
        public BillingServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new BillingServiceFutureStub(channel, callOptions);
        }
      };
    return BillingServiceFutureStub.newStub(factory, channel);
  }

  /**
   * <pre>
   * BillingService keeps the bills of a workspace (money to pay and money to collect), the recurring templates that
   * generate them, the payments (linked to Finance transactions) and the adjustments of the amount owed.
   * Codes are lowercase strings so that the stored value, the API and the web translation keys are the same:
   *   direction: payable | receivable          visibility: shared | personal
   *   discount kind: fixed | percent           recurrence unit: day | week | month | year
   *   status (derived): upcoming | due_today | overdue | partially_paid | settled | skipped | cancelled
   *   adjustment type: actual_billed | discount_percent | discount_fixed | surcharge | waiver | correction | reversal
   * Dates are YYYY-MM-DD. Errors carry a stable `reason` (see reasons.json of the service) and params.
   * </pre>
   */
  public interface AsyncService {

    /**
     * <pre>
     * ListBills: Lists the bills the caller may see (personal bills only for their owner), filtered and sorted. Permission: billing:bill:read.
     * </pre>
     */
    default void listBills(billing.v1.Billing.ListBillsRequest request,
        io.grpc.stub.StreamObserver<billing.v1.Billing.ListBillsResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListBillsMethod(), responseObserver);
    }

    /**
     * <pre>
     * GetBill: Returns one bill with its payments, adjustments, operations and what needs attention. Permission: billing:bill:read.
     * </pre>
     */
    default void getBill(billing.v1.Billing.GetBillRequest request,
        io.grpc.stub.StreamObserver<billing.v1.Billing.GetBillResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetBillMethod(), responseObserver);
    }

    /**
     * <pre>
     * CreateBill: Creates a one-time bill. Permission: billing:bill:write.
     * </pre>
     */
    default void createBill(billing.v1.Billing.CreateBillRequest request,
        io.grpc.stub.StreamObserver<billing.v1.Billing.CreateBillResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCreateBillMethod(), responseObserver);
    }

    /**
     * <pre>
     * UpdateBillItems: Replaces the line items of a bill that has no payment and no operation in flight; the amount follows the new total through a correction. Permission: billing:bill:write.
     * </pre>
     */
    default void updateBillItems(billing.v1.Billing.UpdateBillItemsRequest request,
        io.grpc.stub.StreamObserver<billing.v1.Billing.UpdateBillItemsResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUpdateBillItemsMethod(), responseObserver);
    }

    /**
     * <pre>
     * UpdateBill: Changes name, note, category, counterparty, assignee, dates and (by the owner) visibility; never the amount. Permission: billing:bill:write.
     * </pre>
     */
    default void updateBill(billing.v1.Billing.UpdateBillRequest request,
        io.grpc.stub.StreamObserver<billing.v1.Billing.UpdateBillResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUpdateBillMethod(), responseObserver);
    }

    /**
     * <pre>
     * SkipBill: Skips or un-skips a period (no valid payment, no operation in flight). Permission: billing:bill:write.
     * </pre>
     */
    default void skipBill(billing.v1.Billing.SkipBillRequest request,
        io.grpc.stub.StreamObserver<billing.v1.Billing.SkipBillResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getSkipBillMethod(), responseObserver);
    }

    /**
     * <pre>
     * CancelBill: Cancels a bill with a reason; irreversible; no valid payment may remain. Permission: billing:bill:write.
     * </pre>
     */
    default void cancelBill(billing.v1.Billing.CancelBillRequest request,
        io.grpc.stub.StreamObserver<billing.v1.Billing.CancelBillResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCancelBillMethod(), responseObserver);
    }

    /**
     * <pre>
     * TransferBillOwner: Hands a shared bill to another member. Permission: billing:bill:write.
     * </pre>
     */
    default void transferBillOwner(billing.v1.Billing.TransferBillOwnerRequest request,
        io.grpc.stub.StreamObserver<billing.v1.Billing.TransferBillOwnerResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getTransferBillOwnerMethod(), responseObserver);
    }

    /**
     * <pre>
     * CountOwnedBills: How many shared bills and templates a member still owns (blocks leaving the workspace). Permission: billing:member:read.
     * </pre>
     */
    default void countOwnedBills(billing.v1.Billing.CountOwnedBillsRequest request,
        io.grpc.stub.StreamObserver<billing.v1.Billing.CountOwnedBillsResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCountOwnedBillsMethod(), responseObserver);
    }

    /**
     * <pre>
     * ResetWorkspaceData: Deletes every bill, payment, adjustment and template of a personal workspace. Internal (no gateway route): called by the workspace service. Idempotent. Permission: billing:workspace:reset.
     * </pre>
     */
    default void resetWorkspaceData(billing.v1.Billing.ResetWorkspaceDataRequest request,
        io.grpc.stub.StreamObserver<billing.v1.Billing.ResetWorkspaceDataResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getResetWorkspaceDataMethod(), responseObserver);
    }

    /**
     * <pre>
     * RecordPayment: Records a payment (saga with Finance when an account is given), optionally with a payment-level discount. Permission: billing:bill:write.
     * </pre>
     */
    default void recordPayment(billing.v1.Billing.RecordPaymentRequest request,
        io.grpc.stub.StreamObserver<billing.v1.Billing.RecordPaymentResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getRecordPaymentMethod(), responseObserver);
    }

    /**
     * <pre>
     * VoidPayment: Voids a payment (and the Finance transaction) and reverses its discount. Permission: billing:bill:write.
     * </pre>
     */
    default void voidPayment(billing.v1.Billing.VoidPaymentRequest request,
        io.grpc.stub.StreamObserver<billing.v1.Billing.VoidPaymentResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getVoidPaymentMethod(), responseObserver);
    }

    /**
     * <pre>
     * ResolvePayment: Accepts or rejects a payment Finance restored but Bill could not take back by itself. Permission: billing:bill:write.
     * </pre>
     */
    default void resolvePayment(billing.v1.Billing.ResolvePaymentRequest request,
        io.grpc.stub.StreamObserver<billing.v1.Billing.ResolvePaymentResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getResolvePaymentMethod(), responseObserver);
    }

    /**
     * <pre>
     * ListPayments: Lists the payments of a bill. Permission: billing:bill:read.
     * </pre>
     */
    default void listPayments(billing.v1.Billing.ListPaymentsRequest request,
        io.grpc.stub.StreamObserver<billing.v1.Billing.ListPaymentsResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListPaymentsMethod(), responseObserver);
    }

    /**
     * <pre>
     * AdjustBill: Changes the obligation of a bill: actual billed amount, surcharge, waiver, correction, or a bill-level discount. Permission: billing:bill:write.
     * </pre>
     */
    default void adjustBill(billing.v1.Billing.AdjustBillRequest request,
        io.grpc.stub.StreamObserver<billing.v1.Billing.AdjustBillResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getAdjustBillMethod(), responseObserver);
    }

    /**
     * <pre>
     * ReverseAdjustment: Reverses a bill-level adjustment once. Permission: billing:bill:write.
     * </pre>
     */
    default void reverseAdjustment(billing.v1.Billing.ReverseAdjustmentRequest request,
        io.grpc.stub.StreamObserver<billing.v1.Billing.ReverseAdjustmentResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getReverseAdjustmentMethod(), responseObserver);
    }

    /**
     * <pre>
     * ListAdjustments: Lists the adjustments of a bill. Permission: billing:bill:read.
     * </pre>
     */
    default void listAdjustments(billing.v1.Billing.ListAdjustmentsRequest request,
        io.grpc.stub.StreamObserver<billing.v1.Billing.ListAdjustmentsResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListAdjustmentsMethod(), responseObserver);
    }

    /**
     * <pre>
     * ListPaymentOperations: Lists payment operations, by status (needs attention: RECONCILIATION_REQUIRED, FAILED). Permission: billing:bill:read.
     * </pre>
     */
    default void listPaymentOperations(billing.v1.Billing.ListPaymentOperationsRequest request,
        io.grpc.stub.StreamObserver<billing.v1.Billing.ListPaymentOperationsResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListPaymentOperationsMethod(), responseObserver);
    }

    /**
     * <pre>
     * ListReviews: Lists the payments waiting for a decision and the operations to settle (the Needs attention list). Permission: billing:bill:read.
     * </pre>
     */
    default void listReviews(billing.v1.Billing.ListReviewsRequest request,
        io.grpc.stub.StreamObserver<billing.v1.Billing.ListReviewsResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListReviewsMethod(), responseObserver);
    }

    /**
     * <pre>
     * ListTemplates: Lists recurring templates. Permission: billing:bill:read.
     * </pre>
     */
    default void listTemplates(billing.v1.Billing.ListTemplatesRequest request,
        io.grpc.stub.StreamObserver<billing.v1.Billing.ListTemplatesResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListTemplatesMethod(), responseObserver);
    }

    /**
     * <pre>
     * GetTemplate: Returns one template. Permission: billing:bill:read.
     * </pre>
     */
    default void getTemplate(billing.v1.Billing.GetTemplateRequest request,
        io.grpc.stub.StreamObserver<billing.v1.Billing.GetTemplateResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetTemplateMethod(), responseObserver);
    }

    /**
     * <pre>
     * CreateTemplate: Creates a recurring template. Permission: billing:template:write.
     * </pre>
     */
    default void createTemplate(billing.v1.Billing.CreateTemplateRequest request,
        io.grpc.stub.StreamObserver<billing.v1.Billing.CreateTemplateResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCreateTemplateMethod(), responseObserver);
    }

    /**
     * <pre>
     * UpdateTemplate: Changes a template; open periods change only with reprice_open_instances. Permission: billing:template:write.
     * </pre>
     */
    default void updateTemplate(billing.v1.Billing.UpdateTemplateRequest request,
        io.grpc.stub.StreamObserver<billing.v1.Billing.UpdateTemplateResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUpdateTemplateMethod(), responseObserver);
    }

    /**
     * <pre>
     * PauseTemplate: Stops generating periods. Permission: billing:template:write.
     * </pre>
     */
    default void pauseTemplate(billing.v1.Billing.PauseTemplateRequest request,
        io.grpc.stub.StreamObserver<billing.v1.Billing.PauseTemplateResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getPauseTemplateMethod(), responseObserver);
    }

    /**
     * <pre>
     * ResumeTemplate: Resumes generating periods from today (no catch-up for the pause). Permission: billing:template:write.
     * </pre>
     */
    default void resumeTemplate(billing.v1.Billing.ResumeTemplateRequest request,
        io.grpc.stub.StreamObserver<billing.v1.Billing.ResumeTemplateResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getResumeTemplateMethod(), responseObserver);
    }

    /**
     * <pre>
     * EndTemplate: Ends a template; periods already generated stay. Permission: billing:template:write.
     * </pre>
     */
    default void endTemplate(billing.v1.Billing.EndTemplateRequest request,
        io.grpc.stub.StreamObserver<billing.v1.Billing.EndTemplateResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getEndTemplateMethod(), responseObserver);
    }

    /**
     * <pre>
     * TransferTemplateOwner: Hands a shared template to another member. Permission: billing:template:write.
     * </pre>
     */
    default void transferTemplateOwner(billing.v1.Billing.TransferTemplateOwnerRequest request,
        io.grpc.stub.StreamObserver<billing.v1.Billing.TransferTemplateOwnerResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getTransferTemplateOwnerMethod(), responseObserver);
    }

    /**
     * <pre>
     * GetOverview: Totals of a month, PAYABLE and RECEIVABLE apart, per currency. Permission: billing:bill:read.
     * </pre>
     */
    default void getOverview(billing.v1.Billing.GetOverviewRequest request,
        io.grpc.stub.StreamObserver<billing.v1.Billing.GetOverviewResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetOverviewMethod(), responseObserver);
    }

    /**
     * <pre>
     * ListActivity: Recent activity of the bills the caller may see. Permission: billing:bill:read.
     * </pre>
     */
    default void listActivity(billing.v1.Billing.ListActivityRequest request,
        io.grpc.stub.StreamObserver<billing.v1.Billing.ListActivityResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListActivityMethod(), responseObserver);
    }

    /**
     * <pre>
     * GetReport: Monthly report: paid vs unpaid, by category, recurring vs one-time, trend, by member, discounts. Permission: billing:bill:read.
     * </pre>
     */
    default void getReport(billing.v1.Billing.GetReportRequest request,
        io.grpc.stub.StreamObserver<billing.v1.Billing.GetReportResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetReportMethod(), responseObserver);
    }

    /**
     * <pre>
     * StreamEvents is the realtime channel of a workspace: the first message is `ready`, then one message per change
     * made by any device, member or background job (`entity` says what changed, a hint only: no data travels, the client
     * reads again through the normal calls) and a heartbeat every 25 seconds. The client reconnects when the stream ends
     * and reads again after `ready`, since messages are not kept while it is disconnected. Permission: billing:bill:read.
     * </pre>
     */
    default void streamEvents(billing.v1.Billing.StreamEventsRequest request,
        io.grpc.stub.StreamObserver<billing.v1.Billing.StreamEventsResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getStreamEventsMethod(), responseObserver);
    }

    /**
     * <pre>
     * GetSettings: Workspace settings of billing (time zone, notifications). Permission: billing:bill:read.
     * </pre>
     */
    default void getSettings(billing.v1.Billing.GetSettingsRequest request,
        io.grpc.stub.StreamObserver<billing.v1.Billing.GetSettingsResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetSettingsMethod(), responseObserver);
    }

    /**
     * <pre>
     * UpdateSettings: Changes the time zone and the notification switches (the switches: owner or admin of the workspace
     * only). Permission: billing:bill:write.
     * </pre>
     */
    default void updateSettings(billing.v1.Billing.UpdateSettingsRequest request,
        io.grpc.stub.StreamObserver<billing.v1.Billing.UpdateSettingsResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUpdateSettingsMethod(), responseObserver);
    }
  }

  /**
   * Base class for the server implementation of the service BillingService.
   * <pre>
   * BillingService keeps the bills of a workspace (money to pay and money to collect), the recurring templates that
   * generate them, the payments (linked to Finance transactions) and the adjustments of the amount owed.
   * Codes are lowercase strings so that the stored value, the API and the web translation keys are the same:
   *   direction: payable | receivable          visibility: shared | personal
   *   discount kind: fixed | percent           recurrence unit: day | week | month | year
   *   status (derived): upcoming | due_today | overdue | partially_paid | settled | skipped | cancelled
   *   adjustment type: actual_billed | discount_percent | discount_fixed | surcharge | waiver | correction | reversal
   * Dates are YYYY-MM-DD. Errors carry a stable `reason` (see reasons.json of the service) and params.
   * </pre>
   */
  public static abstract class BillingServiceImplBase
      implements io.grpc.BindableService, AsyncService {

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return BillingServiceGrpc.bindService(this);
    }
  }

  /**
   * A stub to allow clients to do asynchronous rpc calls to service BillingService.
   * <pre>
   * BillingService keeps the bills of a workspace (money to pay and money to collect), the recurring templates that
   * generate them, the payments (linked to Finance transactions) and the adjustments of the amount owed.
   * Codes are lowercase strings so that the stored value, the API and the web translation keys are the same:
   *   direction: payable | receivable          visibility: shared | personal
   *   discount kind: fixed | percent           recurrence unit: day | week | month | year
   *   status (derived): upcoming | due_today | overdue | partially_paid | settled | skipped | cancelled
   *   adjustment type: actual_billed | discount_percent | discount_fixed | surcharge | waiver | correction | reversal
   * Dates are YYYY-MM-DD. Errors carry a stable `reason` (see reasons.json of the service) and params.
   * </pre>
   */
  public static final class BillingServiceStub
      extends io.grpc.stub.AbstractAsyncStub<BillingServiceStub> {
    private BillingServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected BillingServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new BillingServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * ListBills: Lists the bills the caller may see (personal bills only for their owner), filtered and sorted. Permission: billing:bill:read.
     * </pre>
     */
    public void listBills(billing.v1.Billing.ListBillsRequest request,
        io.grpc.stub.StreamObserver<billing.v1.Billing.ListBillsResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListBillsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * GetBill: Returns one bill with its payments, adjustments, operations and what needs attention. Permission: billing:bill:read.
     * </pre>
     */
    public void getBill(billing.v1.Billing.GetBillRequest request,
        io.grpc.stub.StreamObserver<billing.v1.Billing.GetBillResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetBillMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * CreateBill: Creates a one-time bill. Permission: billing:bill:write.
     * </pre>
     */
    public void createBill(billing.v1.Billing.CreateBillRequest request,
        io.grpc.stub.StreamObserver<billing.v1.Billing.CreateBillResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCreateBillMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * UpdateBillItems: Replaces the line items of a bill that has no payment and no operation in flight; the amount follows the new total through a correction. Permission: billing:bill:write.
     * </pre>
     */
    public void updateBillItems(billing.v1.Billing.UpdateBillItemsRequest request,
        io.grpc.stub.StreamObserver<billing.v1.Billing.UpdateBillItemsResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUpdateBillItemsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * UpdateBill: Changes name, note, category, counterparty, assignee, dates and (by the owner) visibility; never the amount. Permission: billing:bill:write.
     * </pre>
     */
    public void updateBill(billing.v1.Billing.UpdateBillRequest request,
        io.grpc.stub.StreamObserver<billing.v1.Billing.UpdateBillResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUpdateBillMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * SkipBill: Skips or un-skips a period (no valid payment, no operation in flight). Permission: billing:bill:write.
     * </pre>
     */
    public void skipBill(billing.v1.Billing.SkipBillRequest request,
        io.grpc.stub.StreamObserver<billing.v1.Billing.SkipBillResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getSkipBillMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * CancelBill: Cancels a bill with a reason; irreversible; no valid payment may remain. Permission: billing:bill:write.
     * </pre>
     */
    public void cancelBill(billing.v1.Billing.CancelBillRequest request,
        io.grpc.stub.StreamObserver<billing.v1.Billing.CancelBillResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCancelBillMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * TransferBillOwner: Hands a shared bill to another member. Permission: billing:bill:write.
     * </pre>
     */
    public void transferBillOwner(billing.v1.Billing.TransferBillOwnerRequest request,
        io.grpc.stub.StreamObserver<billing.v1.Billing.TransferBillOwnerResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getTransferBillOwnerMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * CountOwnedBills: How many shared bills and templates a member still owns (blocks leaving the workspace). Permission: billing:member:read.
     * </pre>
     */
    public void countOwnedBills(billing.v1.Billing.CountOwnedBillsRequest request,
        io.grpc.stub.StreamObserver<billing.v1.Billing.CountOwnedBillsResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCountOwnedBillsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * ResetWorkspaceData: Deletes every bill, payment, adjustment and template of a personal workspace. Internal (no gateway route): called by the workspace service. Idempotent. Permission: billing:workspace:reset.
     * </pre>
     */
    public void resetWorkspaceData(billing.v1.Billing.ResetWorkspaceDataRequest request,
        io.grpc.stub.StreamObserver<billing.v1.Billing.ResetWorkspaceDataResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getResetWorkspaceDataMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * RecordPayment: Records a payment (saga with Finance when an account is given), optionally with a payment-level discount. Permission: billing:bill:write.
     * </pre>
     */
    public void recordPayment(billing.v1.Billing.RecordPaymentRequest request,
        io.grpc.stub.StreamObserver<billing.v1.Billing.RecordPaymentResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getRecordPaymentMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * VoidPayment: Voids a payment (and the Finance transaction) and reverses its discount. Permission: billing:bill:write.
     * </pre>
     */
    public void voidPayment(billing.v1.Billing.VoidPaymentRequest request,
        io.grpc.stub.StreamObserver<billing.v1.Billing.VoidPaymentResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getVoidPaymentMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * ResolvePayment: Accepts or rejects a payment Finance restored but Bill could not take back by itself. Permission: billing:bill:write.
     * </pre>
     */
    public void resolvePayment(billing.v1.Billing.ResolvePaymentRequest request,
        io.grpc.stub.StreamObserver<billing.v1.Billing.ResolvePaymentResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getResolvePaymentMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * ListPayments: Lists the payments of a bill. Permission: billing:bill:read.
     * </pre>
     */
    public void listPayments(billing.v1.Billing.ListPaymentsRequest request,
        io.grpc.stub.StreamObserver<billing.v1.Billing.ListPaymentsResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListPaymentsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * AdjustBill: Changes the obligation of a bill: actual billed amount, surcharge, waiver, correction, or a bill-level discount. Permission: billing:bill:write.
     * </pre>
     */
    public void adjustBill(billing.v1.Billing.AdjustBillRequest request,
        io.grpc.stub.StreamObserver<billing.v1.Billing.AdjustBillResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getAdjustBillMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * ReverseAdjustment: Reverses a bill-level adjustment once. Permission: billing:bill:write.
     * </pre>
     */
    public void reverseAdjustment(billing.v1.Billing.ReverseAdjustmentRequest request,
        io.grpc.stub.StreamObserver<billing.v1.Billing.ReverseAdjustmentResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getReverseAdjustmentMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * ListAdjustments: Lists the adjustments of a bill. Permission: billing:bill:read.
     * </pre>
     */
    public void listAdjustments(billing.v1.Billing.ListAdjustmentsRequest request,
        io.grpc.stub.StreamObserver<billing.v1.Billing.ListAdjustmentsResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListAdjustmentsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * ListPaymentOperations: Lists payment operations, by status (needs attention: RECONCILIATION_REQUIRED, FAILED). Permission: billing:bill:read.
     * </pre>
     */
    public void listPaymentOperations(billing.v1.Billing.ListPaymentOperationsRequest request,
        io.grpc.stub.StreamObserver<billing.v1.Billing.ListPaymentOperationsResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListPaymentOperationsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * ListReviews: Lists the payments waiting for a decision and the operations to settle (the Needs attention list). Permission: billing:bill:read.
     * </pre>
     */
    public void listReviews(billing.v1.Billing.ListReviewsRequest request,
        io.grpc.stub.StreamObserver<billing.v1.Billing.ListReviewsResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListReviewsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * ListTemplates: Lists recurring templates. Permission: billing:bill:read.
     * </pre>
     */
    public void listTemplates(billing.v1.Billing.ListTemplatesRequest request,
        io.grpc.stub.StreamObserver<billing.v1.Billing.ListTemplatesResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListTemplatesMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * GetTemplate: Returns one template. Permission: billing:bill:read.
     * </pre>
     */
    public void getTemplate(billing.v1.Billing.GetTemplateRequest request,
        io.grpc.stub.StreamObserver<billing.v1.Billing.GetTemplateResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetTemplateMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * CreateTemplate: Creates a recurring template. Permission: billing:template:write.
     * </pre>
     */
    public void createTemplate(billing.v1.Billing.CreateTemplateRequest request,
        io.grpc.stub.StreamObserver<billing.v1.Billing.CreateTemplateResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCreateTemplateMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * UpdateTemplate: Changes a template; open periods change only with reprice_open_instances. Permission: billing:template:write.
     * </pre>
     */
    public void updateTemplate(billing.v1.Billing.UpdateTemplateRequest request,
        io.grpc.stub.StreamObserver<billing.v1.Billing.UpdateTemplateResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUpdateTemplateMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * PauseTemplate: Stops generating periods. Permission: billing:template:write.
     * </pre>
     */
    public void pauseTemplate(billing.v1.Billing.PauseTemplateRequest request,
        io.grpc.stub.StreamObserver<billing.v1.Billing.PauseTemplateResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getPauseTemplateMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * ResumeTemplate: Resumes generating periods from today (no catch-up for the pause). Permission: billing:template:write.
     * </pre>
     */
    public void resumeTemplate(billing.v1.Billing.ResumeTemplateRequest request,
        io.grpc.stub.StreamObserver<billing.v1.Billing.ResumeTemplateResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getResumeTemplateMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * EndTemplate: Ends a template; periods already generated stay. Permission: billing:template:write.
     * </pre>
     */
    public void endTemplate(billing.v1.Billing.EndTemplateRequest request,
        io.grpc.stub.StreamObserver<billing.v1.Billing.EndTemplateResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getEndTemplateMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * TransferTemplateOwner: Hands a shared template to another member. Permission: billing:template:write.
     * </pre>
     */
    public void transferTemplateOwner(billing.v1.Billing.TransferTemplateOwnerRequest request,
        io.grpc.stub.StreamObserver<billing.v1.Billing.TransferTemplateOwnerResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getTransferTemplateOwnerMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * GetOverview: Totals of a month, PAYABLE and RECEIVABLE apart, per currency. Permission: billing:bill:read.
     * </pre>
     */
    public void getOverview(billing.v1.Billing.GetOverviewRequest request,
        io.grpc.stub.StreamObserver<billing.v1.Billing.GetOverviewResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetOverviewMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * ListActivity: Recent activity of the bills the caller may see. Permission: billing:bill:read.
     * </pre>
     */
    public void listActivity(billing.v1.Billing.ListActivityRequest request,
        io.grpc.stub.StreamObserver<billing.v1.Billing.ListActivityResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListActivityMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * GetReport: Monthly report: paid vs unpaid, by category, recurring vs one-time, trend, by member, discounts. Permission: billing:bill:read.
     * </pre>
     */
    public void getReport(billing.v1.Billing.GetReportRequest request,
        io.grpc.stub.StreamObserver<billing.v1.Billing.GetReportResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetReportMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * StreamEvents is the realtime channel of a workspace: the first message is `ready`, then one message per change
     * made by any device, member or background job (`entity` says what changed, a hint only: no data travels, the client
     * reads again through the normal calls) and a heartbeat every 25 seconds. The client reconnects when the stream ends
     * and reads again after `ready`, since messages are not kept while it is disconnected. Permission: billing:bill:read.
     * </pre>
     */
    public void streamEvents(billing.v1.Billing.StreamEventsRequest request,
        io.grpc.stub.StreamObserver<billing.v1.Billing.StreamEventsResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncServerStreamingCall(
          getChannel().newCall(getStreamEventsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * GetSettings: Workspace settings of billing (time zone, notifications). Permission: billing:bill:read.
     * </pre>
     */
    public void getSettings(billing.v1.Billing.GetSettingsRequest request,
        io.grpc.stub.StreamObserver<billing.v1.Billing.GetSettingsResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetSettingsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * UpdateSettings: Changes the time zone and the notification switches (the switches: owner or admin of the workspace
     * only). Permission: billing:bill:write.
     * </pre>
     */
    public void updateSettings(billing.v1.Billing.UpdateSettingsRequest request,
        io.grpc.stub.StreamObserver<billing.v1.Billing.UpdateSettingsResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUpdateSettingsMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   * A stub to allow clients to do synchronous rpc calls to service BillingService.
   * <pre>
   * BillingService keeps the bills of a workspace (money to pay and money to collect), the recurring templates that
   * generate them, the payments (linked to Finance transactions) and the adjustments of the amount owed.
   * Codes are lowercase strings so that the stored value, the API and the web translation keys are the same:
   *   direction: payable | receivable          visibility: shared | personal
   *   discount kind: fixed | percent           recurrence unit: day | week | month | year
   *   status (derived): upcoming | due_today | overdue | partially_paid | settled | skipped | cancelled
   *   adjustment type: actual_billed | discount_percent | discount_fixed | surcharge | waiver | correction | reversal
   * Dates are YYYY-MM-DD. Errors carry a stable `reason` (see reasons.json of the service) and params.
   * </pre>
   */
  public static final class BillingServiceBlockingStub
      extends io.grpc.stub.AbstractBlockingStub<BillingServiceBlockingStub> {
    private BillingServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected BillingServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new BillingServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * ListBills: Lists the bills the caller may see (personal bills only for their owner), filtered and sorted. Permission: billing:bill:read.
     * </pre>
     */
    public billing.v1.Billing.ListBillsResponse listBills(billing.v1.Billing.ListBillsRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListBillsMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * GetBill: Returns one bill with its payments, adjustments, operations and what needs attention. Permission: billing:bill:read.
     * </pre>
     */
    public billing.v1.Billing.GetBillResponse getBill(billing.v1.Billing.GetBillRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetBillMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * CreateBill: Creates a one-time bill. Permission: billing:bill:write.
     * </pre>
     */
    public billing.v1.Billing.CreateBillResponse createBill(billing.v1.Billing.CreateBillRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCreateBillMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * UpdateBillItems: Replaces the line items of a bill that has no payment and no operation in flight; the amount follows the new total through a correction. Permission: billing:bill:write.
     * </pre>
     */
    public billing.v1.Billing.UpdateBillItemsResponse updateBillItems(billing.v1.Billing.UpdateBillItemsRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUpdateBillItemsMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * UpdateBill: Changes name, note, category, counterparty, assignee, dates and (by the owner) visibility; never the amount. Permission: billing:bill:write.
     * </pre>
     */
    public billing.v1.Billing.UpdateBillResponse updateBill(billing.v1.Billing.UpdateBillRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUpdateBillMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * SkipBill: Skips or un-skips a period (no valid payment, no operation in flight). Permission: billing:bill:write.
     * </pre>
     */
    public billing.v1.Billing.SkipBillResponse skipBill(billing.v1.Billing.SkipBillRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getSkipBillMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * CancelBill: Cancels a bill with a reason; irreversible; no valid payment may remain. Permission: billing:bill:write.
     * </pre>
     */
    public billing.v1.Billing.CancelBillResponse cancelBill(billing.v1.Billing.CancelBillRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCancelBillMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * TransferBillOwner: Hands a shared bill to another member. Permission: billing:bill:write.
     * </pre>
     */
    public billing.v1.Billing.TransferBillOwnerResponse transferBillOwner(billing.v1.Billing.TransferBillOwnerRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getTransferBillOwnerMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * CountOwnedBills: How many shared bills and templates a member still owns (blocks leaving the workspace). Permission: billing:member:read.
     * </pre>
     */
    public billing.v1.Billing.CountOwnedBillsResponse countOwnedBills(billing.v1.Billing.CountOwnedBillsRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCountOwnedBillsMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * ResetWorkspaceData: Deletes every bill, payment, adjustment and template of a personal workspace. Internal (no gateway route): called by the workspace service. Idempotent. Permission: billing:workspace:reset.
     * </pre>
     */
    public billing.v1.Billing.ResetWorkspaceDataResponse resetWorkspaceData(billing.v1.Billing.ResetWorkspaceDataRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getResetWorkspaceDataMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * RecordPayment: Records a payment (saga with Finance when an account is given), optionally with a payment-level discount. Permission: billing:bill:write.
     * </pre>
     */
    public billing.v1.Billing.RecordPaymentResponse recordPayment(billing.v1.Billing.RecordPaymentRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getRecordPaymentMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * VoidPayment: Voids a payment (and the Finance transaction) and reverses its discount. Permission: billing:bill:write.
     * </pre>
     */
    public billing.v1.Billing.VoidPaymentResponse voidPayment(billing.v1.Billing.VoidPaymentRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getVoidPaymentMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * ResolvePayment: Accepts or rejects a payment Finance restored but Bill could not take back by itself. Permission: billing:bill:write.
     * </pre>
     */
    public billing.v1.Billing.ResolvePaymentResponse resolvePayment(billing.v1.Billing.ResolvePaymentRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getResolvePaymentMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * ListPayments: Lists the payments of a bill. Permission: billing:bill:read.
     * </pre>
     */
    public billing.v1.Billing.ListPaymentsResponse listPayments(billing.v1.Billing.ListPaymentsRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListPaymentsMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * AdjustBill: Changes the obligation of a bill: actual billed amount, surcharge, waiver, correction, or a bill-level discount. Permission: billing:bill:write.
     * </pre>
     */
    public billing.v1.Billing.AdjustBillResponse adjustBill(billing.v1.Billing.AdjustBillRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getAdjustBillMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * ReverseAdjustment: Reverses a bill-level adjustment once. Permission: billing:bill:write.
     * </pre>
     */
    public billing.v1.Billing.ReverseAdjustmentResponse reverseAdjustment(billing.v1.Billing.ReverseAdjustmentRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getReverseAdjustmentMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * ListAdjustments: Lists the adjustments of a bill. Permission: billing:bill:read.
     * </pre>
     */
    public billing.v1.Billing.ListAdjustmentsResponse listAdjustments(billing.v1.Billing.ListAdjustmentsRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListAdjustmentsMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * ListPaymentOperations: Lists payment operations, by status (needs attention: RECONCILIATION_REQUIRED, FAILED). Permission: billing:bill:read.
     * </pre>
     */
    public billing.v1.Billing.ListPaymentOperationsResponse listPaymentOperations(billing.v1.Billing.ListPaymentOperationsRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListPaymentOperationsMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * ListReviews: Lists the payments waiting for a decision and the operations to settle (the Needs attention list). Permission: billing:bill:read.
     * </pre>
     */
    public billing.v1.Billing.ListReviewsResponse listReviews(billing.v1.Billing.ListReviewsRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListReviewsMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * ListTemplates: Lists recurring templates. Permission: billing:bill:read.
     * </pre>
     */
    public billing.v1.Billing.ListTemplatesResponse listTemplates(billing.v1.Billing.ListTemplatesRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListTemplatesMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * GetTemplate: Returns one template. Permission: billing:bill:read.
     * </pre>
     */
    public billing.v1.Billing.GetTemplateResponse getTemplate(billing.v1.Billing.GetTemplateRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetTemplateMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * CreateTemplate: Creates a recurring template. Permission: billing:template:write.
     * </pre>
     */
    public billing.v1.Billing.CreateTemplateResponse createTemplate(billing.v1.Billing.CreateTemplateRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCreateTemplateMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * UpdateTemplate: Changes a template; open periods change only with reprice_open_instances. Permission: billing:template:write.
     * </pre>
     */
    public billing.v1.Billing.UpdateTemplateResponse updateTemplate(billing.v1.Billing.UpdateTemplateRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUpdateTemplateMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * PauseTemplate: Stops generating periods. Permission: billing:template:write.
     * </pre>
     */
    public billing.v1.Billing.PauseTemplateResponse pauseTemplate(billing.v1.Billing.PauseTemplateRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getPauseTemplateMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * ResumeTemplate: Resumes generating periods from today (no catch-up for the pause). Permission: billing:template:write.
     * </pre>
     */
    public billing.v1.Billing.ResumeTemplateResponse resumeTemplate(billing.v1.Billing.ResumeTemplateRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getResumeTemplateMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * EndTemplate: Ends a template; periods already generated stay. Permission: billing:template:write.
     * </pre>
     */
    public billing.v1.Billing.EndTemplateResponse endTemplate(billing.v1.Billing.EndTemplateRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getEndTemplateMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * TransferTemplateOwner: Hands a shared template to another member. Permission: billing:template:write.
     * </pre>
     */
    public billing.v1.Billing.TransferTemplateOwnerResponse transferTemplateOwner(billing.v1.Billing.TransferTemplateOwnerRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getTransferTemplateOwnerMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * GetOverview: Totals of a month, PAYABLE and RECEIVABLE apart, per currency. Permission: billing:bill:read.
     * </pre>
     */
    public billing.v1.Billing.GetOverviewResponse getOverview(billing.v1.Billing.GetOverviewRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetOverviewMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * ListActivity: Recent activity of the bills the caller may see. Permission: billing:bill:read.
     * </pre>
     */
    public billing.v1.Billing.ListActivityResponse listActivity(billing.v1.Billing.ListActivityRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListActivityMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * GetReport: Monthly report: paid vs unpaid, by category, recurring vs one-time, trend, by member, discounts. Permission: billing:bill:read.
     * </pre>
     */
    public billing.v1.Billing.GetReportResponse getReport(billing.v1.Billing.GetReportRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetReportMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * StreamEvents is the realtime channel of a workspace: the first message is `ready`, then one message per change
     * made by any device, member or background job (`entity` says what changed, a hint only: no data travels, the client
     * reads again through the normal calls) and a heartbeat every 25 seconds. The client reconnects when the stream ends
     * and reads again after `ready`, since messages are not kept while it is disconnected. Permission: billing:bill:read.
     * </pre>
     */
    public java.util.Iterator<billing.v1.Billing.StreamEventsResponse> streamEvents(
        billing.v1.Billing.StreamEventsRequest request) {
      return io.grpc.stub.ClientCalls.blockingServerStreamingCall(
          getChannel(), getStreamEventsMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * GetSettings: Workspace settings of billing (time zone, notifications). Permission: billing:bill:read.
     * </pre>
     */
    public billing.v1.Billing.GetSettingsResponse getSettings(billing.v1.Billing.GetSettingsRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetSettingsMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * UpdateSettings: Changes the time zone and the notification switches (the switches: owner or admin of the workspace
     * only). Permission: billing:bill:write.
     * </pre>
     */
    public billing.v1.Billing.UpdateSettingsResponse updateSettings(billing.v1.Billing.UpdateSettingsRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUpdateSettingsMethod(), getCallOptions(), request);
    }
  }

  /**
   * A stub to allow clients to do ListenableFuture-style rpc calls to service BillingService.
   * <pre>
   * BillingService keeps the bills of a workspace (money to pay and money to collect), the recurring templates that
   * generate them, the payments (linked to Finance transactions) and the adjustments of the amount owed.
   * Codes are lowercase strings so that the stored value, the API and the web translation keys are the same:
   *   direction: payable | receivable          visibility: shared | personal
   *   discount kind: fixed | percent           recurrence unit: day | week | month | year
   *   status (derived): upcoming | due_today | overdue | partially_paid | settled | skipped | cancelled
   *   adjustment type: actual_billed | discount_percent | discount_fixed | surcharge | waiver | correction | reversal
   * Dates are YYYY-MM-DD. Errors carry a stable `reason` (see reasons.json of the service) and params.
   * </pre>
   */
  public static final class BillingServiceFutureStub
      extends io.grpc.stub.AbstractFutureStub<BillingServiceFutureStub> {
    private BillingServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected BillingServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new BillingServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * ListBills: Lists the bills the caller may see (personal bills only for their owner), filtered and sorted. Permission: billing:bill:read.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<billing.v1.Billing.ListBillsResponse> listBills(
        billing.v1.Billing.ListBillsRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListBillsMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * GetBill: Returns one bill with its payments, adjustments, operations and what needs attention. Permission: billing:bill:read.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<billing.v1.Billing.GetBillResponse> getBill(
        billing.v1.Billing.GetBillRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetBillMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * CreateBill: Creates a one-time bill. Permission: billing:bill:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<billing.v1.Billing.CreateBillResponse> createBill(
        billing.v1.Billing.CreateBillRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCreateBillMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * UpdateBillItems: Replaces the line items of a bill that has no payment and no operation in flight; the amount follows the new total through a correction. Permission: billing:bill:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<billing.v1.Billing.UpdateBillItemsResponse> updateBillItems(
        billing.v1.Billing.UpdateBillItemsRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUpdateBillItemsMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * UpdateBill: Changes name, note, category, counterparty, assignee, dates and (by the owner) visibility; never the amount. Permission: billing:bill:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<billing.v1.Billing.UpdateBillResponse> updateBill(
        billing.v1.Billing.UpdateBillRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUpdateBillMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * SkipBill: Skips or un-skips a period (no valid payment, no operation in flight). Permission: billing:bill:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<billing.v1.Billing.SkipBillResponse> skipBill(
        billing.v1.Billing.SkipBillRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getSkipBillMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * CancelBill: Cancels a bill with a reason; irreversible; no valid payment may remain. Permission: billing:bill:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<billing.v1.Billing.CancelBillResponse> cancelBill(
        billing.v1.Billing.CancelBillRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCancelBillMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * TransferBillOwner: Hands a shared bill to another member. Permission: billing:bill:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<billing.v1.Billing.TransferBillOwnerResponse> transferBillOwner(
        billing.v1.Billing.TransferBillOwnerRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getTransferBillOwnerMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * CountOwnedBills: How many shared bills and templates a member still owns (blocks leaving the workspace). Permission: billing:member:read.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<billing.v1.Billing.CountOwnedBillsResponse> countOwnedBills(
        billing.v1.Billing.CountOwnedBillsRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCountOwnedBillsMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * ResetWorkspaceData: Deletes every bill, payment, adjustment and template of a personal workspace. Internal (no gateway route): called by the workspace service. Idempotent. Permission: billing:workspace:reset.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<billing.v1.Billing.ResetWorkspaceDataResponse> resetWorkspaceData(
        billing.v1.Billing.ResetWorkspaceDataRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getResetWorkspaceDataMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * RecordPayment: Records a payment (saga with Finance when an account is given), optionally with a payment-level discount. Permission: billing:bill:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<billing.v1.Billing.RecordPaymentResponse> recordPayment(
        billing.v1.Billing.RecordPaymentRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getRecordPaymentMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * VoidPayment: Voids a payment (and the Finance transaction) and reverses its discount. Permission: billing:bill:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<billing.v1.Billing.VoidPaymentResponse> voidPayment(
        billing.v1.Billing.VoidPaymentRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getVoidPaymentMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * ResolvePayment: Accepts or rejects a payment Finance restored but Bill could not take back by itself. Permission: billing:bill:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<billing.v1.Billing.ResolvePaymentResponse> resolvePayment(
        billing.v1.Billing.ResolvePaymentRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getResolvePaymentMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * ListPayments: Lists the payments of a bill. Permission: billing:bill:read.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<billing.v1.Billing.ListPaymentsResponse> listPayments(
        billing.v1.Billing.ListPaymentsRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListPaymentsMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * AdjustBill: Changes the obligation of a bill: actual billed amount, surcharge, waiver, correction, or a bill-level discount. Permission: billing:bill:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<billing.v1.Billing.AdjustBillResponse> adjustBill(
        billing.v1.Billing.AdjustBillRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getAdjustBillMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * ReverseAdjustment: Reverses a bill-level adjustment once. Permission: billing:bill:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<billing.v1.Billing.ReverseAdjustmentResponse> reverseAdjustment(
        billing.v1.Billing.ReverseAdjustmentRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getReverseAdjustmentMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * ListAdjustments: Lists the adjustments of a bill. Permission: billing:bill:read.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<billing.v1.Billing.ListAdjustmentsResponse> listAdjustments(
        billing.v1.Billing.ListAdjustmentsRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListAdjustmentsMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * ListPaymentOperations: Lists payment operations, by status (needs attention: RECONCILIATION_REQUIRED, FAILED). Permission: billing:bill:read.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<billing.v1.Billing.ListPaymentOperationsResponse> listPaymentOperations(
        billing.v1.Billing.ListPaymentOperationsRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListPaymentOperationsMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * ListReviews: Lists the payments waiting for a decision and the operations to settle (the Needs attention list). Permission: billing:bill:read.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<billing.v1.Billing.ListReviewsResponse> listReviews(
        billing.v1.Billing.ListReviewsRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListReviewsMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * ListTemplates: Lists recurring templates. Permission: billing:bill:read.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<billing.v1.Billing.ListTemplatesResponse> listTemplates(
        billing.v1.Billing.ListTemplatesRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListTemplatesMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * GetTemplate: Returns one template. Permission: billing:bill:read.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<billing.v1.Billing.GetTemplateResponse> getTemplate(
        billing.v1.Billing.GetTemplateRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetTemplateMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * CreateTemplate: Creates a recurring template. Permission: billing:template:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<billing.v1.Billing.CreateTemplateResponse> createTemplate(
        billing.v1.Billing.CreateTemplateRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCreateTemplateMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * UpdateTemplate: Changes a template; open periods change only with reprice_open_instances. Permission: billing:template:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<billing.v1.Billing.UpdateTemplateResponse> updateTemplate(
        billing.v1.Billing.UpdateTemplateRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUpdateTemplateMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * PauseTemplate: Stops generating periods. Permission: billing:template:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<billing.v1.Billing.PauseTemplateResponse> pauseTemplate(
        billing.v1.Billing.PauseTemplateRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getPauseTemplateMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * ResumeTemplate: Resumes generating periods from today (no catch-up for the pause). Permission: billing:template:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<billing.v1.Billing.ResumeTemplateResponse> resumeTemplate(
        billing.v1.Billing.ResumeTemplateRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getResumeTemplateMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * EndTemplate: Ends a template; periods already generated stay. Permission: billing:template:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<billing.v1.Billing.EndTemplateResponse> endTemplate(
        billing.v1.Billing.EndTemplateRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getEndTemplateMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * TransferTemplateOwner: Hands a shared template to another member. Permission: billing:template:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<billing.v1.Billing.TransferTemplateOwnerResponse> transferTemplateOwner(
        billing.v1.Billing.TransferTemplateOwnerRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getTransferTemplateOwnerMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * GetOverview: Totals of a month, PAYABLE and RECEIVABLE apart, per currency. Permission: billing:bill:read.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<billing.v1.Billing.GetOverviewResponse> getOverview(
        billing.v1.Billing.GetOverviewRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetOverviewMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * ListActivity: Recent activity of the bills the caller may see. Permission: billing:bill:read.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<billing.v1.Billing.ListActivityResponse> listActivity(
        billing.v1.Billing.ListActivityRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListActivityMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * GetReport: Monthly report: paid vs unpaid, by category, recurring vs one-time, trend, by member, discounts. Permission: billing:bill:read.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<billing.v1.Billing.GetReportResponse> getReport(
        billing.v1.Billing.GetReportRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetReportMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * GetSettings: Workspace settings of billing (time zone, notifications). Permission: billing:bill:read.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<billing.v1.Billing.GetSettingsResponse> getSettings(
        billing.v1.Billing.GetSettingsRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetSettingsMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * UpdateSettings: Changes the time zone and the notification switches (the switches: owner or admin of the workspace
     * only). Permission: billing:bill:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<billing.v1.Billing.UpdateSettingsResponse> updateSettings(
        billing.v1.Billing.UpdateSettingsRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUpdateSettingsMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_LIST_BILLS = 0;
  private static final int METHODID_GET_BILL = 1;
  private static final int METHODID_CREATE_BILL = 2;
  private static final int METHODID_UPDATE_BILL_ITEMS = 3;
  private static final int METHODID_UPDATE_BILL = 4;
  private static final int METHODID_SKIP_BILL = 5;
  private static final int METHODID_CANCEL_BILL = 6;
  private static final int METHODID_TRANSFER_BILL_OWNER = 7;
  private static final int METHODID_COUNT_OWNED_BILLS = 8;
  private static final int METHODID_RESET_WORKSPACE_DATA = 9;
  private static final int METHODID_RECORD_PAYMENT = 10;
  private static final int METHODID_VOID_PAYMENT = 11;
  private static final int METHODID_RESOLVE_PAYMENT = 12;
  private static final int METHODID_LIST_PAYMENTS = 13;
  private static final int METHODID_ADJUST_BILL = 14;
  private static final int METHODID_REVERSE_ADJUSTMENT = 15;
  private static final int METHODID_LIST_ADJUSTMENTS = 16;
  private static final int METHODID_LIST_PAYMENT_OPERATIONS = 17;
  private static final int METHODID_LIST_REVIEWS = 18;
  private static final int METHODID_LIST_TEMPLATES = 19;
  private static final int METHODID_GET_TEMPLATE = 20;
  private static final int METHODID_CREATE_TEMPLATE = 21;
  private static final int METHODID_UPDATE_TEMPLATE = 22;
  private static final int METHODID_PAUSE_TEMPLATE = 23;
  private static final int METHODID_RESUME_TEMPLATE = 24;
  private static final int METHODID_END_TEMPLATE = 25;
  private static final int METHODID_TRANSFER_TEMPLATE_OWNER = 26;
  private static final int METHODID_GET_OVERVIEW = 27;
  private static final int METHODID_LIST_ACTIVITY = 28;
  private static final int METHODID_GET_REPORT = 29;
  private static final int METHODID_STREAM_EVENTS = 30;
  private static final int METHODID_GET_SETTINGS = 31;
  private static final int METHODID_UPDATE_SETTINGS = 32;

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
        case METHODID_LIST_BILLS:
          serviceImpl.listBills((billing.v1.Billing.ListBillsRequest) request,
              (io.grpc.stub.StreamObserver<billing.v1.Billing.ListBillsResponse>) responseObserver);
          break;
        case METHODID_GET_BILL:
          serviceImpl.getBill((billing.v1.Billing.GetBillRequest) request,
              (io.grpc.stub.StreamObserver<billing.v1.Billing.GetBillResponse>) responseObserver);
          break;
        case METHODID_CREATE_BILL:
          serviceImpl.createBill((billing.v1.Billing.CreateBillRequest) request,
              (io.grpc.stub.StreamObserver<billing.v1.Billing.CreateBillResponse>) responseObserver);
          break;
        case METHODID_UPDATE_BILL_ITEMS:
          serviceImpl.updateBillItems((billing.v1.Billing.UpdateBillItemsRequest) request,
              (io.grpc.stub.StreamObserver<billing.v1.Billing.UpdateBillItemsResponse>) responseObserver);
          break;
        case METHODID_UPDATE_BILL:
          serviceImpl.updateBill((billing.v1.Billing.UpdateBillRequest) request,
              (io.grpc.stub.StreamObserver<billing.v1.Billing.UpdateBillResponse>) responseObserver);
          break;
        case METHODID_SKIP_BILL:
          serviceImpl.skipBill((billing.v1.Billing.SkipBillRequest) request,
              (io.grpc.stub.StreamObserver<billing.v1.Billing.SkipBillResponse>) responseObserver);
          break;
        case METHODID_CANCEL_BILL:
          serviceImpl.cancelBill((billing.v1.Billing.CancelBillRequest) request,
              (io.grpc.stub.StreamObserver<billing.v1.Billing.CancelBillResponse>) responseObserver);
          break;
        case METHODID_TRANSFER_BILL_OWNER:
          serviceImpl.transferBillOwner((billing.v1.Billing.TransferBillOwnerRequest) request,
              (io.grpc.stub.StreamObserver<billing.v1.Billing.TransferBillOwnerResponse>) responseObserver);
          break;
        case METHODID_COUNT_OWNED_BILLS:
          serviceImpl.countOwnedBills((billing.v1.Billing.CountOwnedBillsRequest) request,
              (io.grpc.stub.StreamObserver<billing.v1.Billing.CountOwnedBillsResponse>) responseObserver);
          break;
        case METHODID_RESET_WORKSPACE_DATA:
          serviceImpl.resetWorkspaceData((billing.v1.Billing.ResetWorkspaceDataRequest) request,
              (io.grpc.stub.StreamObserver<billing.v1.Billing.ResetWorkspaceDataResponse>) responseObserver);
          break;
        case METHODID_RECORD_PAYMENT:
          serviceImpl.recordPayment((billing.v1.Billing.RecordPaymentRequest) request,
              (io.grpc.stub.StreamObserver<billing.v1.Billing.RecordPaymentResponse>) responseObserver);
          break;
        case METHODID_VOID_PAYMENT:
          serviceImpl.voidPayment((billing.v1.Billing.VoidPaymentRequest) request,
              (io.grpc.stub.StreamObserver<billing.v1.Billing.VoidPaymentResponse>) responseObserver);
          break;
        case METHODID_RESOLVE_PAYMENT:
          serviceImpl.resolvePayment((billing.v1.Billing.ResolvePaymentRequest) request,
              (io.grpc.stub.StreamObserver<billing.v1.Billing.ResolvePaymentResponse>) responseObserver);
          break;
        case METHODID_LIST_PAYMENTS:
          serviceImpl.listPayments((billing.v1.Billing.ListPaymentsRequest) request,
              (io.grpc.stub.StreamObserver<billing.v1.Billing.ListPaymentsResponse>) responseObserver);
          break;
        case METHODID_ADJUST_BILL:
          serviceImpl.adjustBill((billing.v1.Billing.AdjustBillRequest) request,
              (io.grpc.stub.StreamObserver<billing.v1.Billing.AdjustBillResponse>) responseObserver);
          break;
        case METHODID_REVERSE_ADJUSTMENT:
          serviceImpl.reverseAdjustment((billing.v1.Billing.ReverseAdjustmentRequest) request,
              (io.grpc.stub.StreamObserver<billing.v1.Billing.ReverseAdjustmentResponse>) responseObserver);
          break;
        case METHODID_LIST_ADJUSTMENTS:
          serviceImpl.listAdjustments((billing.v1.Billing.ListAdjustmentsRequest) request,
              (io.grpc.stub.StreamObserver<billing.v1.Billing.ListAdjustmentsResponse>) responseObserver);
          break;
        case METHODID_LIST_PAYMENT_OPERATIONS:
          serviceImpl.listPaymentOperations((billing.v1.Billing.ListPaymentOperationsRequest) request,
              (io.grpc.stub.StreamObserver<billing.v1.Billing.ListPaymentOperationsResponse>) responseObserver);
          break;
        case METHODID_LIST_REVIEWS:
          serviceImpl.listReviews((billing.v1.Billing.ListReviewsRequest) request,
              (io.grpc.stub.StreamObserver<billing.v1.Billing.ListReviewsResponse>) responseObserver);
          break;
        case METHODID_LIST_TEMPLATES:
          serviceImpl.listTemplates((billing.v1.Billing.ListTemplatesRequest) request,
              (io.grpc.stub.StreamObserver<billing.v1.Billing.ListTemplatesResponse>) responseObserver);
          break;
        case METHODID_GET_TEMPLATE:
          serviceImpl.getTemplate((billing.v1.Billing.GetTemplateRequest) request,
              (io.grpc.stub.StreamObserver<billing.v1.Billing.GetTemplateResponse>) responseObserver);
          break;
        case METHODID_CREATE_TEMPLATE:
          serviceImpl.createTemplate((billing.v1.Billing.CreateTemplateRequest) request,
              (io.grpc.stub.StreamObserver<billing.v1.Billing.CreateTemplateResponse>) responseObserver);
          break;
        case METHODID_UPDATE_TEMPLATE:
          serviceImpl.updateTemplate((billing.v1.Billing.UpdateTemplateRequest) request,
              (io.grpc.stub.StreamObserver<billing.v1.Billing.UpdateTemplateResponse>) responseObserver);
          break;
        case METHODID_PAUSE_TEMPLATE:
          serviceImpl.pauseTemplate((billing.v1.Billing.PauseTemplateRequest) request,
              (io.grpc.stub.StreamObserver<billing.v1.Billing.PauseTemplateResponse>) responseObserver);
          break;
        case METHODID_RESUME_TEMPLATE:
          serviceImpl.resumeTemplate((billing.v1.Billing.ResumeTemplateRequest) request,
              (io.grpc.stub.StreamObserver<billing.v1.Billing.ResumeTemplateResponse>) responseObserver);
          break;
        case METHODID_END_TEMPLATE:
          serviceImpl.endTemplate((billing.v1.Billing.EndTemplateRequest) request,
              (io.grpc.stub.StreamObserver<billing.v1.Billing.EndTemplateResponse>) responseObserver);
          break;
        case METHODID_TRANSFER_TEMPLATE_OWNER:
          serviceImpl.transferTemplateOwner((billing.v1.Billing.TransferTemplateOwnerRequest) request,
              (io.grpc.stub.StreamObserver<billing.v1.Billing.TransferTemplateOwnerResponse>) responseObserver);
          break;
        case METHODID_GET_OVERVIEW:
          serviceImpl.getOverview((billing.v1.Billing.GetOverviewRequest) request,
              (io.grpc.stub.StreamObserver<billing.v1.Billing.GetOverviewResponse>) responseObserver);
          break;
        case METHODID_LIST_ACTIVITY:
          serviceImpl.listActivity((billing.v1.Billing.ListActivityRequest) request,
              (io.grpc.stub.StreamObserver<billing.v1.Billing.ListActivityResponse>) responseObserver);
          break;
        case METHODID_GET_REPORT:
          serviceImpl.getReport((billing.v1.Billing.GetReportRequest) request,
              (io.grpc.stub.StreamObserver<billing.v1.Billing.GetReportResponse>) responseObserver);
          break;
        case METHODID_STREAM_EVENTS:
          serviceImpl.streamEvents((billing.v1.Billing.StreamEventsRequest) request,
              (io.grpc.stub.StreamObserver<billing.v1.Billing.StreamEventsResponse>) responseObserver);
          break;
        case METHODID_GET_SETTINGS:
          serviceImpl.getSettings((billing.v1.Billing.GetSettingsRequest) request,
              (io.grpc.stub.StreamObserver<billing.v1.Billing.GetSettingsResponse>) responseObserver);
          break;
        case METHODID_UPDATE_SETTINGS:
          serviceImpl.updateSettings((billing.v1.Billing.UpdateSettingsRequest) request,
              (io.grpc.stub.StreamObserver<billing.v1.Billing.UpdateSettingsResponse>) responseObserver);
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
          getListBillsMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              billing.v1.Billing.ListBillsRequest,
              billing.v1.Billing.ListBillsResponse>(
                service, METHODID_LIST_BILLS)))
        .addMethod(
          getGetBillMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              billing.v1.Billing.GetBillRequest,
              billing.v1.Billing.GetBillResponse>(
                service, METHODID_GET_BILL)))
        .addMethod(
          getCreateBillMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              billing.v1.Billing.CreateBillRequest,
              billing.v1.Billing.CreateBillResponse>(
                service, METHODID_CREATE_BILL)))
        .addMethod(
          getUpdateBillItemsMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              billing.v1.Billing.UpdateBillItemsRequest,
              billing.v1.Billing.UpdateBillItemsResponse>(
                service, METHODID_UPDATE_BILL_ITEMS)))
        .addMethod(
          getUpdateBillMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              billing.v1.Billing.UpdateBillRequest,
              billing.v1.Billing.UpdateBillResponse>(
                service, METHODID_UPDATE_BILL)))
        .addMethod(
          getSkipBillMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              billing.v1.Billing.SkipBillRequest,
              billing.v1.Billing.SkipBillResponse>(
                service, METHODID_SKIP_BILL)))
        .addMethod(
          getCancelBillMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              billing.v1.Billing.CancelBillRequest,
              billing.v1.Billing.CancelBillResponse>(
                service, METHODID_CANCEL_BILL)))
        .addMethod(
          getTransferBillOwnerMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              billing.v1.Billing.TransferBillOwnerRequest,
              billing.v1.Billing.TransferBillOwnerResponse>(
                service, METHODID_TRANSFER_BILL_OWNER)))
        .addMethod(
          getCountOwnedBillsMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              billing.v1.Billing.CountOwnedBillsRequest,
              billing.v1.Billing.CountOwnedBillsResponse>(
                service, METHODID_COUNT_OWNED_BILLS)))
        .addMethod(
          getResetWorkspaceDataMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              billing.v1.Billing.ResetWorkspaceDataRequest,
              billing.v1.Billing.ResetWorkspaceDataResponse>(
                service, METHODID_RESET_WORKSPACE_DATA)))
        .addMethod(
          getRecordPaymentMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              billing.v1.Billing.RecordPaymentRequest,
              billing.v1.Billing.RecordPaymentResponse>(
                service, METHODID_RECORD_PAYMENT)))
        .addMethod(
          getVoidPaymentMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              billing.v1.Billing.VoidPaymentRequest,
              billing.v1.Billing.VoidPaymentResponse>(
                service, METHODID_VOID_PAYMENT)))
        .addMethod(
          getResolvePaymentMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              billing.v1.Billing.ResolvePaymentRequest,
              billing.v1.Billing.ResolvePaymentResponse>(
                service, METHODID_RESOLVE_PAYMENT)))
        .addMethod(
          getListPaymentsMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              billing.v1.Billing.ListPaymentsRequest,
              billing.v1.Billing.ListPaymentsResponse>(
                service, METHODID_LIST_PAYMENTS)))
        .addMethod(
          getAdjustBillMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              billing.v1.Billing.AdjustBillRequest,
              billing.v1.Billing.AdjustBillResponse>(
                service, METHODID_ADJUST_BILL)))
        .addMethod(
          getReverseAdjustmentMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              billing.v1.Billing.ReverseAdjustmentRequest,
              billing.v1.Billing.ReverseAdjustmentResponse>(
                service, METHODID_REVERSE_ADJUSTMENT)))
        .addMethod(
          getListAdjustmentsMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              billing.v1.Billing.ListAdjustmentsRequest,
              billing.v1.Billing.ListAdjustmentsResponse>(
                service, METHODID_LIST_ADJUSTMENTS)))
        .addMethod(
          getListPaymentOperationsMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              billing.v1.Billing.ListPaymentOperationsRequest,
              billing.v1.Billing.ListPaymentOperationsResponse>(
                service, METHODID_LIST_PAYMENT_OPERATIONS)))
        .addMethod(
          getListReviewsMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              billing.v1.Billing.ListReviewsRequest,
              billing.v1.Billing.ListReviewsResponse>(
                service, METHODID_LIST_REVIEWS)))
        .addMethod(
          getListTemplatesMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              billing.v1.Billing.ListTemplatesRequest,
              billing.v1.Billing.ListTemplatesResponse>(
                service, METHODID_LIST_TEMPLATES)))
        .addMethod(
          getGetTemplateMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              billing.v1.Billing.GetTemplateRequest,
              billing.v1.Billing.GetTemplateResponse>(
                service, METHODID_GET_TEMPLATE)))
        .addMethod(
          getCreateTemplateMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              billing.v1.Billing.CreateTemplateRequest,
              billing.v1.Billing.CreateTemplateResponse>(
                service, METHODID_CREATE_TEMPLATE)))
        .addMethod(
          getUpdateTemplateMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              billing.v1.Billing.UpdateTemplateRequest,
              billing.v1.Billing.UpdateTemplateResponse>(
                service, METHODID_UPDATE_TEMPLATE)))
        .addMethod(
          getPauseTemplateMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              billing.v1.Billing.PauseTemplateRequest,
              billing.v1.Billing.PauseTemplateResponse>(
                service, METHODID_PAUSE_TEMPLATE)))
        .addMethod(
          getResumeTemplateMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              billing.v1.Billing.ResumeTemplateRequest,
              billing.v1.Billing.ResumeTemplateResponse>(
                service, METHODID_RESUME_TEMPLATE)))
        .addMethod(
          getEndTemplateMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              billing.v1.Billing.EndTemplateRequest,
              billing.v1.Billing.EndTemplateResponse>(
                service, METHODID_END_TEMPLATE)))
        .addMethod(
          getTransferTemplateOwnerMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              billing.v1.Billing.TransferTemplateOwnerRequest,
              billing.v1.Billing.TransferTemplateOwnerResponse>(
                service, METHODID_TRANSFER_TEMPLATE_OWNER)))
        .addMethod(
          getGetOverviewMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              billing.v1.Billing.GetOverviewRequest,
              billing.v1.Billing.GetOverviewResponse>(
                service, METHODID_GET_OVERVIEW)))
        .addMethod(
          getListActivityMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              billing.v1.Billing.ListActivityRequest,
              billing.v1.Billing.ListActivityResponse>(
                service, METHODID_LIST_ACTIVITY)))
        .addMethod(
          getGetReportMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              billing.v1.Billing.GetReportRequest,
              billing.v1.Billing.GetReportResponse>(
                service, METHODID_GET_REPORT)))
        .addMethod(
          getStreamEventsMethod(),
          io.grpc.stub.ServerCalls.asyncServerStreamingCall(
            new MethodHandlers<
              billing.v1.Billing.StreamEventsRequest,
              billing.v1.Billing.StreamEventsResponse>(
                service, METHODID_STREAM_EVENTS)))
        .addMethod(
          getGetSettingsMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              billing.v1.Billing.GetSettingsRequest,
              billing.v1.Billing.GetSettingsResponse>(
                service, METHODID_GET_SETTINGS)))
        .addMethod(
          getUpdateSettingsMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              billing.v1.Billing.UpdateSettingsRequest,
              billing.v1.Billing.UpdateSettingsResponse>(
                service, METHODID_UPDATE_SETTINGS)))
        .build();
  }

  private static abstract class BillingServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    BillingServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return billing.v1.Billing.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("BillingService");
    }
  }

  private static final class BillingServiceFileDescriptorSupplier
      extends BillingServiceBaseDescriptorSupplier {
    BillingServiceFileDescriptorSupplier() {}
  }

  private static final class BillingServiceMethodDescriptorSupplier
      extends BillingServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final java.lang.String methodName;

    BillingServiceMethodDescriptorSupplier(java.lang.String methodName) {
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
      synchronized (BillingServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new BillingServiceFileDescriptorSupplier())
              .addMethod(getListBillsMethod())
              .addMethod(getGetBillMethod())
              .addMethod(getCreateBillMethod())
              .addMethod(getUpdateBillItemsMethod())
              .addMethod(getUpdateBillMethod())
              .addMethod(getSkipBillMethod())
              .addMethod(getCancelBillMethod())
              .addMethod(getTransferBillOwnerMethod())
              .addMethod(getCountOwnedBillsMethod())
              .addMethod(getResetWorkspaceDataMethod())
              .addMethod(getRecordPaymentMethod())
              .addMethod(getVoidPaymentMethod())
              .addMethod(getResolvePaymentMethod())
              .addMethod(getListPaymentsMethod())
              .addMethod(getAdjustBillMethod())
              .addMethod(getReverseAdjustmentMethod())
              .addMethod(getListAdjustmentsMethod())
              .addMethod(getListPaymentOperationsMethod())
              .addMethod(getListReviewsMethod())
              .addMethod(getListTemplatesMethod())
              .addMethod(getGetTemplateMethod())
              .addMethod(getCreateTemplateMethod())
              .addMethod(getUpdateTemplateMethod())
              .addMethod(getPauseTemplateMethod())
              .addMethod(getResumeTemplateMethod())
              .addMethod(getEndTemplateMethod())
              .addMethod(getTransferTemplateOwnerMethod())
              .addMethod(getGetOverviewMethod())
              .addMethod(getListActivityMethod())
              .addMethod(getGetReportMethod())
              .addMethod(getStreamEventsMethod())
              .addMethod(getGetSettingsMethod())
              .addMethod(getUpdateSettingsMethod())
              .build();
        }
      }
    }
    return result;
  }
}
