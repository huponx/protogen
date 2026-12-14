package finance.v1;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 * <pre>
 * FinanceService keeps the money of a workspace (personal or family): accounts, categories, transactions,
 * transfers, budgets, debts and the reports on them. Every request names a workspace_id; the service checks the
 * membership with the workspace service and then the access of the caller to each account. Amounts are int64 minor
 * units of the currency of their account (the gateway sends int64 as a string); amounts of different currencies are
 * never added. Balances are never stored: they come from immutable ledger entries.
 * Safety contract of the writes: every create carries a required idempotency_key (a UUID); every update carries a
 * required expected_version (ABORTED when stale); void, delete, archive and restore are idempotent by state; undo is
 * accepted only inside the server-side grace period.
 * </pre>
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.69.1)",
    comments = "Source: finance/v1/finance.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class FinanceServiceGrpc {

  private FinanceServiceGrpc() {}

  public static final java.lang.String SERVICE_NAME = "finance.v1.FinanceService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<finance.v1.Finance.ListAccountsRequest,
      finance.v1.Finance.ListAccountsResponse> getListAccountsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListAccounts",
      requestType = finance.v1.Finance.ListAccountsRequest.class,
      responseType = finance.v1.Finance.ListAccountsResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<finance.v1.Finance.ListAccountsRequest,
      finance.v1.Finance.ListAccountsResponse> getListAccountsMethod() {
    io.grpc.MethodDescriptor<finance.v1.Finance.ListAccountsRequest, finance.v1.Finance.ListAccountsResponse> getListAccountsMethod;
    if ((getListAccountsMethod = FinanceServiceGrpc.getListAccountsMethod) == null) {
      synchronized (FinanceServiceGrpc.class) {
        if ((getListAccountsMethod = FinanceServiceGrpc.getListAccountsMethod) == null) {
          FinanceServiceGrpc.getListAccountsMethod = getListAccountsMethod =
              io.grpc.MethodDescriptor.<finance.v1.Finance.ListAccountsRequest, finance.v1.Finance.ListAccountsResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListAccounts"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.ListAccountsRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.ListAccountsResponse.getDefaultInstance()))
              .setSchemaDescriptor(new FinanceServiceMethodDescriptorSupplier("ListAccounts"))
              .build();
        }
      }
    }
    return getListAccountsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<finance.v1.Finance.GetAccountRequest,
      finance.v1.Finance.GetAccountResponse> getGetAccountMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetAccount",
      requestType = finance.v1.Finance.GetAccountRequest.class,
      responseType = finance.v1.Finance.GetAccountResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<finance.v1.Finance.GetAccountRequest,
      finance.v1.Finance.GetAccountResponse> getGetAccountMethod() {
    io.grpc.MethodDescriptor<finance.v1.Finance.GetAccountRequest, finance.v1.Finance.GetAccountResponse> getGetAccountMethod;
    if ((getGetAccountMethod = FinanceServiceGrpc.getGetAccountMethod) == null) {
      synchronized (FinanceServiceGrpc.class) {
        if ((getGetAccountMethod = FinanceServiceGrpc.getGetAccountMethod) == null) {
          FinanceServiceGrpc.getGetAccountMethod = getGetAccountMethod =
              io.grpc.MethodDescriptor.<finance.v1.Finance.GetAccountRequest, finance.v1.Finance.GetAccountResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetAccount"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.GetAccountRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.GetAccountResponse.getDefaultInstance()))
              .setSchemaDescriptor(new FinanceServiceMethodDescriptorSupplier("GetAccount"))
              .build();
        }
      }
    }
    return getGetAccountMethod;
  }

  private static volatile io.grpc.MethodDescriptor<finance.v1.Finance.GetAccountSummaryRequest,
      finance.v1.Finance.GetAccountSummaryResponse> getGetAccountSummaryMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetAccountSummary",
      requestType = finance.v1.Finance.GetAccountSummaryRequest.class,
      responseType = finance.v1.Finance.GetAccountSummaryResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<finance.v1.Finance.GetAccountSummaryRequest,
      finance.v1.Finance.GetAccountSummaryResponse> getGetAccountSummaryMethod() {
    io.grpc.MethodDescriptor<finance.v1.Finance.GetAccountSummaryRequest, finance.v1.Finance.GetAccountSummaryResponse> getGetAccountSummaryMethod;
    if ((getGetAccountSummaryMethod = FinanceServiceGrpc.getGetAccountSummaryMethod) == null) {
      synchronized (FinanceServiceGrpc.class) {
        if ((getGetAccountSummaryMethod = FinanceServiceGrpc.getGetAccountSummaryMethod) == null) {
          FinanceServiceGrpc.getGetAccountSummaryMethod = getGetAccountSummaryMethod =
              io.grpc.MethodDescriptor.<finance.v1.Finance.GetAccountSummaryRequest, finance.v1.Finance.GetAccountSummaryResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetAccountSummary"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.GetAccountSummaryRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.GetAccountSummaryResponse.getDefaultInstance()))
              .setSchemaDescriptor(new FinanceServiceMethodDescriptorSupplier("GetAccountSummary"))
              .build();
        }
      }
    }
    return getGetAccountSummaryMethod;
  }

  private static volatile io.grpc.MethodDescriptor<finance.v1.Finance.ListAccountEntriesRequest,
      finance.v1.Finance.ListAccountEntriesResponse> getListAccountEntriesMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListAccountEntries",
      requestType = finance.v1.Finance.ListAccountEntriesRequest.class,
      responseType = finance.v1.Finance.ListAccountEntriesResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<finance.v1.Finance.ListAccountEntriesRequest,
      finance.v1.Finance.ListAccountEntriesResponse> getListAccountEntriesMethod() {
    io.grpc.MethodDescriptor<finance.v1.Finance.ListAccountEntriesRequest, finance.v1.Finance.ListAccountEntriesResponse> getListAccountEntriesMethod;
    if ((getListAccountEntriesMethod = FinanceServiceGrpc.getListAccountEntriesMethod) == null) {
      synchronized (FinanceServiceGrpc.class) {
        if ((getListAccountEntriesMethod = FinanceServiceGrpc.getListAccountEntriesMethod) == null) {
          FinanceServiceGrpc.getListAccountEntriesMethod = getListAccountEntriesMethod =
              io.grpc.MethodDescriptor.<finance.v1.Finance.ListAccountEntriesRequest, finance.v1.Finance.ListAccountEntriesResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListAccountEntries"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.ListAccountEntriesRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.ListAccountEntriesResponse.getDefaultInstance()))
              .setSchemaDescriptor(new FinanceServiceMethodDescriptorSupplier("ListAccountEntries"))
              .build();
        }
      }
    }
    return getListAccountEntriesMethod;
  }

  private static volatile io.grpc.MethodDescriptor<finance.v1.Finance.ListAccountAccessRequest,
      finance.v1.Finance.ListAccountAccessResponse> getListAccountAccessMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListAccountAccess",
      requestType = finance.v1.Finance.ListAccountAccessRequest.class,
      responseType = finance.v1.Finance.ListAccountAccessResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<finance.v1.Finance.ListAccountAccessRequest,
      finance.v1.Finance.ListAccountAccessResponse> getListAccountAccessMethod() {
    io.grpc.MethodDescriptor<finance.v1.Finance.ListAccountAccessRequest, finance.v1.Finance.ListAccountAccessResponse> getListAccountAccessMethod;
    if ((getListAccountAccessMethod = FinanceServiceGrpc.getListAccountAccessMethod) == null) {
      synchronized (FinanceServiceGrpc.class) {
        if ((getListAccountAccessMethod = FinanceServiceGrpc.getListAccountAccessMethod) == null) {
          FinanceServiceGrpc.getListAccountAccessMethod = getListAccountAccessMethod =
              io.grpc.MethodDescriptor.<finance.v1.Finance.ListAccountAccessRequest, finance.v1.Finance.ListAccountAccessResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListAccountAccess"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.ListAccountAccessRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.ListAccountAccessResponse.getDefaultInstance()))
              .setSchemaDescriptor(new FinanceServiceMethodDescriptorSupplier("ListAccountAccess"))
              .build();
        }
      }
    }
    return getListAccountAccessMethod;
  }

  private static volatile io.grpc.MethodDescriptor<finance.v1.Finance.ListCategoriesRequest,
      finance.v1.Finance.ListCategoriesResponse> getListCategoriesMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListCategories",
      requestType = finance.v1.Finance.ListCategoriesRequest.class,
      responseType = finance.v1.Finance.ListCategoriesResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<finance.v1.Finance.ListCategoriesRequest,
      finance.v1.Finance.ListCategoriesResponse> getListCategoriesMethod() {
    io.grpc.MethodDescriptor<finance.v1.Finance.ListCategoriesRequest, finance.v1.Finance.ListCategoriesResponse> getListCategoriesMethod;
    if ((getListCategoriesMethod = FinanceServiceGrpc.getListCategoriesMethod) == null) {
      synchronized (FinanceServiceGrpc.class) {
        if ((getListCategoriesMethod = FinanceServiceGrpc.getListCategoriesMethod) == null) {
          FinanceServiceGrpc.getListCategoriesMethod = getListCategoriesMethod =
              io.grpc.MethodDescriptor.<finance.v1.Finance.ListCategoriesRequest, finance.v1.Finance.ListCategoriesResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListCategories"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.ListCategoriesRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.ListCategoriesResponse.getDefaultInstance()))
              .setSchemaDescriptor(new FinanceServiceMethodDescriptorSupplier("ListCategories"))
              .build();
        }
      }
    }
    return getListCategoriesMethod;
  }

  private static volatile io.grpc.MethodDescriptor<finance.v1.Finance.ListSystemCategoriesRequest,
      finance.v1.Finance.ListSystemCategoriesResponse> getListSystemCategoriesMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListSystemCategories",
      requestType = finance.v1.Finance.ListSystemCategoriesRequest.class,
      responseType = finance.v1.Finance.ListSystemCategoriesResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<finance.v1.Finance.ListSystemCategoriesRequest,
      finance.v1.Finance.ListSystemCategoriesResponse> getListSystemCategoriesMethod() {
    io.grpc.MethodDescriptor<finance.v1.Finance.ListSystemCategoriesRequest, finance.v1.Finance.ListSystemCategoriesResponse> getListSystemCategoriesMethod;
    if ((getListSystemCategoriesMethod = FinanceServiceGrpc.getListSystemCategoriesMethod) == null) {
      synchronized (FinanceServiceGrpc.class) {
        if ((getListSystemCategoriesMethod = FinanceServiceGrpc.getListSystemCategoriesMethod) == null) {
          FinanceServiceGrpc.getListSystemCategoriesMethod = getListSystemCategoriesMethod =
              io.grpc.MethodDescriptor.<finance.v1.Finance.ListSystemCategoriesRequest, finance.v1.Finance.ListSystemCategoriesResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListSystemCategories"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.ListSystemCategoriesRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.ListSystemCategoriesResponse.getDefaultInstance()))
              .setSchemaDescriptor(new FinanceServiceMethodDescriptorSupplier("ListSystemCategories"))
              .build();
        }
      }
    }
    return getListSystemCategoriesMethod;
  }

  private static volatile io.grpc.MethodDescriptor<finance.v1.Finance.PutSystemCategoryRequest,
      finance.v1.Finance.PutSystemCategoryResponse> getPutSystemCategoryMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "PutSystemCategory",
      requestType = finance.v1.Finance.PutSystemCategoryRequest.class,
      responseType = finance.v1.Finance.PutSystemCategoryResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<finance.v1.Finance.PutSystemCategoryRequest,
      finance.v1.Finance.PutSystemCategoryResponse> getPutSystemCategoryMethod() {
    io.grpc.MethodDescriptor<finance.v1.Finance.PutSystemCategoryRequest, finance.v1.Finance.PutSystemCategoryResponse> getPutSystemCategoryMethod;
    if ((getPutSystemCategoryMethod = FinanceServiceGrpc.getPutSystemCategoryMethod) == null) {
      synchronized (FinanceServiceGrpc.class) {
        if ((getPutSystemCategoryMethod = FinanceServiceGrpc.getPutSystemCategoryMethod) == null) {
          FinanceServiceGrpc.getPutSystemCategoryMethod = getPutSystemCategoryMethod =
              io.grpc.MethodDescriptor.<finance.v1.Finance.PutSystemCategoryRequest, finance.v1.Finance.PutSystemCategoryResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "PutSystemCategory"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.PutSystemCategoryRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.PutSystemCategoryResponse.getDefaultInstance()))
              .setSchemaDescriptor(new FinanceServiceMethodDescriptorSupplier("PutSystemCategory"))
              .build();
        }
      }
    }
    return getPutSystemCategoryMethod;
  }

  private static volatile io.grpc.MethodDescriptor<finance.v1.Finance.ArchiveSystemCategoryRequest,
      finance.v1.Finance.ArchiveSystemCategoryResponse> getArchiveSystemCategoryMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ArchiveSystemCategory",
      requestType = finance.v1.Finance.ArchiveSystemCategoryRequest.class,
      responseType = finance.v1.Finance.ArchiveSystemCategoryResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<finance.v1.Finance.ArchiveSystemCategoryRequest,
      finance.v1.Finance.ArchiveSystemCategoryResponse> getArchiveSystemCategoryMethod() {
    io.grpc.MethodDescriptor<finance.v1.Finance.ArchiveSystemCategoryRequest, finance.v1.Finance.ArchiveSystemCategoryResponse> getArchiveSystemCategoryMethod;
    if ((getArchiveSystemCategoryMethod = FinanceServiceGrpc.getArchiveSystemCategoryMethod) == null) {
      synchronized (FinanceServiceGrpc.class) {
        if ((getArchiveSystemCategoryMethod = FinanceServiceGrpc.getArchiveSystemCategoryMethod) == null) {
          FinanceServiceGrpc.getArchiveSystemCategoryMethod = getArchiveSystemCategoryMethod =
              io.grpc.MethodDescriptor.<finance.v1.Finance.ArchiveSystemCategoryRequest, finance.v1.Finance.ArchiveSystemCategoryResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ArchiveSystemCategory"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.ArchiveSystemCategoryRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.ArchiveSystemCategoryResponse.getDefaultInstance()))
              .setSchemaDescriptor(new FinanceServiceMethodDescriptorSupplier("ArchiveSystemCategory"))
              .build();
        }
      }
    }
    return getArchiveSystemCategoryMethod;
  }

  private static volatile io.grpc.MethodDescriptor<finance.v1.Finance.RestoreSystemCategoryRequest,
      finance.v1.Finance.RestoreSystemCategoryResponse> getRestoreSystemCategoryMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "RestoreSystemCategory",
      requestType = finance.v1.Finance.RestoreSystemCategoryRequest.class,
      responseType = finance.v1.Finance.RestoreSystemCategoryResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<finance.v1.Finance.RestoreSystemCategoryRequest,
      finance.v1.Finance.RestoreSystemCategoryResponse> getRestoreSystemCategoryMethod() {
    io.grpc.MethodDescriptor<finance.v1.Finance.RestoreSystemCategoryRequest, finance.v1.Finance.RestoreSystemCategoryResponse> getRestoreSystemCategoryMethod;
    if ((getRestoreSystemCategoryMethod = FinanceServiceGrpc.getRestoreSystemCategoryMethod) == null) {
      synchronized (FinanceServiceGrpc.class) {
        if ((getRestoreSystemCategoryMethod = FinanceServiceGrpc.getRestoreSystemCategoryMethod) == null) {
          FinanceServiceGrpc.getRestoreSystemCategoryMethod = getRestoreSystemCategoryMethod =
              io.grpc.MethodDescriptor.<finance.v1.Finance.RestoreSystemCategoryRequest, finance.v1.Finance.RestoreSystemCategoryResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "RestoreSystemCategory"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.RestoreSystemCategoryRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.RestoreSystemCategoryResponse.getDefaultInstance()))
              .setSchemaDescriptor(new FinanceServiceMethodDescriptorSupplier("RestoreSystemCategory"))
              .build();
        }
      }
    }
    return getRestoreSystemCategoryMethod;
  }

  private static volatile io.grpc.MethodDescriptor<finance.v1.Finance.ListTransactionsRequest,
      finance.v1.Finance.ListTransactionsResponse> getListTransactionsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListTransactions",
      requestType = finance.v1.Finance.ListTransactionsRequest.class,
      responseType = finance.v1.Finance.ListTransactionsResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<finance.v1.Finance.ListTransactionsRequest,
      finance.v1.Finance.ListTransactionsResponse> getListTransactionsMethod() {
    io.grpc.MethodDescriptor<finance.v1.Finance.ListTransactionsRequest, finance.v1.Finance.ListTransactionsResponse> getListTransactionsMethod;
    if ((getListTransactionsMethod = FinanceServiceGrpc.getListTransactionsMethod) == null) {
      synchronized (FinanceServiceGrpc.class) {
        if ((getListTransactionsMethod = FinanceServiceGrpc.getListTransactionsMethod) == null) {
          FinanceServiceGrpc.getListTransactionsMethod = getListTransactionsMethod =
              io.grpc.MethodDescriptor.<finance.v1.Finance.ListTransactionsRequest, finance.v1.Finance.ListTransactionsResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListTransactions"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.ListTransactionsRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.ListTransactionsResponse.getDefaultInstance()))
              .setSchemaDescriptor(new FinanceServiceMethodDescriptorSupplier("ListTransactions"))
              .build();
        }
      }
    }
    return getListTransactionsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<finance.v1.Finance.GetTransactionRequest,
      finance.v1.Finance.GetTransactionResponse> getGetTransactionMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetTransaction",
      requestType = finance.v1.Finance.GetTransactionRequest.class,
      responseType = finance.v1.Finance.GetTransactionResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<finance.v1.Finance.GetTransactionRequest,
      finance.v1.Finance.GetTransactionResponse> getGetTransactionMethod() {
    io.grpc.MethodDescriptor<finance.v1.Finance.GetTransactionRequest, finance.v1.Finance.GetTransactionResponse> getGetTransactionMethod;
    if ((getGetTransactionMethod = FinanceServiceGrpc.getGetTransactionMethod) == null) {
      synchronized (FinanceServiceGrpc.class) {
        if ((getGetTransactionMethod = FinanceServiceGrpc.getGetTransactionMethod) == null) {
          FinanceServiceGrpc.getGetTransactionMethod = getGetTransactionMethod =
              io.grpc.MethodDescriptor.<finance.v1.Finance.GetTransactionRequest, finance.v1.Finance.GetTransactionResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetTransaction"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.GetTransactionRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.GetTransactionResponse.getDefaultInstance()))
              .setSchemaDescriptor(new FinanceServiceMethodDescriptorSupplier("GetTransaction"))
              .build();
        }
      }
    }
    return getGetTransactionMethod;
  }

  private static volatile io.grpc.MethodDescriptor<finance.v1.Finance.ListRefundsRequest,
      finance.v1.Finance.ListRefundsResponse> getListRefundsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListRefunds",
      requestType = finance.v1.Finance.ListRefundsRequest.class,
      responseType = finance.v1.Finance.ListRefundsResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<finance.v1.Finance.ListRefundsRequest,
      finance.v1.Finance.ListRefundsResponse> getListRefundsMethod() {
    io.grpc.MethodDescriptor<finance.v1.Finance.ListRefundsRequest, finance.v1.Finance.ListRefundsResponse> getListRefundsMethod;
    if ((getListRefundsMethod = FinanceServiceGrpc.getListRefundsMethod) == null) {
      synchronized (FinanceServiceGrpc.class) {
        if ((getListRefundsMethod = FinanceServiceGrpc.getListRefundsMethod) == null) {
          FinanceServiceGrpc.getListRefundsMethod = getListRefundsMethod =
              io.grpc.MethodDescriptor.<finance.v1.Finance.ListRefundsRequest, finance.v1.Finance.ListRefundsResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListRefunds"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.ListRefundsRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.ListRefundsResponse.getDefaultInstance()))
              .setSchemaDescriptor(new FinanceServiceMethodDescriptorSupplier("ListRefunds"))
              .build();
        }
      }
    }
    return getListRefundsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<finance.v1.Finance.ListBudgetsRequest,
      finance.v1.Finance.ListBudgetsResponse> getListBudgetsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListBudgets",
      requestType = finance.v1.Finance.ListBudgetsRequest.class,
      responseType = finance.v1.Finance.ListBudgetsResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<finance.v1.Finance.ListBudgetsRequest,
      finance.v1.Finance.ListBudgetsResponse> getListBudgetsMethod() {
    io.grpc.MethodDescriptor<finance.v1.Finance.ListBudgetsRequest, finance.v1.Finance.ListBudgetsResponse> getListBudgetsMethod;
    if ((getListBudgetsMethod = FinanceServiceGrpc.getListBudgetsMethod) == null) {
      synchronized (FinanceServiceGrpc.class) {
        if ((getListBudgetsMethod = FinanceServiceGrpc.getListBudgetsMethod) == null) {
          FinanceServiceGrpc.getListBudgetsMethod = getListBudgetsMethod =
              io.grpc.MethodDescriptor.<finance.v1.Finance.ListBudgetsRequest, finance.v1.Finance.ListBudgetsResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListBudgets"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.ListBudgetsRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.ListBudgetsResponse.getDefaultInstance()))
              .setSchemaDescriptor(new FinanceServiceMethodDescriptorSupplier("ListBudgets"))
              .build();
        }
      }
    }
    return getListBudgetsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<finance.v1.Finance.ListBudgetHistoryRequest,
      finance.v1.Finance.ListBudgetHistoryResponse> getListBudgetHistoryMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListBudgetHistory",
      requestType = finance.v1.Finance.ListBudgetHistoryRequest.class,
      responseType = finance.v1.Finance.ListBudgetHistoryResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<finance.v1.Finance.ListBudgetHistoryRequest,
      finance.v1.Finance.ListBudgetHistoryResponse> getListBudgetHistoryMethod() {
    io.grpc.MethodDescriptor<finance.v1.Finance.ListBudgetHistoryRequest, finance.v1.Finance.ListBudgetHistoryResponse> getListBudgetHistoryMethod;
    if ((getListBudgetHistoryMethod = FinanceServiceGrpc.getListBudgetHistoryMethod) == null) {
      synchronized (FinanceServiceGrpc.class) {
        if ((getListBudgetHistoryMethod = FinanceServiceGrpc.getListBudgetHistoryMethod) == null) {
          FinanceServiceGrpc.getListBudgetHistoryMethod = getListBudgetHistoryMethod =
              io.grpc.MethodDescriptor.<finance.v1.Finance.ListBudgetHistoryRequest, finance.v1.Finance.ListBudgetHistoryResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListBudgetHistory"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.ListBudgetHistoryRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.ListBudgetHistoryResponse.getDefaultInstance()))
              .setSchemaDescriptor(new FinanceServiceMethodDescriptorSupplier("ListBudgetHistory"))
              .build();
        }
      }
    }
    return getListBudgetHistoryMethod;
  }

  private static volatile io.grpc.MethodDescriptor<finance.v1.Finance.ListDebtsRequest,
      finance.v1.Finance.ListDebtsResponse> getListDebtsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListDebts",
      requestType = finance.v1.Finance.ListDebtsRequest.class,
      responseType = finance.v1.Finance.ListDebtsResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<finance.v1.Finance.ListDebtsRequest,
      finance.v1.Finance.ListDebtsResponse> getListDebtsMethod() {
    io.grpc.MethodDescriptor<finance.v1.Finance.ListDebtsRequest, finance.v1.Finance.ListDebtsResponse> getListDebtsMethod;
    if ((getListDebtsMethod = FinanceServiceGrpc.getListDebtsMethod) == null) {
      synchronized (FinanceServiceGrpc.class) {
        if ((getListDebtsMethod = FinanceServiceGrpc.getListDebtsMethod) == null) {
          FinanceServiceGrpc.getListDebtsMethod = getListDebtsMethod =
              io.grpc.MethodDescriptor.<finance.v1.Finance.ListDebtsRequest, finance.v1.Finance.ListDebtsResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListDebts"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.ListDebtsRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.ListDebtsResponse.getDefaultInstance()))
              .setSchemaDescriptor(new FinanceServiceMethodDescriptorSupplier("ListDebts"))
              .build();
        }
      }
    }
    return getListDebtsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<finance.v1.Finance.GetDebtRequest,
      finance.v1.Finance.GetDebtResponse> getGetDebtMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetDebt",
      requestType = finance.v1.Finance.GetDebtRequest.class,
      responseType = finance.v1.Finance.GetDebtResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<finance.v1.Finance.GetDebtRequest,
      finance.v1.Finance.GetDebtResponse> getGetDebtMethod() {
    io.grpc.MethodDescriptor<finance.v1.Finance.GetDebtRequest, finance.v1.Finance.GetDebtResponse> getGetDebtMethod;
    if ((getGetDebtMethod = FinanceServiceGrpc.getGetDebtMethod) == null) {
      synchronized (FinanceServiceGrpc.class) {
        if ((getGetDebtMethod = FinanceServiceGrpc.getGetDebtMethod) == null) {
          FinanceServiceGrpc.getGetDebtMethod = getGetDebtMethod =
              io.grpc.MethodDescriptor.<finance.v1.Finance.GetDebtRequest, finance.v1.Finance.GetDebtResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetDebt"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.GetDebtRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.GetDebtResponse.getDefaultInstance()))
              .setSchemaDescriptor(new FinanceServiceMethodDescriptorSupplier("GetDebt"))
              .build();
        }
      }
    }
    return getGetDebtMethod;
  }

  private static volatile io.grpc.MethodDescriptor<finance.v1.Finance.ListDebtPaymentsRequest,
      finance.v1.Finance.ListDebtPaymentsResponse> getListDebtPaymentsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListDebtPayments",
      requestType = finance.v1.Finance.ListDebtPaymentsRequest.class,
      responseType = finance.v1.Finance.ListDebtPaymentsResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<finance.v1.Finance.ListDebtPaymentsRequest,
      finance.v1.Finance.ListDebtPaymentsResponse> getListDebtPaymentsMethod() {
    io.grpc.MethodDescriptor<finance.v1.Finance.ListDebtPaymentsRequest, finance.v1.Finance.ListDebtPaymentsResponse> getListDebtPaymentsMethod;
    if ((getListDebtPaymentsMethod = FinanceServiceGrpc.getListDebtPaymentsMethod) == null) {
      synchronized (FinanceServiceGrpc.class) {
        if ((getListDebtPaymentsMethod = FinanceServiceGrpc.getListDebtPaymentsMethod) == null) {
          FinanceServiceGrpc.getListDebtPaymentsMethod = getListDebtPaymentsMethod =
              io.grpc.MethodDescriptor.<finance.v1.Finance.ListDebtPaymentsRequest, finance.v1.Finance.ListDebtPaymentsResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListDebtPayments"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.ListDebtPaymentsRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.ListDebtPaymentsResponse.getDefaultInstance()))
              .setSchemaDescriptor(new FinanceServiceMethodDescriptorSupplier("ListDebtPayments"))
              .build();
        }
      }
    }
    return getListDebtPaymentsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<finance.v1.Finance.GetQuickAddRequest,
      finance.v1.Finance.GetQuickAddResponse> getGetQuickAddMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetQuickAdd",
      requestType = finance.v1.Finance.GetQuickAddRequest.class,
      responseType = finance.v1.Finance.GetQuickAddResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<finance.v1.Finance.GetQuickAddRequest,
      finance.v1.Finance.GetQuickAddResponse> getGetQuickAddMethod() {
    io.grpc.MethodDescriptor<finance.v1.Finance.GetQuickAddRequest, finance.v1.Finance.GetQuickAddResponse> getGetQuickAddMethod;
    if ((getGetQuickAddMethod = FinanceServiceGrpc.getGetQuickAddMethod) == null) {
      synchronized (FinanceServiceGrpc.class) {
        if ((getGetQuickAddMethod = FinanceServiceGrpc.getGetQuickAddMethod) == null) {
          FinanceServiceGrpc.getGetQuickAddMethod = getGetQuickAddMethod =
              io.grpc.MethodDescriptor.<finance.v1.Finance.GetQuickAddRequest, finance.v1.Finance.GetQuickAddResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetQuickAdd"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.GetQuickAddRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.GetQuickAddResponse.getDefaultInstance()))
              .setSchemaDescriptor(new FinanceServiceMethodDescriptorSupplier("GetQuickAdd"))
              .build();
        }
      }
    }
    return getGetQuickAddMethod;
  }

  private static volatile io.grpc.MethodDescriptor<finance.v1.Finance.GetDashboardRequest,
      finance.v1.Finance.GetDashboardResponse> getGetDashboardMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetDashboard",
      requestType = finance.v1.Finance.GetDashboardRequest.class,
      responseType = finance.v1.Finance.GetDashboardResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<finance.v1.Finance.GetDashboardRequest,
      finance.v1.Finance.GetDashboardResponse> getGetDashboardMethod() {
    io.grpc.MethodDescriptor<finance.v1.Finance.GetDashboardRequest, finance.v1.Finance.GetDashboardResponse> getGetDashboardMethod;
    if ((getGetDashboardMethod = FinanceServiceGrpc.getGetDashboardMethod) == null) {
      synchronized (FinanceServiceGrpc.class) {
        if ((getGetDashboardMethod = FinanceServiceGrpc.getGetDashboardMethod) == null) {
          FinanceServiceGrpc.getGetDashboardMethod = getGetDashboardMethod =
              io.grpc.MethodDescriptor.<finance.v1.Finance.GetDashboardRequest, finance.v1.Finance.GetDashboardResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetDashboard"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.GetDashboardRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.GetDashboardResponse.getDefaultInstance()))
              .setSchemaDescriptor(new FinanceServiceMethodDescriptorSupplier("GetDashboard"))
              .build();
        }
      }
    }
    return getGetDashboardMethod;
  }

  private static volatile io.grpc.MethodDescriptor<finance.v1.Finance.GetReportRequest,
      finance.v1.Finance.GetReportResponse> getGetReportMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetReport",
      requestType = finance.v1.Finance.GetReportRequest.class,
      responseType = finance.v1.Finance.GetReportResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<finance.v1.Finance.GetReportRequest,
      finance.v1.Finance.GetReportResponse> getGetReportMethod() {
    io.grpc.MethodDescriptor<finance.v1.Finance.GetReportRequest, finance.v1.Finance.GetReportResponse> getGetReportMethod;
    if ((getGetReportMethod = FinanceServiceGrpc.getGetReportMethod) == null) {
      synchronized (FinanceServiceGrpc.class) {
        if ((getGetReportMethod = FinanceServiceGrpc.getGetReportMethod) == null) {
          FinanceServiceGrpc.getGetReportMethod = getGetReportMethod =
              io.grpc.MethodDescriptor.<finance.v1.Finance.GetReportRequest, finance.v1.Finance.GetReportResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetReport"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.GetReportRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.GetReportResponse.getDefaultInstance()))
              .setSchemaDescriptor(new FinanceServiceMethodDescriptorSupplier("GetReport"))
              .build();
        }
      }
    }
    return getGetReportMethod;
  }

  private static volatile io.grpc.MethodDescriptor<finance.v1.Finance.ListSavingsGoalsRequest,
      finance.v1.Finance.ListSavingsGoalsResponse> getListSavingsGoalsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListSavingsGoals",
      requestType = finance.v1.Finance.ListSavingsGoalsRequest.class,
      responseType = finance.v1.Finance.ListSavingsGoalsResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<finance.v1.Finance.ListSavingsGoalsRequest,
      finance.v1.Finance.ListSavingsGoalsResponse> getListSavingsGoalsMethod() {
    io.grpc.MethodDescriptor<finance.v1.Finance.ListSavingsGoalsRequest, finance.v1.Finance.ListSavingsGoalsResponse> getListSavingsGoalsMethod;
    if ((getListSavingsGoalsMethod = FinanceServiceGrpc.getListSavingsGoalsMethod) == null) {
      synchronized (FinanceServiceGrpc.class) {
        if ((getListSavingsGoalsMethod = FinanceServiceGrpc.getListSavingsGoalsMethod) == null) {
          FinanceServiceGrpc.getListSavingsGoalsMethod = getListSavingsGoalsMethod =
              io.grpc.MethodDescriptor.<finance.v1.Finance.ListSavingsGoalsRequest, finance.v1.Finance.ListSavingsGoalsResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListSavingsGoals"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.ListSavingsGoalsRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.ListSavingsGoalsResponse.getDefaultInstance()))
              .setSchemaDescriptor(new FinanceServiceMethodDescriptorSupplier("ListSavingsGoals"))
              .build();
        }
      }
    }
    return getListSavingsGoalsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<finance.v1.Finance.GetSavingsGoalRequest,
      finance.v1.Finance.GetSavingsGoalResponse> getGetSavingsGoalMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetSavingsGoal",
      requestType = finance.v1.Finance.GetSavingsGoalRequest.class,
      responseType = finance.v1.Finance.GetSavingsGoalResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<finance.v1.Finance.GetSavingsGoalRequest,
      finance.v1.Finance.GetSavingsGoalResponse> getGetSavingsGoalMethod() {
    io.grpc.MethodDescriptor<finance.v1.Finance.GetSavingsGoalRequest, finance.v1.Finance.GetSavingsGoalResponse> getGetSavingsGoalMethod;
    if ((getGetSavingsGoalMethod = FinanceServiceGrpc.getGetSavingsGoalMethod) == null) {
      synchronized (FinanceServiceGrpc.class) {
        if ((getGetSavingsGoalMethod = FinanceServiceGrpc.getGetSavingsGoalMethod) == null) {
          FinanceServiceGrpc.getGetSavingsGoalMethod = getGetSavingsGoalMethod =
              io.grpc.MethodDescriptor.<finance.v1.Finance.GetSavingsGoalRequest, finance.v1.Finance.GetSavingsGoalResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetSavingsGoal"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.GetSavingsGoalRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.GetSavingsGoalResponse.getDefaultInstance()))
              .setSchemaDescriptor(new FinanceServiceMethodDescriptorSupplier("GetSavingsGoal"))
              .build();
        }
      }
    }
    return getGetSavingsGoalMethod;
  }

  private static volatile io.grpc.MethodDescriptor<finance.v1.Finance.ListSavingsEntriesRequest,
      finance.v1.Finance.ListSavingsEntriesResponse> getListSavingsEntriesMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListSavingsEntries",
      requestType = finance.v1.Finance.ListSavingsEntriesRequest.class,
      responseType = finance.v1.Finance.ListSavingsEntriesResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<finance.v1.Finance.ListSavingsEntriesRequest,
      finance.v1.Finance.ListSavingsEntriesResponse> getListSavingsEntriesMethod() {
    io.grpc.MethodDescriptor<finance.v1.Finance.ListSavingsEntriesRequest, finance.v1.Finance.ListSavingsEntriesResponse> getListSavingsEntriesMethod;
    if ((getListSavingsEntriesMethod = FinanceServiceGrpc.getListSavingsEntriesMethod) == null) {
      synchronized (FinanceServiceGrpc.class) {
        if ((getListSavingsEntriesMethod = FinanceServiceGrpc.getListSavingsEntriesMethod) == null) {
          FinanceServiceGrpc.getListSavingsEntriesMethod = getListSavingsEntriesMethod =
              io.grpc.MethodDescriptor.<finance.v1.Finance.ListSavingsEntriesRequest, finance.v1.Finance.ListSavingsEntriesResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListSavingsEntries"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.ListSavingsEntriesRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.ListSavingsEntriesResponse.getDefaultInstance()))
              .setSchemaDescriptor(new FinanceServiceMethodDescriptorSupplier("ListSavingsEntries"))
              .build();
        }
      }
    }
    return getListSavingsEntriesMethod;
  }

  private static volatile io.grpc.MethodDescriptor<finance.v1.Finance.GetSavingsReportRequest,
      finance.v1.Finance.GetSavingsReportResponse> getGetSavingsReportMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetSavingsReport",
      requestType = finance.v1.Finance.GetSavingsReportRequest.class,
      responseType = finance.v1.Finance.GetSavingsReportResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<finance.v1.Finance.GetSavingsReportRequest,
      finance.v1.Finance.GetSavingsReportResponse> getGetSavingsReportMethod() {
    io.grpc.MethodDescriptor<finance.v1.Finance.GetSavingsReportRequest, finance.v1.Finance.GetSavingsReportResponse> getGetSavingsReportMethod;
    if ((getGetSavingsReportMethod = FinanceServiceGrpc.getGetSavingsReportMethod) == null) {
      synchronized (FinanceServiceGrpc.class) {
        if ((getGetSavingsReportMethod = FinanceServiceGrpc.getGetSavingsReportMethod) == null) {
          FinanceServiceGrpc.getGetSavingsReportMethod = getGetSavingsReportMethod =
              io.grpc.MethodDescriptor.<finance.v1.Finance.GetSavingsReportRequest, finance.v1.Finance.GetSavingsReportResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetSavingsReport"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.GetSavingsReportRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.GetSavingsReportResponse.getDefaultInstance()))
              .setSchemaDescriptor(new FinanceServiceMethodDescriptorSupplier("GetSavingsReport"))
              .build();
        }
      }
    }
    return getGetSavingsReportMethod;
  }

  private static volatile io.grpc.MethodDescriptor<finance.v1.Finance.StreamEventsRequest,
      finance.v1.Finance.StreamEventsResponse> getStreamEventsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "StreamEvents",
      requestType = finance.v1.Finance.StreamEventsRequest.class,
      responseType = finance.v1.Finance.StreamEventsResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.SERVER_STREAMING)
  public static io.grpc.MethodDescriptor<finance.v1.Finance.StreamEventsRequest,
      finance.v1.Finance.StreamEventsResponse> getStreamEventsMethod() {
    io.grpc.MethodDescriptor<finance.v1.Finance.StreamEventsRequest, finance.v1.Finance.StreamEventsResponse> getStreamEventsMethod;
    if ((getStreamEventsMethod = FinanceServiceGrpc.getStreamEventsMethod) == null) {
      synchronized (FinanceServiceGrpc.class) {
        if ((getStreamEventsMethod = FinanceServiceGrpc.getStreamEventsMethod) == null) {
          FinanceServiceGrpc.getStreamEventsMethod = getStreamEventsMethod =
              io.grpc.MethodDescriptor.<finance.v1.Finance.StreamEventsRequest, finance.v1.Finance.StreamEventsResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.SERVER_STREAMING)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "StreamEvents"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.StreamEventsRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.StreamEventsResponse.getDefaultInstance()))
              .setSchemaDescriptor(new FinanceServiceMethodDescriptorSupplier("StreamEvents"))
              .build();
        }
      }
    }
    return getStreamEventsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<finance.v1.Finance.GetSettingsRequest,
      finance.v1.Finance.GetSettingsResponse> getGetSettingsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetSettings",
      requestType = finance.v1.Finance.GetSettingsRequest.class,
      responseType = finance.v1.Finance.GetSettingsResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<finance.v1.Finance.GetSettingsRequest,
      finance.v1.Finance.GetSettingsResponse> getGetSettingsMethod() {
    io.grpc.MethodDescriptor<finance.v1.Finance.GetSettingsRequest, finance.v1.Finance.GetSettingsResponse> getGetSettingsMethod;
    if ((getGetSettingsMethod = FinanceServiceGrpc.getGetSettingsMethod) == null) {
      synchronized (FinanceServiceGrpc.class) {
        if ((getGetSettingsMethod = FinanceServiceGrpc.getGetSettingsMethod) == null) {
          FinanceServiceGrpc.getGetSettingsMethod = getGetSettingsMethod =
              io.grpc.MethodDescriptor.<finance.v1.Finance.GetSettingsRequest, finance.v1.Finance.GetSettingsResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetSettings"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.GetSettingsRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.GetSettingsResponse.getDefaultInstance()))
              .setSchemaDescriptor(new FinanceServiceMethodDescriptorSupplier("GetSettings"))
              .build();
        }
      }
    }
    return getGetSettingsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<finance.v1.Finance.CreateAccountRequest,
      finance.v1.Finance.CreateAccountResponse> getCreateAccountMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CreateAccount",
      requestType = finance.v1.Finance.CreateAccountRequest.class,
      responseType = finance.v1.Finance.CreateAccountResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<finance.v1.Finance.CreateAccountRequest,
      finance.v1.Finance.CreateAccountResponse> getCreateAccountMethod() {
    io.grpc.MethodDescriptor<finance.v1.Finance.CreateAccountRequest, finance.v1.Finance.CreateAccountResponse> getCreateAccountMethod;
    if ((getCreateAccountMethod = FinanceServiceGrpc.getCreateAccountMethod) == null) {
      synchronized (FinanceServiceGrpc.class) {
        if ((getCreateAccountMethod = FinanceServiceGrpc.getCreateAccountMethod) == null) {
          FinanceServiceGrpc.getCreateAccountMethod = getCreateAccountMethod =
              io.grpc.MethodDescriptor.<finance.v1.Finance.CreateAccountRequest, finance.v1.Finance.CreateAccountResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CreateAccount"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.CreateAccountRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.CreateAccountResponse.getDefaultInstance()))
              .setSchemaDescriptor(new FinanceServiceMethodDescriptorSupplier("CreateAccount"))
              .build();
        }
      }
    }
    return getCreateAccountMethod;
  }

  private static volatile io.grpc.MethodDescriptor<finance.v1.Finance.UpdateAccountRequest,
      finance.v1.Finance.UpdateAccountResponse> getUpdateAccountMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "UpdateAccount",
      requestType = finance.v1.Finance.UpdateAccountRequest.class,
      responseType = finance.v1.Finance.UpdateAccountResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<finance.v1.Finance.UpdateAccountRequest,
      finance.v1.Finance.UpdateAccountResponse> getUpdateAccountMethod() {
    io.grpc.MethodDescriptor<finance.v1.Finance.UpdateAccountRequest, finance.v1.Finance.UpdateAccountResponse> getUpdateAccountMethod;
    if ((getUpdateAccountMethod = FinanceServiceGrpc.getUpdateAccountMethod) == null) {
      synchronized (FinanceServiceGrpc.class) {
        if ((getUpdateAccountMethod = FinanceServiceGrpc.getUpdateAccountMethod) == null) {
          FinanceServiceGrpc.getUpdateAccountMethod = getUpdateAccountMethod =
              io.grpc.MethodDescriptor.<finance.v1.Finance.UpdateAccountRequest, finance.v1.Finance.UpdateAccountResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UpdateAccount"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.UpdateAccountRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.UpdateAccountResponse.getDefaultInstance()))
              .setSchemaDescriptor(new FinanceServiceMethodDescriptorSupplier("UpdateAccount"))
              .build();
        }
      }
    }
    return getUpdateAccountMethod;
  }

  private static volatile io.grpc.MethodDescriptor<finance.v1.Finance.AdjustAccountBalanceRequest,
      finance.v1.Finance.AdjustAccountBalanceResponse> getAdjustAccountBalanceMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "AdjustAccountBalance",
      requestType = finance.v1.Finance.AdjustAccountBalanceRequest.class,
      responseType = finance.v1.Finance.AdjustAccountBalanceResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<finance.v1.Finance.AdjustAccountBalanceRequest,
      finance.v1.Finance.AdjustAccountBalanceResponse> getAdjustAccountBalanceMethod() {
    io.grpc.MethodDescriptor<finance.v1.Finance.AdjustAccountBalanceRequest, finance.v1.Finance.AdjustAccountBalanceResponse> getAdjustAccountBalanceMethod;
    if ((getAdjustAccountBalanceMethod = FinanceServiceGrpc.getAdjustAccountBalanceMethod) == null) {
      synchronized (FinanceServiceGrpc.class) {
        if ((getAdjustAccountBalanceMethod = FinanceServiceGrpc.getAdjustAccountBalanceMethod) == null) {
          FinanceServiceGrpc.getAdjustAccountBalanceMethod = getAdjustAccountBalanceMethod =
              io.grpc.MethodDescriptor.<finance.v1.Finance.AdjustAccountBalanceRequest, finance.v1.Finance.AdjustAccountBalanceResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "AdjustAccountBalance"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.AdjustAccountBalanceRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.AdjustAccountBalanceResponse.getDefaultInstance()))
              .setSchemaDescriptor(new FinanceServiceMethodDescriptorSupplier("AdjustAccountBalance"))
              .build();
        }
      }
    }
    return getAdjustAccountBalanceMethod;
  }

  private static volatile io.grpc.MethodDescriptor<finance.v1.Finance.SetAccountAccessRequest,
      finance.v1.Finance.SetAccountAccessResponse> getSetAccountAccessMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "SetAccountAccess",
      requestType = finance.v1.Finance.SetAccountAccessRequest.class,
      responseType = finance.v1.Finance.SetAccountAccessResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<finance.v1.Finance.SetAccountAccessRequest,
      finance.v1.Finance.SetAccountAccessResponse> getSetAccountAccessMethod() {
    io.grpc.MethodDescriptor<finance.v1.Finance.SetAccountAccessRequest, finance.v1.Finance.SetAccountAccessResponse> getSetAccountAccessMethod;
    if ((getSetAccountAccessMethod = FinanceServiceGrpc.getSetAccountAccessMethod) == null) {
      synchronized (FinanceServiceGrpc.class) {
        if ((getSetAccountAccessMethod = FinanceServiceGrpc.getSetAccountAccessMethod) == null) {
          FinanceServiceGrpc.getSetAccountAccessMethod = getSetAccountAccessMethod =
              io.grpc.MethodDescriptor.<finance.v1.Finance.SetAccountAccessRequest, finance.v1.Finance.SetAccountAccessResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "SetAccountAccess"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.SetAccountAccessRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.SetAccountAccessResponse.getDefaultInstance()))
              .setSchemaDescriptor(new FinanceServiceMethodDescriptorSupplier("SetAccountAccess"))
              .build();
        }
      }
    }
    return getSetAccountAccessMethod;
  }

  private static volatile io.grpc.MethodDescriptor<finance.v1.Finance.ArchiveAccountRequest,
      finance.v1.Finance.ArchiveAccountResponse> getArchiveAccountMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ArchiveAccount",
      requestType = finance.v1.Finance.ArchiveAccountRequest.class,
      responseType = finance.v1.Finance.ArchiveAccountResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<finance.v1.Finance.ArchiveAccountRequest,
      finance.v1.Finance.ArchiveAccountResponse> getArchiveAccountMethod() {
    io.grpc.MethodDescriptor<finance.v1.Finance.ArchiveAccountRequest, finance.v1.Finance.ArchiveAccountResponse> getArchiveAccountMethod;
    if ((getArchiveAccountMethod = FinanceServiceGrpc.getArchiveAccountMethod) == null) {
      synchronized (FinanceServiceGrpc.class) {
        if ((getArchiveAccountMethod = FinanceServiceGrpc.getArchiveAccountMethod) == null) {
          FinanceServiceGrpc.getArchiveAccountMethod = getArchiveAccountMethod =
              io.grpc.MethodDescriptor.<finance.v1.Finance.ArchiveAccountRequest, finance.v1.Finance.ArchiveAccountResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ArchiveAccount"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.ArchiveAccountRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.ArchiveAccountResponse.getDefaultInstance()))
              .setSchemaDescriptor(new FinanceServiceMethodDescriptorSupplier("ArchiveAccount"))
              .build();
        }
      }
    }
    return getArchiveAccountMethod;
  }

  private static volatile io.grpc.MethodDescriptor<finance.v1.Finance.RestoreAccountRequest,
      finance.v1.Finance.RestoreAccountResponse> getRestoreAccountMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "RestoreAccount",
      requestType = finance.v1.Finance.RestoreAccountRequest.class,
      responseType = finance.v1.Finance.RestoreAccountResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<finance.v1.Finance.RestoreAccountRequest,
      finance.v1.Finance.RestoreAccountResponse> getRestoreAccountMethod() {
    io.grpc.MethodDescriptor<finance.v1.Finance.RestoreAccountRequest, finance.v1.Finance.RestoreAccountResponse> getRestoreAccountMethod;
    if ((getRestoreAccountMethod = FinanceServiceGrpc.getRestoreAccountMethod) == null) {
      synchronized (FinanceServiceGrpc.class) {
        if ((getRestoreAccountMethod = FinanceServiceGrpc.getRestoreAccountMethod) == null) {
          FinanceServiceGrpc.getRestoreAccountMethod = getRestoreAccountMethod =
              io.grpc.MethodDescriptor.<finance.v1.Finance.RestoreAccountRequest, finance.v1.Finance.RestoreAccountResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "RestoreAccount"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.RestoreAccountRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.RestoreAccountResponse.getDefaultInstance()))
              .setSchemaDescriptor(new FinanceServiceMethodDescriptorSupplier("RestoreAccount"))
              .build();
        }
      }
    }
    return getRestoreAccountMethod;
  }

  private static volatile io.grpc.MethodDescriptor<finance.v1.Finance.DeleteAccountRequest,
      finance.v1.Finance.DeleteAccountResponse> getDeleteAccountMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "DeleteAccount",
      requestType = finance.v1.Finance.DeleteAccountRequest.class,
      responseType = finance.v1.Finance.DeleteAccountResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<finance.v1.Finance.DeleteAccountRequest,
      finance.v1.Finance.DeleteAccountResponse> getDeleteAccountMethod() {
    io.grpc.MethodDescriptor<finance.v1.Finance.DeleteAccountRequest, finance.v1.Finance.DeleteAccountResponse> getDeleteAccountMethod;
    if ((getDeleteAccountMethod = FinanceServiceGrpc.getDeleteAccountMethod) == null) {
      synchronized (FinanceServiceGrpc.class) {
        if ((getDeleteAccountMethod = FinanceServiceGrpc.getDeleteAccountMethod) == null) {
          FinanceServiceGrpc.getDeleteAccountMethod = getDeleteAccountMethod =
              io.grpc.MethodDescriptor.<finance.v1.Finance.DeleteAccountRequest, finance.v1.Finance.DeleteAccountResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "DeleteAccount"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.DeleteAccountRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.DeleteAccountResponse.getDefaultInstance()))
              .setSchemaDescriptor(new FinanceServiceMethodDescriptorSupplier("DeleteAccount"))
              .build();
        }
      }
    }
    return getDeleteAccountMethod;
  }

  private static volatile io.grpc.MethodDescriptor<finance.v1.Finance.CreateCategoryRequest,
      finance.v1.Finance.CreateCategoryResponse> getCreateCategoryMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CreateCategory",
      requestType = finance.v1.Finance.CreateCategoryRequest.class,
      responseType = finance.v1.Finance.CreateCategoryResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<finance.v1.Finance.CreateCategoryRequest,
      finance.v1.Finance.CreateCategoryResponse> getCreateCategoryMethod() {
    io.grpc.MethodDescriptor<finance.v1.Finance.CreateCategoryRequest, finance.v1.Finance.CreateCategoryResponse> getCreateCategoryMethod;
    if ((getCreateCategoryMethod = FinanceServiceGrpc.getCreateCategoryMethod) == null) {
      synchronized (FinanceServiceGrpc.class) {
        if ((getCreateCategoryMethod = FinanceServiceGrpc.getCreateCategoryMethod) == null) {
          FinanceServiceGrpc.getCreateCategoryMethod = getCreateCategoryMethod =
              io.grpc.MethodDescriptor.<finance.v1.Finance.CreateCategoryRequest, finance.v1.Finance.CreateCategoryResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CreateCategory"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.CreateCategoryRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.CreateCategoryResponse.getDefaultInstance()))
              .setSchemaDescriptor(new FinanceServiceMethodDescriptorSupplier("CreateCategory"))
              .build();
        }
      }
    }
    return getCreateCategoryMethod;
  }

  private static volatile io.grpc.MethodDescriptor<finance.v1.Finance.UpdateCategoryRequest,
      finance.v1.Finance.UpdateCategoryResponse> getUpdateCategoryMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "UpdateCategory",
      requestType = finance.v1.Finance.UpdateCategoryRequest.class,
      responseType = finance.v1.Finance.UpdateCategoryResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<finance.v1.Finance.UpdateCategoryRequest,
      finance.v1.Finance.UpdateCategoryResponse> getUpdateCategoryMethod() {
    io.grpc.MethodDescriptor<finance.v1.Finance.UpdateCategoryRequest, finance.v1.Finance.UpdateCategoryResponse> getUpdateCategoryMethod;
    if ((getUpdateCategoryMethod = FinanceServiceGrpc.getUpdateCategoryMethod) == null) {
      synchronized (FinanceServiceGrpc.class) {
        if ((getUpdateCategoryMethod = FinanceServiceGrpc.getUpdateCategoryMethod) == null) {
          FinanceServiceGrpc.getUpdateCategoryMethod = getUpdateCategoryMethod =
              io.grpc.MethodDescriptor.<finance.v1.Finance.UpdateCategoryRequest, finance.v1.Finance.UpdateCategoryResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UpdateCategory"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.UpdateCategoryRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.UpdateCategoryResponse.getDefaultInstance()))
              .setSchemaDescriptor(new FinanceServiceMethodDescriptorSupplier("UpdateCategory"))
              .build();
        }
      }
    }
    return getUpdateCategoryMethod;
  }

  private static volatile io.grpc.MethodDescriptor<finance.v1.Finance.ArchiveCategoryRequest,
      finance.v1.Finance.ArchiveCategoryResponse> getArchiveCategoryMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ArchiveCategory",
      requestType = finance.v1.Finance.ArchiveCategoryRequest.class,
      responseType = finance.v1.Finance.ArchiveCategoryResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<finance.v1.Finance.ArchiveCategoryRequest,
      finance.v1.Finance.ArchiveCategoryResponse> getArchiveCategoryMethod() {
    io.grpc.MethodDescriptor<finance.v1.Finance.ArchiveCategoryRequest, finance.v1.Finance.ArchiveCategoryResponse> getArchiveCategoryMethod;
    if ((getArchiveCategoryMethod = FinanceServiceGrpc.getArchiveCategoryMethod) == null) {
      synchronized (FinanceServiceGrpc.class) {
        if ((getArchiveCategoryMethod = FinanceServiceGrpc.getArchiveCategoryMethod) == null) {
          FinanceServiceGrpc.getArchiveCategoryMethod = getArchiveCategoryMethod =
              io.grpc.MethodDescriptor.<finance.v1.Finance.ArchiveCategoryRequest, finance.v1.Finance.ArchiveCategoryResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ArchiveCategory"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.ArchiveCategoryRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.ArchiveCategoryResponse.getDefaultInstance()))
              .setSchemaDescriptor(new FinanceServiceMethodDescriptorSupplier("ArchiveCategory"))
              .build();
        }
      }
    }
    return getArchiveCategoryMethod;
  }

  private static volatile io.grpc.MethodDescriptor<finance.v1.Finance.RestoreCategoryRequest,
      finance.v1.Finance.RestoreCategoryResponse> getRestoreCategoryMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "RestoreCategory",
      requestType = finance.v1.Finance.RestoreCategoryRequest.class,
      responseType = finance.v1.Finance.RestoreCategoryResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<finance.v1.Finance.RestoreCategoryRequest,
      finance.v1.Finance.RestoreCategoryResponse> getRestoreCategoryMethod() {
    io.grpc.MethodDescriptor<finance.v1.Finance.RestoreCategoryRequest, finance.v1.Finance.RestoreCategoryResponse> getRestoreCategoryMethod;
    if ((getRestoreCategoryMethod = FinanceServiceGrpc.getRestoreCategoryMethod) == null) {
      synchronized (FinanceServiceGrpc.class) {
        if ((getRestoreCategoryMethod = FinanceServiceGrpc.getRestoreCategoryMethod) == null) {
          FinanceServiceGrpc.getRestoreCategoryMethod = getRestoreCategoryMethod =
              io.grpc.MethodDescriptor.<finance.v1.Finance.RestoreCategoryRequest, finance.v1.Finance.RestoreCategoryResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "RestoreCategory"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.RestoreCategoryRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.RestoreCategoryResponse.getDefaultInstance()))
              .setSchemaDescriptor(new FinanceServiceMethodDescriptorSupplier("RestoreCategory"))
              .build();
        }
      }
    }
    return getRestoreCategoryMethod;
  }

  private static volatile io.grpc.MethodDescriptor<finance.v1.Finance.DeleteCategoryRequest,
      finance.v1.Finance.DeleteCategoryResponse> getDeleteCategoryMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "DeleteCategory",
      requestType = finance.v1.Finance.DeleteCategoryRequest.class,
      responseType = finance.v1.Finance.DeleteCategoryResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<finance.v1.Finance.DeleteCategoryRequest,
      finance.v1.Finance.DeleteCategoryResponse> getDeleteCategoryMethod() {
    io.grpc.MethodDescriptor<finance.v1.Finance.DeleteCategoryRequest, finance.v1.Finance.DeleteCategoryResponse> getDeleteCategoryMethod;
    if ((getDeleteCategoryMethod = FinanceServiceGrpc.getDeleteCategoryMethod) == null) {
      synchronized (FinanceServiceGrpc.class) {
        if ((getDeleteCategoryMethod = FinanceServiceGrpc.getDeleteCategoryMethod) == null) {
          FinanceServiceGrpc.getDeleteCategoryMethod = getDeleteCategoryMethod =
              io.grpc.MethodDescriptor.<finance.v1.Finance.DeleteCategoryRequest, finance.v1.Finance.DeleteCategoryResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "DeleteCategory"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.DeleteCategoryRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.DeleteCategoryResponse.getDefaultInstance()))
              .setSchemaDescriptor(new FinanceServiceMethodDescriptorSupplier("DeleteCategory"))
              .build();
        }
      }
    }
    return getDeleteCategoryMethod;
  }

  private static volatile io.grpc.MethodDescriptor<finance.v1.Finance.ReassignCategoryRequest,
      finance.v1.Finance.ReassignCategoryResponse> getReassignCategoryMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ReassignCategory",
      requestType = finance.v1.Finance.ReassignCategoryRequest.class,
      responseType = finance.v1.Finance.ReassignCategoryResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<finance.v1.Finance.ReassignCategoryRequest,
      finance.v1.Finance.ReassignCategoryResponse> getReassignCategoryMethod() {
    io.grpc.MethodDescriptor<finance.v1.Finance.ReassignCategoryRequest, finance.v1.Finance.ReassignCategoryResponse> getReassignCategoryMethod;
    if ((getReassignCategoryMethod = FinanceServiceGrpc.getReassignCategoryMethod) == null) {
      synchronized (FinanceServiceGrpc.class) {
        if ((getReassignCategoryMethod = FinanceServiceGrpc.getReassignCategoryMethod) == null) {
          FinanceServiceGrpc.getReassignCategoryMethod = getReassignCategoryMethod =
              io.grpc.MethodDescriptor.<finance.v1.Finance.ReassignCategoryRequest, finance.v1.Finance.ReassignCategoryResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ReassignCategory"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.ReassignCategoryRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.ReassignCategoryResponse.getDefaultInstance()))
              .setSchemaDescriptor(new FinanceServiceMethodDescriptorSupplier("ReassignCategory"))
              .build();
        }
      }
    }
    return getReassignCategoryMethod;
  }

  private static volatile io.grpc.MethodDescriptor<finance.v1.Finance.PreviewAccountMoveRequest,
      finance.v1.Finance.PreviewAccountMoveResponse> getPreviewAccountMoveMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "PreviewAccountMove",
      requestType = finance.v1.Finance.PreviewAccountMoveRequest.class,
      responseType = finance.v1.Finance.PreviewAccountMoveResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<finance.v1.Finance.PreviewAccountMoveRequest,
      finance.v1.Finance.PreviewAccountMoveResponse> getPreviewAccountMoveMethod() {
    io.grpc.MethodDescriptor<finance.v1.Finance.PreviewAccountMoveRequest, finance.v1.Finance.PreviewAccountMoveResponse> getPreviewAccountMoveMethod;
    if ((getPreviewAccountMoveMethod = FinanceServiceGrpc.getPreviewAccountMoveMethod) == null) {
      synchronized (FinanceServiceGrpc.class) {
        if ((getPreviewAccountMoveMethod = FinanceServiceGrpc.getPreviewAccountMoveMethod) == null) {
          FinanceServiceGrpc.getPreviewAccountMoveMethod = getPreviewAccountMoveMethod =
              io.grpc.MethodDescriptor.<finance.v1.Finance.PreviewAccountMoveRequest, finance.v1.Finance.PreviewAccountMoveResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "PreviewAccountMove"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.PreviewAccountMoveRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.PreviewAccountMoveResponse.getDefaultInstance()))
              .setSchemaDescriptor(new FinanceServiceMethodDescriptorSupplier("PreviewAccountMove"))
              .build();
        }
      }
    }
    return getPreviewAccountMoveMethod;
  }

  private static volatile io.grpc.MethodDescriptor<finance.v1.Finance.MoveAccountsRequest,
      finance.v1.Finance.MoveAccountsResponse> getMoveAccountsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "MoveAccounts",
      requestType = finance.v1.Finance.MoveAccountsRequest.class,
      responseType = finance.v1.Finance.MoveAccountsResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<finance.v1.Finance.MoveAccountsRequest,
      finance.v1.Finance.MoveAccountsResponse> getMoveAccountsMethod() {
    io.grpc.MethodDescriptor<finance.v1.Finance.MoveAccountsRequest, finance.v1.Finance.MoveAccountsResponse> getMoveAccountsMethod;
    if ((getMoveAccountsMethod = FinanceServiceGrpc.getMoveAccountsMethod) == null) {
      synchronized (FinanceServiceGrpc.class) {
        if ((getMoveAccountsMethod = FinanceServiceGrpc.getMoveAccountsMethod) == null) {
          FinanceServiceGrpc.getMoveAccountsMethod = getMoveAccountsMethod =
              io.grpc.MethodDescriptor.<finance.v1.Finance.MoveAccountsRequest, finance.v1.Finance.MoveAccountsResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "MoveAccounts"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.MoveAccountsRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.MoveAccountsResponse.getDefaultInstance()))
              .setSchemaDescriptor(new FinanceServiceMethodDescriptorSupplier("MoveAccounts"))
              .build();
        }
      }
    }
    return getMoveAccountsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<finance.v1.Finance.CreateTransactionRequest,
      finance.v1.Finance.CreateTransactionResponse> getCreateTransactionMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CreateTransaction",
      requestType = finance.v1.Finance.CreateTransactionRequest.class,
      responseType = finance.v1.Finance.CreateTransactionResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<finance.v1.Finance.CreateTransactionRequest,
      finance.v1.Finance.CreateTransactionResponse> getCreateTransactionMethod() {
    io.grpc.MethodDescriptor<finance.v1.Finance.CreateTransactionRequest, finance.v1.Finance.CreateTransactionResponse> getCreateTransactionMethod;
    if ((getCreateTransactionMethod = FinanceServiceGrpc.getCreateTransactionMethod) == null) {
      synchronized (FinanceServiceGrpc.class) {
        if ((getCreateTransactionMethod = FinanceServiceGrpc.getCreateTransactionMethod) == null) {
          FinanceServiceGrpc.getCreateTransactionMethod = getCreateTransactionMethod =
              io.grpc.MethodDescriptor.<finance.v1.Finance.CreateTransactionRequest, finance.v1.Finance.CreateTransactionResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CreateTransaction"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.CreateTransactionRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.CreateTransactionResponse.getDefaultInstance()))
              .setSchemaDescriptor(new FinanceServiceMethodDescriptorSupplier("CreateTransaction"))
              .build();
        }
      }
    }
    return getCreateTransactionMethod;
  }

  private static volatile io.grpc.MethodDescriptor<finance.v1.Finance.UpdateTransactionRequest,
      finance.v1.Finance.UpdateTransactionResponse> getUpdateTransactionMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "UpdateTransaction",
      requestType = finance.v1.Finance.UpdateTransactionRequest.class,
      responseType = finance.v1.Finance.UpdateTransactionResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<finance.v1.Finance.UpdateTransactionRequest,
      finance.v1.Finance.UpdateTransactionResponse> getUpdateTransactionMethod() {
    io.grpc.MethodDescriptor<finance.v1.Finance.UpdateTransactionRequest, finance.v1.Finance.UpdateTransactionResponse> getUpdateTransactionMethod;
    if ((getUpdateTransactionMethod = FinanceServiceGrpc.getUpdateTransactionMethod) == null) {
      synchronized (FinanceServiceGrpc.class) {
        if ((getUpdateTransactionMethod = FinanceServiceGrpc.getUpdateTransactionMethod) == null) {
          FinanceServiceGrpc.getUpdateTransactionMethod = getUpdateTransactionMethod =
              io.grpc.MethodDescriptor.<finance.v1.Finance.UpdateTransactionRequest, finance.v1.Finance.UpdateTransactionResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UpdateTransaction"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.UpdateTransactionRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.UpdateTransactionResponse.getDefaultInstance()))
              .setSchemaDescriptor(new FinanceServiceMethodDescriptorSupplier("UpdateTransaction"))
              .build();
        }
      }
    }
    return getUpdateTransactionMethod;
  }

  private static volatile io.grpc.MethodDescriptor<finance.v1.Finance.ListTransactionEventsRequest,
      finance.v1.Finance.ListTransactionEventsResponse> getListTransactionEventsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListTransactionEvents",
      requestType = finance.v1.Finance.ListTransactionEventsRequest.class,
      responseType = finance.v1.Finance.ListTransactionEventsResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<finance.v1.Finance.ListTransactionEventsRequest,
      finance.v1.Finance.ListTransactionEventsResponse> getListTransactionEventsMethod() {
    io.grpc.MethodDescriptor<finance.v1.Finance.ListTransactionEventsRequest, finance.v1.Finance.ListTransactionEventsResponse> getListTransactionEventsMethod;
    if ((getListTransactionEventsMethod = FinanceServiceGrpc.getListTransactionEventsMethod) == null) {
      synchronized (FinanceServiceGrpc.class) {
        if ((getListTransactionEventsMethod = FinanceServiceGrpc.getListTransactionEventsMethod) == null) {
          FinanceServiceGrpc.getListTransactionEventsMethod = getListTransactionEventsMethod =
              io.grpc.MethodDescriptor.<finance.v1.Finance.ListTransactionEventsRequest, finance.v1.Finance.ListTransactionEventsResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListTransactionEvents"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.ListTransactionEventsRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.ListTransactionEventsResponse.getDefaultInstance()))
              .setSchemaDescriptor(new FinanceServiceMethodDescriptorSupplier("ListTransactionEvents"))
              .build();
        }
      }
    }
    return getListTransactionEventsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<finance.v1.Finance.ListTransactionsBySourceRequest,
      finance.v1.Finance.ListTransactionsBySourceResponse> getListTransactionsBySourceMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListTransactionsBySource",
      requestType = finance.v1.Finance.ListTransactionsBySourceRequest.class,
      responseType = finance.v1.Finance.ListTransactionsBySourceResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<finance.v1.Finance.ListTransactionsBySourceRequest,
      finance.v1.Finance.ListTransactionsBySourceResponse> getListTransactionsBySourceMethod() {
    io.grpc.MethodDescriptor<finance.v1.Finance.ListTransactionsBySourceRequest, finance.v1.Finance.ListTransactionsBySourceResponse> getListTransactionsBySourceMethod;
    if ((getListTransactionsBySourceMethod = FinanceServiceGrpc.getListTransactionsBySourceMethod) == null) {
      synchronized (FinanceServiceGrpc.class) {
        if ((getListTransactionsBySourceMethod = FinanceServiceGrpc.getListTransactionsBySourceMethod) == null) {
          FinanceServiceGrpc.getListTransactionsBySourceMethod = getListTransactionsBySourceMethod =
              io.grpc.MethodDescriptor.<finance.v1.Finance.ListTransactionsBySourceRequest, finance.v1.Finance.ListTransactionsBySourceResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListTransactionsBySource"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.ListTransactionsBySourceRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.ListTransactionsBySourceResponse.getDefaultInstance()))
              .setSchemaDescriptor(new FinanceServiceMethodDescriptorSupplier("ListTransactionsBySource"))
              .build();
        }
      }
    }
    return getListTransactionsBySourceMethod;
  }

  private static volatile io.grpc.MethodDescriptor<finance.v1.Finance.ResetWorkspaceDataRequest,
      finance.v1.Finance.ResetWorkspaceDataResponse> getResetWorkspaceDataMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ResetWorkspaceData",
      requestType = finance.v1.Finance.ResetWorkspaceDataRequest.class,
      responseType = finance.v1.Finance.ResetWorkspaceDataResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<finance.v1.Finance.ResetWorkspaceDataRequest,
      finance.v1.Finance.ResetWorkspaceDataResponse> getResetWorkspaceDataMethod() {
    io.grpc.MethodDescriptor<finance.v1.Finance.ResetWorkspaceDataRequest, finance.v1.Finance.ResetWorkspaceDataResponse> getResetWorkspaceDataMethod;
    if ((getResetWorkspaceDataMethod = FinanceServiceGrpc.getResetWorkspaceDataMethod) == null) {
      synchronized (FinanceServiceGrpc.class) {
        if ((getResetWorkspaceDataMethod = FinanceServiceGrpc.getResetWorkspaceDataMethod) == null) {
          FinanceServiceGrpc.getResetWorkspaceDataMethod = getResetWorkspaceDataMethod =
              io.grpc.MethodDescriptor.<finance.v1.Finance.ResetWorkspaceDataRequest, finance.v1.Finance.ResetWorkspaceDataResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ResetWorkspaceData"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.ResetWorkspaceDataRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.ResetWorkspaceDataResponse.getDefaultInstance()))
              .setSchemaDescriptor(new FinanceServiceMethodDescriptorSupplier("ResetWorkspaceData"))
              .build();
        }
      }
    }
    return getResetWorkspaceDataMethod;
  }

  private static volatile io.grpc.MethodDescriptor<finance.v1.Finance.DeleteTransactionRequest,
      finance.v1.Finance.DeleteTransactionResponse> getDeleteTransactionMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "DeleteTransaction",
      requestType = finance.v1.Finance.DeleteTransactionRequest.class,
      responseType = finance.v1.Finance.DeleteTransactionResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<finance.v1.Finance.DeleteTransactionRequest,
      finance.v1.Finance.DeleteTransactionResponse> getDeleteTransactionMethod() {
    io.grpc.MethodDescriptor<finance.v1.Finance.DeleteTransactionRequest, finance.v1.Finance.DeleteTransactionResponse> getDeleteTransactionMethod;
    if ((getDeleteTransactionMethod = FinanceServiceGrpc.getDeleteTransactionMethod) == null) {
      synchronized (FinanceServiceGrpc.class) {
        if ((getDeleteTransactionMethod = FinanceServiceGrpc.getDeleteTransactionMethod) == null) {
          FinanceServiceGrpc.getDeleteTransactionMethod = getDeleteTransactionMethod =
              io.grpc.MethodDescriptor.<finance.v1.Finance.DeleteTransactionRequest, finance.v1.Finance.DeleteTransactionResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "DeleteTransaction"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.DeleteTransactionRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.DeleteTransactionResponse.getDefaultInstance()))
              .setSchemaDescriptor(new FinanceServiceMethodDescriptorSupplier("DeleteTransaction"))
              .build();
        }
      }
    }
    return getDeleteTransactionMethod;
  }

  private static volatile io.grpc.MethodDescriptor<finance.v1.Finance.UndoDeleteTransactionRequest,
      finance.v1.Finance.UndoDeleteTransactionResponse> getUndoDeleteTransactionMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "UndoDeleteTransaction",
      requestType = finance.v1.Finance.UndoDeleteTransactionRequest.class,
      responseType = finance.v1.Finance.UndoDeleteTransactionResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<finance.v1.Finance.UndoDeleteTransactionRequest,
      finance.v1.Finance.UndoDeleteTransactionResponse> getUndoDeleteTransactionMethod() {
    io.grpc.MethodDescriptor<finance.v1.Finance.UndoDeleteTransactionRequest, finance.v1.Finance.UndoDeleteTransactionResponse> getUndoDeleteTransactionMethod;
    if ((getUndoDeleteTransactionMethod = FinanceServiceGrpc.getUndoDeleteTransactionMethod) == null) {
      synchronized (FinanceServiceGrpc.class) {
        if ((getUndoDeleteTransactionMethod = FinanceServiceGrpc.getUndoDeleteTransactionMethod) == null) {
          FinanceServiceGrpc.getUndoDeleteTransactionMethod = getUndoDeleteTransactionMethod =
              io.grpc.MethodDescriptor.<finance.v1.Finance.UndoDeleteTransactionRequest, finance.v1.Finance.UndoDeleteTransactionResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UndoDeleteTransaction"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.UndoDeleteTransactionRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.UndoDeleteTransactionResponse.getDefaultInstance()))
              .setSchemaDescriptor(new FinanceServiceMethodDescriptorSupplier("UndoDeleteTransaction"))
              .build();
        }
      }
    }
    return getUndoDeleteTransactionMethod;
  }

  private static volatile io.grpc.MethodDescriptor<finance.v1.Finance.CompleteTransactionRequest,
      finance.v1.Finance.CompleteTransactionResponse> getCompleteTransactionMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CompleteTransaction",
      requestType = finance.v1.Finance.CompleteTransactionRequest.class,
      responseType = finance.v1.Finance.CompleteTransactionResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<finance.v1.Finance.CompleteTransactionRequest,
      finance.v1.Finance.CompleteTransactionResponse> getCompleteTransactionMethod() {
    io.grpc.MethodDescriptor<finance.v1.Finance.CompleteTransactionRequest, finance.v1.Finance.CompleteTransactionResponse> getCompleteTransactionMethod;
    if ((getCompleteTransactionMethod = FinanceServiceGrpc.getCompleteTransactionMethod) == null) {
      synchronized (FinanceServiceGrpc.class) {
        if ((getCompleteTransactionMethod = FinanceServiceGrpc.getCompleteTransactionMethod) == null) {
          FinanceServiceGrpc.getCompleteTransactionMethod = getCompleteTransactionMethod =
              io.grpc.MethodDescriptor.<finance.v1.Finance.CompleteTransactionRequest, finance.v1.Finance.CompleteTransactionResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CompleteTransaction"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.CompleteTransactionRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.CompleteTransactionResponse.getDefaultInstance()))
              .setSchemaDescriptor(new FinanceServiceMethodDescriptorSupplier("CompleteTransaction"))
              .build();
        }
      }
    }
    return getCompleteTransactionMethod;
  }

  private static volatile io.grpc.MethodDescriptor<finance.v1.Finance.CreateRefundRequest,
      finance.v1.Finance.CreateRefundResponse> getCreateRefundMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CreateRefund",
      requestType = finance.v1.Finance.CreateRefundRequest.class,
      responseType = finance.v1.Finance.CreateRefundResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<finance.v1.Finance.CreateRefundRequest,
      finance.v1.Finance.CreateRefundResponse> getCreateRefundMethod() {
    io.grpc.MethodDescriptor<finance.v1.Finance.CreateRefundRequest, finance.v1.Finance.CreateRefundResponse> getCreateRefundMethod;
    if ((getCreateRefundMethod = FinanceServiceGrpc.getCreateRefundMethod) == null) {
      synchronized (FinanceServiceGrpc.class) {
        if ((getCreateRefundMethod = FinanceServiceGrpc.getCreateRefundMethod) == null) {
          FinanceServiceGrpc.getCreateRefundMethod = getCreateRefundMethod =
              io.grpc.MethodDescriptor.<finance.v1.Finance.CreateRefundRequest, finance.v1.Finance.CreateRefundResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CreateRefund"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.CreateRefundRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.CreateRefundResponse.getDefaultInstance()))
              .setSchemaDescriptor(new FinanceServiceMethodDescriptorSupplier("CreateRefund"))
              .build();
        }
      }
    }
    return getCreateRefundMethod;
  }

  private static volatile io.grpc.MethodDescriptor<finance.v1.Finance.CreateTransferRequest,
      finance.v1.Finance.CreateTransferResponse> getCreateTransferMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CreateTransfer",
      requestType = finance.v1.Finance.CreateTransferRequest.class,
      responseType = finance.v1.Finance.CreateTransferResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<finance.v1.Finance.CreateTransferRequest,
      finance.v1.Finance.CreateTransferResponse> getCreateTransferMethod() {
    io.grpc.MethodDescriptor<finance.v1.Finance.CreateTransferRequest, finance.v1.Finance.CreateTransferResponse> getCreateTransferMethod;
    if ((getCreateTransferMethod = FinanceServiceGrpc.getCreateTransferMethod) == null) {
      synchronized (FinanceServiceGrpc.class) {
        if ((getCreateTransferMethod = FinanceServiceGrpc.getCreateTransferMethod) == null) {
          FinanceServiceGrpc.getCreateTransferMethod = getCreateTransferMethod =
              io.grpc.MethodDescriptor.<finance.v1.Finance.CreateTransferRequest, finance.v1.Finance.CreateTransferResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CreateTransfer"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.CreateTransferRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.CreateTransferResponse.getDefaultInstance()))
              .setSchemaDescriptor(new FinanceServiceMethodDescriptorSupplier("CreateTransfer"))
              .build();
        }
      }
    }
    return getCreateTransferMethod;
  }

  private static volatile io.grpc.MethodDescriptor<finance.v1.Finance.UpdateTransferRequest,
      finance.v1.Finance.UpdateTransferResponse> getUpdateTransferMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "UpdateTransfer",
      requestType = finance.v1.Finance.UpdateTransferRequest.class,
      responseType = finance.v1.Finance.UpdateTransferResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<finance.v1.Finance.UpdateTransferRequest,
      finance.v1.Finance.UpdateTransferResponse> getUpdateTransferMethod() {
    io.grpc.MethodDescriptor<finance.v1.Finance.UpdateTransferRequest, finance.v1.Finance.UpdateTransferResponse> getUpdateTransferMethod;
    if ((getUpdateTransferMethod = FinanceServiceGrpc.getUpdateTransferMethod) == null) {
      synchronized (FinanceServiceGrpc.class) {
        if ((getUpdateTransferMethod = FinanceServiceGrpc.getUpdateTransferMethod) == null) {
          FinanceServiceGrpc.getUpdateTransferMethod = getUpdateTransferMethod =
              io.grpc.MethodDescriptor.<finance.v1.Finance.UpdateTransferRequest, finance.v1.Finance.UpdateTransferResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UpdateTransfer"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.UpdateTransferRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.UpdateTransferResponse.getDefaultInstance()))
              .setSchemaDescriptor(new FinanceServiceMethodDescriptorSupplier("UpdateTransfer"))
              .build();
        }
      }
    }
    return getUpdateTransferMethod;
  }

  private static volatile io.grpc.MethodDescriptor<finance.v1.Finance.DeleteTransferRequest,
      finance.v1.Finance.DeleteTransferResponse> getDeleteTransferMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "DeleteTransfer",
      requestType = finance.v1.Finance.DeleteTransferRequest.class,
      responseType = finance.v1.Finance.DeleteTransferResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<finance.v1.Finance.DeleteTransferRequest,
      finance.v1.Finance.DeleteTransferResponse> getDeleteTransferMethod() {
    io.grpc.MethodDescriptor<finance.v1.Finance.DeleteTransferRequest, finance.v1.Finance.DeleteTransferResponse> getDeleteTransferMethod;
    if ((getDeleteTransferMethod = FinanceServiceGrpc.getDeleteTransferMethod) == null) {
      synchronized (FinanceServiceGrpc.class) {
        if ((getDeleteTransferMethod = FinanceServiceGrpc.getDeleteTransferMethod) == null) {
          FinanceServiceGrpc.getDeleteTransferMethod = getDeleteTransferMethod =
              io.grpc.MethodDescriptor.<finance.v1.Finance.DeleteTransferRequest, finance.v1.Finance.DeleteTransferResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "DeleteTransfer"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.DeleteTransferRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.DeleteTransferResponse.getDefaultInstance()))
              .setSchemaDescriptor(new FinanceServiceMethodDescriptorSupplier("DeleteTransfer"))
              .build();
        }
      }
    }
    return getDeleteTransferMethod;
  }

  private static volatile io.grpc.MethodDescriptor<finance.v1.Finance.UndoDeleteTransferRequest,
      finance.v1.Finance.UndoDeleteTransferResponse> getUndoDeleteTransferMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "UndoDeleteTransfer",
      requestType = finance.v1.Finance.UndoDeleteTransferRequest.class,
      responseType = finance.v1.Finance.UndoDeleteTransferResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<finance.v1.Finance.UndoDeleteTransferRequest,
      finance.v1.Finance.UndoDeleteTransferResponse> getUndoDeleteTransferMethod() {
    io.grpc.MethodDescriptor<finance.v1.Finance.UndoDeleteTransferRequest, finance.v1.Finance.UndoDeleteTransferResponse> getUndoDeleteTransferMethod;
    if ((getUndoDeleteTransferMethod = FinanceServiceGrpc.getUndoDeleteTransferMethod) == null) {
      synchronized (FinanceServiceGrpc.class) {
        if ((getUndoDeleteTransferMethod = FinanceServiceGrpc.getUndoDeleteTransferMethod) == null) {
          FinanceServiceGrpc.getUndoDeleteTransferMethod = getUndoDeleteTransferMethod =
              io.grpc.MethodDescriptor.<finance.v1.Finance.UndoDeleteTransferRequest, finance.v1.Finance.UndoDeleteTransferResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UndoDeleteTransfer"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.UndoDeleteTransferRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.UndoDeleteTransferResponse.getDefaultInstance()))
              .setSchemaDescriptor(new FinanceServiceMethodDescriptorSupplier("UndoDeleteTransfer"))
              .build();
        }
      }
    }
    return getUndoDeleteTransferMethod;
  }

  private static volatile io.grpc.MethodDescriptor<finance.v1.Finance.SetWorkspaceBudgetRequest,
      finance.v1.Finance.SetWorkspaceBudgetResponse> getSetWorkspaceBudgetMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "SetWorkspaceBudget",
      requestType = finance.v1.Finance.SetWorkspaceBudgetRequest.class,
      responseType = finance.v1.Finance.SetWorkspaceBudgetResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<finance.v1.Finance.SetWorkspaceBudgetRequest,
      finance.v1.Finance.SetWorkspaceBudgetResponse> getSetWorkspaceBudgetMethod() {
    io.grpc.MethodDescriptor<finance.v1.Finance.SetWorkspaceBudgetRequest, finance.v1.Finance.SetWorkspaceBudgetResponse> getSetWorkspaceBudgetMethod;
    if ((getSetWorkspaceBudgetMethod = FinanceServiceGrpc.getSetWorkspaceBudgetMethod) == null) {
      synchronized (FinanceServiceGrpc.class) {
        if ((getSetWorkspaceBudgetMethod = FinanceServiceGrpc.getSetWorkspaceBudgetMethod) == null) {
          FinanceServiceGrpc.getSetWorkspaceBudgetMethod = getSetWorkspaceBudgetMethod =
              io.grpc.MethodDescriptor.<finance.v1.Finance.SetWorkspaceBudgetRequest, finance.v1.Finance.SetWorkspaceBudgetResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "SetWorkspaceBudget"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.SetWorkspaceBudgetRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.SetWorkspaceBudgetResponse.getDefaultInstance()))
              .setSchemaDescriptor(new FinanceServiceMethodDescriptorSupplier("SetWorkspaceBudget"))
              .build();
        }
      }
    }
    return getSetWorkspaceBudgetMethod;
  }

  private static volatile io.grpc.MethodDescriptor<finance.v1.Finance.SetCategoryBudgetRequest,
      finance.v1.Finance.SetCategoryBudgetResponse> getSetCategoryBudgetMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "SetCategoryBudget",
      requestType = finance.v1.Finance.SetCategoryBudgetRequest.class,
      responseType = finance.v1.Finance.SetCategoryBudgetResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<finance.v1.Finance.SetCategoryBudgetRequest,
      finance.v1.Finance.SetCategoryBudgetResponse> getSetCategoryBudgetMethod() {
    io.grpc.MethodDescriptor<finance.v1.Finance.SetCategoryBudgetRequest, finance.v1.Finance.SetCategoryBudgetResponse> getSetCategoryBudgetMethod;
    if ((getSetCategoryBudgetMethod = FinanceServiceGrpc.getSetCategoryBudgetMethod) == null) {
      synchronized (FinanceServiceGrpc.class) {
        if ((getSetCategoryBudgetMethod = FinanceServiceGrpc.getSetCategoryBudgetMethod) == null) {
          FinanceServiceGrpc.getSetCategoryBudgetMethod = getSetCategoryBudgetMethod =
              io.grpc.MethodDescriptor.<finance.v1.Finance.SetCategoryBudgetRequest, finance.v1.Finance.SetCategoryBudgetResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "SetCategoryBudget"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.SetCategoryBudgetRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.SetCategoryBudgetResponse.getDefaultInstance()))
              .setSchemaDescriptor(new FinanceServiceMethodDescriptorSupplier("SetCategoryBudget"))
              .build();
        }
      }
    }
    return getSetCategoryBudgetMethod;
  }

  private static volatile io.grpc.MethodDescriptor<finance.v1.Finance.ClearBudgetRequest,
      finance.v1.Finance.ClearBudgetResponse> getClearBudgetMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ClearBudget",
      requestType = finance.v1.Finance.ClearBudgetRequest.class,
      responseType = finance.v1.Finance.ClearBudgetResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<finance.v1.Finance.ClearBudgetRequest,
      finance.v1.Finance.ClearBudgetResponse> getClearBudgetMethod() {
    io.grpc.MethodDescriptor<finance.v1.Finance.ClearBudgetRequest, finance.v1.Finance.ClearBudgetResponse> getClearBudgetMethod;
    if ((getClearBudgetMethod = FinanceServiceGrpc.getClearBudgetMethod) == null) {
      synchronized (FinanceServiceGrpc.class) {
        if ((getClearBudgetMethod = FinanceServiceGrpc.getClearBudgetMethod) == null) {
          FinanceServiceGrpc.getClearBudgetMethod = getClearBudgetMethod =
              io.grpc.MethodDescriptor.<finance.v1.Finance.ClearBudgetRequest, finance.v1.Finance.ClearBudgetResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ClearBudget"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.ClearBudgetRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.ClearBudgetResponse.getDefaultInstance()))
              .setSchemaDescriptor(new FinanceServiceMethodDescriptorSupplier("ClearBudget"))
              .build();
        }
      }
    }
    return getClearBudgetMethod;
  }

  private static volatile io.grpc.MethodDescriptor<finance.v1.Finance.CreateDebtRequest,
      finance.v1.Finance.CreateDebtResponse> getCreateDebtMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CreateDebt",
      requestType = finance.v1.Finance.CreateDebtRequest.class,
      responseType = finance.v1.Finance.CreateDebtResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<finance.v1.Finance.CreateDebtRequest,
      finance.v1.Finance.CreateDebtResponse> getCreateDebtMethod() {
    io.grpc.MethodDescriptor<finance.v1.Finance.CreateDebtRequest, finance.v1.Finance.CreateDebtResponse> getCreateDebtMethod;
    if ((getCreateDebtMethod = FinanceServiceGrpc.getCreateDebtMethod) == null) {
      synchronized (FinanceServiceGrpc.class) {
        if ((getCreateDebtMethod = FinanceServiceGrpc.getCreateDebtMethod) == null) {
          FinanceServiceGrpc.getCreateDebtMethod = getCreateDebtMethod =
              io.grpc.MethodDescriptor.<finance.v1.Finance.CreateDebtRequest, finance.v1.Finance.CreateDebtResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CreateDebt"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.CreateDebtRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.CreateDebtResponse.getDefaultInstance()))
              .setSchemaDescriptor(new FinanceServiceMethodDescriptorSupplier("CreateDebt"))
              .build();
        }
      }
    }
    return getCreateDebtMethod;
  }

  private static volatile io.grpc.MethodDescriptor<finance.v1.Finance.UpdateDebtRequest,
      finance.v1.Finance.UpdateDebtResponse> getUpdateDebtMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "UpdateDebt",
      requestType = finance.v1.Finance.UpdateDebtRequest.class,
      responseType = finance.v1.Finance.UpdateDebtResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<finance.v1.Finance.UpdateDebtRequest,
      finance.v1.Finance.UpdateDebtResponse> getUpdateDebtMethod() {
    io.grpc.MethodDescriptor<finance.v1.Finance.UpdateDebtRequest, finance.v1.Finance.UpdateDebtResponse> getUpdateDebtMethod;
    if ((getUpdateDebtMethod = FinanceServiceGrpc.getUpdateDebtMethod) == null) {
      synchronized (FinanceServiceGrpc.class) {
        if ((getUpdateDebtMethod = FinanceServiceGrpc.getUpdateDebtMethod) == null) {
          FinanceServiceGrpc.getUpdateDebtMethod = getUpdateDebtMethod =
              io.grpc.MethodDescriptor.<finance.v1.Finance.UpdateDebtRequest, finance.v1.Finance.UpdateDebtResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UpdateDebt"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.UpdateDebtRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.UpdateDebtResponse.getDefaultInstance()))
              .setSchemaDescriptor(new FinanceServiceMethodDescriptorSupplier("UpdateDebt"))
              .build();
        }
      }
    }
    return getUpdateDebtMethod;
  }

  private static volatile io.grpc.MethodDescriptor<finance.v1.Finance.VoidDebtRequest,
      finance.v1.Finance.VoidDebtResponse> getVoidDebtMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "VoidDebt",
      requestType = finance.v1.Finance.VoidDebtRequest.class,
      responseType = finance.v1.Finance.VoidDebtResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<finance.v1.Finance.VoidDebtRequest,
      finance.v1.Finance.VoidDebtResponse> getVoidDebtMethod() {
    io.grpc.MethodDescriptor<finance.v1.Finance.VoidDebtRequest, finance.v1.Finance.VoidDebtResponse> getVoidDebtMethod;
    if ((getVoidDebtMethod = FinanceServiceGrpc.getVoidDebtMethod) == null) {
      synchronized (FinanceServiceGrpc.class) {
        if ((getVoidDebtMethod = FinanceServiceGrpc.getVoidDebtMethod) == null) {
          FinanceServiceGrpc.getVoidDebtMethod = getVoidDebtMethod =
              io.grpc.MethodDescriptor.<finance.v1.Finance.VoidDebtRequest, finance.v1.Finance.VoidDebtResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "VoidDebt"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.VoidDebtRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.VoidDebtResponse.getDefaultInstance()))
              .setSchemaDescriptor(new FinanceServiceMethodDescriptorSupplier("VoidDebt"))
              .build();
        }
      }
    }
    return getVoidDebtMethod;
  }

  private static volatile io.grpc.MethodDescriptor<finance.v1.Finance.UndoVoidDebtRequest,
      finance.v1.Finance.UndoVoidDebtResponse> getUndoVoidDebtMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "UndoVoidDebt",
      requestType = finance.v1.Finance.UndoVoidDebtRequest.class,
      responseType = finance.v1.Finance.UndoVoidDebtResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<finance.v1.Finance.UndoVoidDebtRequest,
      finance.v1.Finance.UndoVoidDebtResponse> getUndoVoidDebtMethod() {
    io.grpc.MethodDescriptor<finance.v1.Finance.UndoVoidDebtRequest, finance.v1.Finance.UndoVoidDebtResponse> getUndoVoidDebtMethod;
    if ((getUndoVoidDebtMethod = FinanceServiceGrpc.getUndoVoidDebtMethod) == null) {
      synchronized (FinanceServiceGrpc.class) {
        if ((getUndoVoidDebtMethod = FinanceServiceGrpc.getUndoVoidDebtMethod) == null) {
          FinanceServiceGrpc.getUndoVoidDebtMethod = getUndoVoidDebtMethod =
              io.grpc.MethodDescriptor.<finance.v1.Finance.UndoVoidDebtRequest, finance.v1.Finance.UndoVoidDebtResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UndoVoidDebt"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.UndoVoidDebtRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.UndoVoidDebtResponse.getDefaultInstance()))
              .setSchemaDescriptor(new FinanceServiceMethodDescriptorSupplier("UndoVoidDebt"))
              .build();
        }
      }
    }
    return getUndoVoidDebtMethod;
  }

  private static volatile io.grpc.MethodDescriptor<finance.v1.Finance.RecordDebtPaymentRequest,
      finance.v1.Finance.RecordDebtPaymentResponse> getRecordDebtPaymentMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "RecordDebtPayment",
      requestType = finance.v1.Finance.RecordDebtPaymentRequest.class,
      responseType = finance.v1.Finance.RecordDebtPaymentResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<finance.v1.Finance.RecordDebtPaymentRequest,
      finance.v1.Finance.RecordDebtPaymentResponse> getRecordDebtPaymentMethod() {
    io.grpc.MethodDescriptor<finance.v1.Finance.RecordDebtPaymentRequest, finance.v1.Finance.RecordDebtPaymentResponse> getRecordDebtPaymentMethod;
    if ((getRecordDebtPaymentMethod = FinanceServiceGrpc.getRecordDebtPaymentMethod) == null) {
      synchronized (FinanceServiceGrpc.class) {
        if ((getRecordDebtPaymentMethod = FinanceServiceGrpc.getRecordDebtPaymentMethod) == null) {
          FinanceServiceGrpc.getRecordDebtPaymentMethod = getRecordDebtPaymentMethod =
              io.grpc.MethodDescriptor.<finance.v1.Finance.RecordDebtPaymentRequest, finance.v1.Finance.RecordDebtPaymentResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "RecordDebtPayment"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.RecordDebtPaymentRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.RecordDebtPaymentResponse.getDefaultInstance()))
              .setSchemaDescriptor(new FinanceServiceMethodDescriptorSupplier("RecordDebtPayment"))
              .build();
        }
      }
    }
    return getRecordDebtPaymentMethod;
  }

  private static volatile io.grpc.MethodDescriptor<finance.v1.Finance.VoidDebtPaymentRequest,
      finance.v1.Finance.VoidDebtPaymentResponse> getVoidDebtPaymentMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "VoidDebtPayment",
      requestType = finance.v1.Finance.VoidDebtPaymentRequest.class,
      responseType = finance.v1.Finance.VoidDebtPaymentResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<finance.v1.Finance.VoidDebtPaymentRequest,
      finance.v1.Finance.VoidDebtPaymentResponse> getVoidDebtPaymentMethod() {
    io.grpc.MethodDescriptor<finance.v1.Finance.VoidDebtPaymentRequest, finance.v1.Finance.VoidDebtPaymentResponse> getVoidDebtPaymentMethod;
    if ((getVoidDebtPaymentMethod = FinanceServiceGrpc.getVoidDebtPaymentMethod) == null) {
      synchronized (FinanceServiceGrpc.class) {
        if ((getVoidDebtPaymentMethod = FinanceServiceGrpc.getVoidDebtPaymentMethod) == null) {
          FinanceServiceGrpc.getVoidDebtPaymentMethod = getVoidDebtPaymentMethod =
              io.grpc.MethodDescriptor.<finance.v1.Finance.VoidDebtPaymentRequest, finance.v1.Finance.VoidDebtPaymentResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "VoidDebtPayment"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.VoidDebtPaymentRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.VoidDebtPaymentResponse.getDefaultInstance()))
              .setSchemaDescriptor(new FinanceServiceMethodDescriptorSupplier("VoidDebtPayment"))
              .build();
        }
      }
    }
    return getVoidDebtPaymentMethod;
  }

  private static volatile io.grpc.MethodDescriptor<finance.v1.Finance.UndoVoidDebtPaymentRequest,
      finance.v1.Finance.UndoVoidDebtPaymentResponse> getUndoVoidDebtPaymentMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "UndoVoidDebtPayment",
      requestType = finance.v1.Finance.UndoVoidDebtPaymentRequest.class,
      responseType = finance.v1.Finance.UndoVoidDebtPaymentResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<finance.v1.Finance.UndoVoidDebtPaymentRequest,
      finance.v1.Finance.UndoVoidDebtPaymentResponse> getUndoVoidDebtPaymentMethod() {
    io.grpc.MethodDescriptor<finance.v1.Finance.UndoVoidDebtPaymentRequest, finance.v1.Finance.UndoVoidDebtPaymentResponse> getUndoVoidDebtPaymentMethod;
    if ((getUndoVoidDebtPaymentMethod = FinanceServiceGrpc.getUndoVoidDebtPaymentMethod) == null) {
      synchronized (FinanceServiceGrpc.class) {
        if ((getUndoVoidDebtPaymentMethod = FinanceServiceGrpc.getUndoVoidDebtPaymentMethod) == null) {
          FinanceServiceGrpc.getUndoVoidDebtPaymentMethod = getUndoVoidDebtPaymentMethod =
              io.grpc.MethodDescriptor.<finance.v1.Finance.UndoVoidDebtPaymentRequest, finance.v1.Finance.UndoVoidDebtPaymentResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UndoVoidDebtPayment"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.UndoVoidDebtPaymentRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.UndoVoidDebtPaymentResponse.getDefaultInstance()))
              .setSchemaDescriptor(new FinanceServiceMethodDescriptorSupplier("UndoVoidDebtPayment"))
              .build();
        }
      }
    }
    return getUndoVoidDebtPaymentMethod;
  }

  private static volatile io.grpc.MethodDescriptor<finance.v1.Finance.AdjustDebtRequest,
      finance.v1.Finance.AdjustDebtResponse> getAdjustDebtMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "AdjustDebt",
      requestType = finance.v1.Finance.AdjustDebtRequest.class,
      responseType = finance.v1.Finance.AdjustDebtResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<finance.v1.Finance.AdjustDebtRequest,
      finance.v1.Finance.AdjustDebtResponse> getAdjustDebtMethod() {
    io.grpc.MethodDescriptor<finance.v1.Finance.AdjustDebtRequest, finance.v1.Finance.AdjustDebtResponse> getAdjustDebtMethod;
    if ((getAdjustDebtMethod = FinanceServiceGrpc.getAdjustDebtMethod) == null) {
      synchronized (FinanceServiceGrpc.class) {
        if ((getAdjustDebtMethod = FinanceServiceGrpc.getAdjustDebtMethod) == null) {
          FinanceServiceGrpc.getAdjustDebtMethod = getAdjustDebtMethod =
              io.grpc.MethodDescriptor.<finance.v1.Finance.AdjustDebtRequest, finance.v1.Finance.AdjustDebtResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "AdjustDebt"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.AdjustDebtRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.AdjustDebtResponse.getDefaultInstance()))
              .setSchemaDescriptor(new FinanceServiceMethodDescriptorSupplier("AdjustDebt"))
              .build();
        }
      }
    }
    return getAdjustDebtMethod;
  }

  private static volatile io.grpc.MethodDescriptor<finance.v1.Finance.ConvertDebtToLoanRequest,
      finance.v1.Finance.ConvertDebtToLoanResponse> getConvertDebtToLoanMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ConvertDebtToLoan",
      requestType = finance.v1.Finance.ConvertDebtToLoanRequest.class,
      responseType = finance.v1.Finance.ConvertDebtToLoanResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<finance.v1.Finance.ConvertDebtToLoanRequest,
      finance.v1.Finance.ConvertDebtToLoanResponse> getConvertDebtToLoanMethod() {
    io.grpc.MethodDescriptor<finance.v1.Finance.ConvertDebtToLoanRequest, finance.v1.Finance.ConvertDebtToLoanResponse> getConvertDebtToLoanMethod;
    if ((getConvertDebtToLoanMethod = FinanceServiceGrpc.getConvertDebtToLoanMethod) == null) {
      synchronized (FinanceServiceGrpc.class) {
        if ((getConvertDebtToLoanMethod = FinanceServiceGrpc.getConvertDebtToLoanMethod) == null) {
          FinanceServiceGrpc.getConvertDebtToLoanMethod = getConvertDebtToLoanMethod =
              io.grpc.MethodDescriptor.<finance.v1.Finance.ConvertDebtToLoanRequest, finance.v1.Finance.ConvertDebtToLoanResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ConvertDebtToLoan"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.ConvertDebtToLoanRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.ConvertDebtToLoanResponse.getDefaultInstance()))
              .setSchemaDescriptor(new FinanceServiceMethodDescriptorSupplier("ConvertDebtToLoan"))
              .build();
        }
      }
    }
    return getConvertDebtToLoanMethod;
  }

  private static volatile io.grpc.MethodDescriptor<finance.v1.Finance.RemoveDebtLoanRequest,
      finance.v1.Finance.RemoveDebtLoanResponse> getRemoveDebtLoanMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "RemoveDebtLoan",
      requestType = finance.v1.Finance.RemoveDebtLoanRequest.class,
      responseType = finance.v1.Finance.RemoveDebtLoanResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<finance.v1.Finance.RemoveDebtLoanRequest,
      finance.v1.Finance.RemoveDebtLoanResponse> getRemoveDebtLoanMethod() {
    io.grpc.MethodDescriptor<finance.v1.Finance.RemoveDebtLoanRequest, finance.v1.Finance.RemoveDebtLoanResponse> getRemoveDebtLoanMethod;
    if ((getRemoveDebtLoanMethod = FinanceServiceGrpc.getRemoveDebtLoanMethod) == null) {
      synchronized (FinanceServiceGrpc.class) {
        if ((getRemoveDebtLoanMethod = FinanceServiceGrpc.getRemoveDebtLoanMethod) == null) {
          FinanceServiceGrpc.getRemoveDebtLoanMethod = getRemoveDebtLoanMethod =
              io.grpc.MethodDescriptor.<finance.v1.Finance.RemoveDebtLoanRequest, finance.v1.Finance.RemoveDebtLoanResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "RemoveDebtLoan"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.RemoveDebtLoanRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.RemoveDebtLoanResponse.getDefaultInstance()))
              .setSchemaDescriptor(new FinanceServiceMethodDescriptorSupplier("RemoveDebtLoan"))
              .build();
        }
      }
    }
    return getRemoveDebtLoanMethod;
  }

  private static volatile io.grpc.MethodDescriptor<finance.v1.Finance.SetDebtRateRequest,
      finance.v1.Finance.SetDebtRateResponse> getSetDebtRateMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "SetDebtRate",
      requestType = finance.v1.Finance.SetDebtRateRequest.class,
      responseType = finance.v1.Finance.SetDebtRateResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<finance.v1.Finance.SetDebtRateRequest,
      finance.v1.Finance.SetDebtRateResponse> getSetDebtRateMethod() {
    io.grpc.MethodDescriptor<finance.v1.Finance.SetDebtRateRequest, finance.v1.Finance.SetDebtRateResponse> getSetDebtRateMethod;
    if ((getSetDebtRateMethod = FinanceServiceGrpc.getSetDebtRateMethod) == null) {
      synchronized (FinanceServiceGrpc.class) {
        if ((getSetDebtRateMethod = FinanceServiceGrpc.getSetDebtRateMethod) == null) {
          FinanceServiceGrpc.getSetDebtRateMethod = getSetDebtRateMethod =
              io.grpc.MethodDescriptor.<finance.v1.Finance.SetDebtRateRequest, finance.v1.Finance.SetDebtRateResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "SetDebtRate"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.SetDebtRateRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.SetDebtRateResponse.getDefaultInstance()))
              .setSchemaDescriptor(new FinanceServiceMethodDescriptorSupplier("SetDebtRate"))
              .build();
        }
      }
    }
    return getSetDebtRateMethod;
  }

  private static volatile io.grpc.MethodDescriptor<finance.v1.Finance.DeleteDebtRateRequest,
      finance.v1.Finance.DeleteDebtRateResponse> getDeleteDebtRateMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "DeleteDebtRate",
      requestType = finance.v1.Finance.DeleteDebtRateRequest.class,
      responseType = finance.v1.Finance.DeleteDebtRateResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<finance.v1.Finance.DeleteDebtRateRequest,
      finance.v1.Finance.DeleteDebtRateResponse> getDeleteDebtRateMethod() {
    io.grpc.MethodDescriptor<finance.v1.Finance.DeleteDebtRateRequest, finance.v1.Finance.DeleteDebtRateResponse> getDeleteDebtRateMethod;
    if ((getDeleteDebtRateMethod = FinanceServiceGrpc.getDeleteDebtRateMethod) == null) {
      synchronized (FinanceServiceGrpc.class) {
        if ((getDeleteDebtRateMethod = FinanceServiceGrpc.getDeleteDebtRateMethod) == null) {
          FinanceServiceGrpc.getDeleteDebtRateMethod = getDeleteDebtRateMethod =
              io.grpc.MethodDescriptor.<finance.v1.Finance.DeleteDebtRateRequest, finance.v1.Finance.DeleteDebtRateResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "DeleteDebtRate"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.DeleteDebtRateRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.DeleteDebtRateResponse.getDefaultInstance()))
              .setSchemaDescriptor(new FinanceServiceMethodDescriptorSupplier("DeleteDebtRate"))
              .build();
        }
      }
    }
    return getDeleteDebtRateMethod;
  }

  private static volatile io.grpc.MethodDescriptor<finance.v1.Finance.PreviewDebtScheduleRequest,
      finance.v1.Finance.PreviewDebtScheduleResponse> getPreviewDebtScheduleMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "PreviewDebtSchedule",
      requestType = finance.v1.Finance.PreviewDebtScheduleRequest.class,
      responseType = finance.v1.Finance.PreviewDebtScheduleResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<finance.v1.Finance.PreviewDebtScheduleRequest,
      finance.v1.Finance.PreviewDebtScheduleResponse> getPreviewDebtScheduleMethod() {
    io.grpc.MethodDescriptor<finance.v1.Finance.PreviewDebtScheduleRequest, finance.v1.Finance.PreviewDebtScheduleResponse> getPreviewDebtScheduleMethod;
    if ((getPreviewDebtScheduleMethod = FinanceServiceGrpc.getPreviewDebtScheduleMethod) == null) {
      synchronized (FinanceServiceGrpc.class) {
        if ((getPreviewDebtScheduleMethod = FinanceServiceGrpc.getPreviewDebtScheduleMethod) == null) {
          FinanceServiceGrpc.getPreviewDebtScheduleMethod = getPreviewDebtScheduleMethod =
              io.grpc.MethodDescriptor.<finance.v1.Finance.PreviewDebtScheduleRequest, finance.v1.Finance.PreviewDebtScheduleResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "PreviewDebtSchedule"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.PreviewDebtScheduleRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.PreviewDebtScheduleResponse.getDefaultInstance()))
              .setSchemaDescriptor(new FinanceServiceMethodDescriptorSupplier("PreviewDebtSchedule"))
              .build();
        }
      }
    }
    return getPreviewDebtScheduleMethod;
  }

  private static volatile io.grpc.MethodDescriptor<finance.v1.Finance.CreateSavingsGoalRequest,
      finance.v1.Finance.CreateSavingsGoalResponse> getCreateSavingsGoalMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CreateSavingsGoal",
      requestType = finance.v1.Finance.CreateSavingsGoalRequest.class,
      responseType = finance.v1.Finance.CreateSavingsGoalResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<finance.v1.Finance.CreateSavingsGoalRequest,
      finance.v1.Finance.CreateSavingsGoalResponse> getCreateSavingsGoalMethod() {
    io.grpc.MethodDescriptor<finance.v1.Finance.CreateSavingsGoalRequest, finance.v1.Finance.CreateSavingsGoalResponse> getCreateSavingsGoalMethod;
    if ((getCreateSavingsGoalMethod = FinanceServiceGrpc.getCreateSavingsGoalMethod) == null) {
      synchronized (FinanceServiceGrpc.class) {
        if ((getCreateSavingsGoalMethod = FinanceServiceGrpc.getCreateSavingsGoalMethod) == null) {
          FinanceServiceGrpc.getCreateSavingsGoalMethod = getCreateSavingsGoalMethod =
              io.grpc.MethodDescriptor.<finance.v1.Finance.CreateSavingsGoalRequest, finance.v1.Finance.CreateSavingsGoalResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CreateSavingsGoal"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.CreateSavingsGoalRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.CreateSavingsGoalResponse.getDefaultInstance()))
              .setSchemaDescriptor(new FinanceServiceMethodDescriptorSupplier("CreateSavingsGoal"))
              .build();
        }
      }
    }
    return getCreateSavingsGoalMethod;
  }

  private static volatile io.grpc.MethodDescriptor<finance.v1.Finance.UpdateSavingsGoalRequest,
      finance.v1.Finance.UpdateSavingsGoalResponse> getUpdateSavingsGoalMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "UpdateSavingsGoal",
      requestType = finance.v1.Finance.UpdateSavingsGoalRequest.class,
      responseType = finance.v1.Finance.UpdateSavingsGoalResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<finance.v1.Finance.UpdateSavingsGoalRequest,
      finance.v1.Finance.UpdateSavingsGoalResponse> getUpdateSavingsGoalMethod() {
    io.grpc.MethodDescriptor<finance.v1.Finance.UpdateSavingsGoalRequest, finance.v1.Finance.UpdateSavingsGoalResponse> getUpdateSavingsGoalMethod;
    if ((getUpdateSavingsGoalMethod = FinanceServiceGrpc.getUpdateSavingsGoalMethod) == null) {
      synchronized (FinanceServiceGrpc.class) {
        if ((getUpdateSavingsGoalMethod = FinanceServiceGrpc.getUpdateSavingsGoalMethod) == null) {
          FinanceServiceGrpc.getUpdateSavingsGoalMethod = getUpdateSavingsGoalMethod =
              io.grpc.MethodDescriptor.<finance.v1.Finance.UpdateSavingsGoalRequest, finance.v1.Finance.UpdateSavingsGoalResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UpdateSavingsGoal"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.UpdateSavingsGoalRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.UpdateSavingsGoalResponse.getDefaultInstance()))
              .setSchemaDescriptor(new FinanceServiceMethodDescriptorSupplier("UpdateSavingsGoal"))
              .build();
        }
      }
    }
    return getUpdateSavingsGoalMethod;
  }

  private static volatile io.grpc.MethodDescriptor<finance.v1.Finance.SetSavingsGoalAccessRequest,
      finance.v1.Finance.SetSavingsGoalAccessResponse> getSetSavingsGoalAccessMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "SetSavingsGoalAccess",
      requestType = finance.v1.Finance.SetSavingsGoalAccessRequest.class,
      responseType = finance.v1.Finance.SetSavingsGoalAccessResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<finance.v1.Finance.SetSavingsGoalAccessRequest,
      finance.v1.Finance.SetSavingsGoalAccessResponse> getSetSavingsGoalAccessMethod() {
    io.grpc.MethodDescriptor<finance.v1.Finance.SetSavingsGoalAccessRequest, finance.v1.Finance.SetSavingsGoalAccessResponse> getSetSavingsGoalAccessMethod;
    if ((getSetSavingsGoalAccessMethod = FinanceServiceGrpc.getSetSavingsGoalAccessMethod) == null) {
      synchronized (FinanceServiceGrpc.class) {
        if ((getSetSavingsGoalAccessMethod = FinanceServiceGrpc.getSetSavingsGoalAccessMethod) == null) {
          FinanceServiceGrpc.getSetSavingsGoalAccessMethod = getSetSavingsGoalAccessMethod =
              io.grpc.MethodDescriptor.<finance.v1.Finance.SetSavingsGoalAccessRequest, finance.v1.Finance.SetSavingsGoalAccessResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "SetSavingsGoalAccess"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.SetSavingsGoalAccessRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.SetSavingsGoalAccessResponse.getDefaultInstance()))
              .setSchemaDescriptor(new FinanceServiceMethodDescriptorSupplier("SetSavingsGoalAccess"))
              .build();
        }
      }
    }
    return getSetSavingsGoalAccessMethod;
  }

  private static volatile io.grpc.MethodDescriptor<finance.v1.Finance.ArchiveSavingsGoalRequest,
      finance.v1.Finance.ArchiveSavingsGoalResponse> getArchiveSavingsGoalMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ArchiveSavingsGoal",
      requestType = finance.v1.Finance.ArchiveSavingsGoalRequest.class,
      responseType = finance.v1.Finance.ArchiveSavingsGoalResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<finance.v1.Finance.ArchiveSavingsGoalRequest,
      finance.v1.Finance.ArchiveSavingsGoalResponse> getArchiveSavingsGoalMethod() {
    io.grpc.MethodDescriptor<finance.v1.Finance.ArchiveSavingsGoalRequest, finance.v1.Finance.ArchiveSavingsGoalResponse> getArchiveSavingsGoalMethod;
    if ((getArchiveSavingsGoalMethod = FinanceServiceGrpc.getArchiveSavingsGoalMethod) == null) {
      synchronized (FinanceServiceGrpc.class) {
        if ((getArchiveSavingsGoalMethod = FinanceServiceGrpc.getArchiveSavingsGoalMethod) == null) {
          FinanceServiceGrpc.getArchiveSavingsGoalMethod = getArchiveSavingsGoalMethod =
              io.grpc.MethodDescriptor.<finance.v1.Finance.ArchiveSavingsGoalRequest, finance.v1.Finance.ArchiveSavingsGoalResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ArchiveSavingsGoal"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.ArchiveSavingsGoalRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.ArchiveSavingsGoalResponse.getDefaultInstance()))
              .setSchemaDescriptor(new FinanceServiceMethodDescriptorSupplier("ArchiveSavingsGoal"))
              .build();
        }
      }
    }
    return getArchiveSavingsGoalMethod;
  }

  private static volatile io.grpc.MethodDescriptor<finance.v1.Finance.RestoreSavingsGoalRequest,
      finance.v1.Finance.RestoreSavingsGoalResponse> getRestoreSavingsGoalMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "RestoreSavingsGoal",
      requestType = finance.v1.Finance.RestoreSavingsGoalRequest.class,
      responseType = finance.v1.Finance.RestoreSavingsGoalResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<finance.v1.Finance.RestoreSavingsGoalRequest,
      finance.v1.Finance.RestoreSavingsGoalResponse> getRestoreSavingsGoalMethod() {
    io.grpc.MethodDescriptor<finance.v1.Finance.RestoreSavingsGoalRequest, finance.v1.Finance.RestoreSavingsGoalResponse> getRestoreSavingsGoalMethod;
    if ((getRestoreSavingsGoalMethod = FinanceServiceGrpc.getRestoreSavingsGoalMethod) == null) {
      synchronized (FinanceServiceGrpc.class) {
        if ((getRestoreSavingsGoalMethod = FinanceServiceGrpc.getRestoreSavingsGoalMethod) == null) {
          FinanceServiceGrpc.getRestoreSavingsGoalMethod = getRestoreSavingsGoalMethod =
              io.grpc.MethodDescriptor.<finance.v1.Finance.RestoreSavingsGoalRequest, finance.v1.Finance.RestoreSavingsGoalResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "RestoreSavingsGoal"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.RestoreSavingsGoalRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.RestoreSavingsGoalResponse.getDefaultInstance()))
              .setSchemaDescriptor(new FinanceServiceMethodDescriptorSupplier("RestoreSavingsGoal"))
              .build();
        }
      }
    }
    return getRestoreSavingsGoalMethod;
  }

  private static volatile io.grpc.MethodDescriptor<finance.v1.Finance.AddSavingsContributionRequest,
      finance.v1.Finance.AddSavingsContributionResponse> getAddSavingsContributionMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "AddSavingsContribution",
      requestType = finance.v1.Finance.AddSavingsContributionRequest.class,
      responseType = finance.v1.Finance.AddSavingsContributionResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<finance.v1.Finance.AddSavingsContributionRequest,
      finance.v1.Finance.AddSavingsContributionResponse> getAddSavingsContributionMethod() {
    io.grpc.MethodDescriptor<finance.v1.Finance.AddSavingsContributionRequest, finance.v1.Finance.AddSavingsContributionResponse> getAddSavingsContributionMethod;
    if ((getAddSavingsContributionMethod = FinanceServiceGrpc.getAddSavingsContributionMethod) == null) {
      synchronized (FinanceServiceGrpc.class) {
        if ((getAddSavingsContributionMethod = FinanceServiceGrpc.getAddSavingsContributionMethod) == null) {
          FinanceServiceGrpc.getAddSavingsContributionMethod = getAddSavingsContributionMethod =
              io.grpc.MethodDescriptor.<finance.v1.Finance.AddSavingsContributionRequest, finance.v1.Finance.AddSavingsContributionResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "AddSavingsContribution"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.AddSavingsContributionRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.AddSavingsContributionResponse.getDefaultInstance()))
              .setSchemaDescriptor(new FinanceServiceMethodDescriptorSupplier("AddSavingsContribution"))
              .build();
        }
      }
    }
    return getAddSavingsContributionMethod;
  }

  private static volatile io.grpc.MethodDescriptor<finance.v1.Finance.WithdrawSavingsRequest,
      finance.v1.Finance.WithdrawSavingsResponse> getWithdrawSavingsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "WithdrawSavings",
      requestType = finance.v1.Finance.WithdrawSavingsRequest.class,
      responseType = finance.v1.Finance.WithdrawSavingsResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<finance.v1.Finance.WithdrawSavingsRequest,
      finance.v1.Finance.WithdrawSavingsResponse> getWithdrawSavingsMethod() {
    io.grpc.MethodDescriptor<finance.v1.Finance.WithdrawSavingsRequest, finance.v1.Finance.WithdrawSavingsResponse> getWithdrawSavingsMethod;
    if ((getWithdrawSavingsMethod = FinanceServiceGrpc.getWithdrawSavingsMethod) == null) {
      synchronized (FinanceServiceGrpc.class) {
        if ((getWithdrawSavingsMethod = FinanceServiceGrpc.getWithdrawSavingsMethod) == null) {
          FinanceServiceGrpc.getWithdrawSavingsMethod = getWithdrawSavingsMethod =
              io.grpc.MethodDescriptor.<finance.v1.Finance.WithdrawSavingsRequest, finance.v1.Finance.WithdrawSavingsResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "WithdrawSavings"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.WithdrawSavingsRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.WithdrawSavingsResponse.getDefaultInstance()))
              .setSchemaDescriptor(new FinanceServiceMethodDescriptorSupplier("WithdrawSavings"))
              .build();
        }
      }
    }
    return getWithdrawSavingsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<finance.v1.Finance.UseSavingsRequest,
      finance.v1.Finance.UseSavingsResponse> getUseSavingsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "UseSavings",
      requestType = finance.v1.Finance.UseSavingsRequest.class,
      responseType = finance.v1.Finance.UseSavingsResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<finance.v1.Finance.UseSavingsRequest,
      finance.v1.Finance.UseSavingsResponse> getUseSavingsMethod() {
    io.grpc.MethodDescriptor<finance.v1.Finance.UseSavingsRequest, finance.v1.Finance.UseSavingsResponse> getUseSavingsMethod;
    if ((getUseSavingsMethod = FinanceServiceGrpc.getUseSavingsMethod) == null) {
      synchronized (FinanceServiceGrpc.class) {
        if ((getUseSavingsMethod = FinanceServiceGrpc.getUseSavingsMethod) == null) {
          FinanceServiceGrpc.getUseSavingsMethod = getUseSavingsMethod =
              io.grpc.MethodDescriptor.<finance.v1.Finance.UseSavingsRequest, finance.v1.Finance.UseSavingsResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UseSavings"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.UseSavingsRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.UseSavingsResponse.getDefaultInstance()))
              .setSchemaDescriptor(new FinanceServiceMethodDescriptorSupplier("UseSavings"))
              .build();
        }
      }
    }
    return getUseSavingsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<finance.v1.Finance.MarkSavingsGoalUsedRequest,
      finance.v1.Finance.MarkSavingsGoalUsedResponse> getMarkSavingsGoalUsedMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "MarkSavingsGoalUsed",
      requestType = finance.v1.Finance.MarkSavingsGoalUsedRequest.class,
      responseType = finance.v1.Finance.MarkSavingsGoalUsedResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<finance.v1.Finance.MarkSavingsGoalUsedRequest,
      finance.v1.Finance.MarkSavingsGoalUsedResponse> getMarkSavingsGoalUsedMethod() {
    io.grpc.MethodDescriptor<finance.v1.Finance.MarkSavingsGoalUsedRequest, finance.v1.Finance.MarkSavingsGoalUsedResponse> getMarkSavingsGoalUsedMethod;
    if ((getMarkSavingsGoalUsedMethod = FinanceServiceGrpc.getMarkSavingsGoalUsedMethod) == null) {
      synchronized (FinanceServiceGrpc.class) {
        if ((getMarkSavingsGoalUsedMethod = FinanceServiceGrpc.getMarkSavingsGoalUsedMethod) == null) {
          FinanceServiceGrpc.getMarkSavingsGoalUsedMethod = getMarkSavingsGoalUsedMethod =
              io.grpc.MethodDescriptor.<finance.v1.Finance.MarkSavingsGoalUsedRequest, finance.v1.Finance.MarkSavingsGoalUsedResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "MarkSavingsGoalUsed"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.MarkSavingsGoalUsedRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.MarkSavingsGoalUsedResponse.getDefaultInstance()))
              .setSchemaDescriptor(new FinanceServiceMethodDescriptorSupplier("MarkSavingsGoalUsed"))
              .build();
        }
      }
    }
    return getMarkSavingsGoalUsedMethod;
  }

  private static volatile io.grpc.MethodDescriptor<finance.v1.Finance.ReopenSavingsGoalRequest,
      finance.v1.Finance.ReopenSavingsGoalResponse> getReopenSavingsGoalMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ReopenSavingsGoal",
      requestType = finance.v1.Finance.ReopenSavingsGoalRequest.class,
      responseType = finance.v1.Finance.ReopenSavingsGoalResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<finance.v1.Finance.ReopenSavingsGoalRequest,
      finance.v1.Finance.ReopenSavingsGoalResponse> getReopenSavingsGoalMethod() {
    io.grpc.MethodDescriptor<finance.v1.Finance.ReopenSavingsGoalRequest, finance.v1.Finance.ReopenSavingsGoalResponse> getReopenSavingsGoalMethod;
    if ((getReopenSavingsGoalMethod = FinanceServiceGrpc.getReopenSavingsGoalMethod) == null) {
      synchronized (FinanceServiceGrpc.class) {
        if ((getReopenSavingsGoalMethod = FinanceServiceGrpc.getReopenSavingsGoalMethod) == null) {
          FinanceServiceGrpc.getReopenSavingsGoalMethod = getReopenSavingsGoalMethod =
              io.grpc.MethodDescriptor.<finance.v1.Finance.ReopenSavingsGoalRequest, finance.v1.Finance.ReopenSavingsGoalResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ReopenSavingsGoal"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.ReopenSavingsGoalRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.ReopenSavingsGoalResponse.getDefaultInstance()))
              .setSchemaDescriptor(new FinanceServiceMethodDescriptorSupplier("ReopenSavingsGoal"))
              .build();
        }
      }
    }
    return getReopenSavingsGoalMethod;
  }

  private static volatile io.grpc.MethodDescriptor<finance.v1.Finance.ListInstallmentPlansRequest,
      finance.v1.Finance.ListInstallmentPlansResponse> getListInstallmentPlansMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListInstallmentPlans",
      requestType = finance.v1.Finance.ListInstallmentPlansRequest.class,
      responseType = finance.v1.Finance.ListInstallmentPlansResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<finance.v1.Finance.ListInstallmentPlansRequest,
      finance.v1.Finance.ListInstallmentPlansResponse> getListInstallmentPlansMethod() {
    io.grpc.MethodDescriptor<finance.v1.Finance.ListInstallmentPlansRequest, finance.v1.Finance.ListInstallmentPlansResponse> getListInstallmentPlansMethod;
    if ((getListInstallmentPlansMethod = FinanceServiceGrpc.getListInstallmentPlansMethod) == null) {
      synchronized (FinanceServiceGrpc.class) {
        if ((getListInstallmentPlansMethod = FinanceServiceGrpc.getListInstallmentPlansMethod) == null) {
          FinanceServiceGrpc.getListInstallmentPlansMethod = getListInstallmentPlansMethod =
              io.grpc.MethodDescriptor.<finance.v1.Finance.ListInstallmentPlansRequest, finance.v1.Finance.ListInstallmentPlansResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListInstallmentPlans"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.ListInstallmentPlansRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.ListInstallmentPlansResponse.getDefaultInstance()))
              .setSchemaDescriptor(new FinanceServiceMethodDescriptorSupplier("ListInstallmentPlans"))
              .build();
        }
      }
    }
    return getListInstallmentPlansMethod;
  }

  private static volatile io.grpc.MethodDescriptor<finance.v1.Finance.GetInstallmentPlanRequest,
      finance.v1.Finance.GetInstallmentPlanResponse> getGetInstallmentPlanMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetInstallmentPlan",
      requestType = finance.v1.Finance.GetInstallmentPlanRequest.class,
      responseType = finance.v1.Finance.GetInstallmentPlanResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<finance.v1.Finance.GetInstallmentPlanRequest,
      finance.v1.Finance.GetInstallmentPlanResponse> getGetInstallmentPlanMethod() {
    io.grpc.MethodDescriptor<finance.v1.Finance.GetInstallmentPlanRequest, finance.v1.Finance.GetInstallmentPlanResponse> getGetInstallmentPlanMethod;
    if ((getGetInstallmentPlanMethod = FinanceServiceGrpc.getGetInstallmentPlanMethod) == null) {
      synchronized (FinanceServiceGrpc.class) {
        if ((getGetInstallmentPlanMethod = FinanceServiceGrpc.getGetInstallmentPlanMethod) == null) {
          FinanceServiceGrpc.getGetInstallmentPlanMethod = getGetInstallmentPlanMethod =
              io.grpc.MethodDescriptor.<finance.v1.Finance.GetInstallmentPlanRequest, finance.v1.Finance.GetInstallmentPlanResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetInstallmentPlan"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.GetInstallmentPlanRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.GetInstallmentPlanResponse.getDefaultInstance()))
              .setSchemaDescriptor(new FinanceServiceMethodDescriptorSupplier("GetInstallmentPlan"))
              .build();
        }
      }
    }
    return getGetInstallmentPlanMethod;
  }

  private static volatile io.grpc.MethodDescriptor<finance.v1.Finance.ListLinkableTransfersRequest,
      finance.v1.Finance.ListLinkableTransfersResponse> getListLinkableTransfersMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListLinkableTransfers",
      requestType = finance.v1.Finance.ListLinkableTransfersRequest.class,
      responseType = finance.v1.Finance.ListLinkableTransfersResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<finance.v1.Finance.ListLinkableTransfersRequest,
      finance.v1.Finance.ListLinkableTransfersResponse> getListLinkableTransfersMethod() {
    io.grpc.MethodDescriptor<finance.v1.Finance.ListLinkableTransfersRequest, finance.v1.Finance.ListLinkableTransfersResponse> getListLinkableTransfersMethod;
    if ((getListLinkableTransfersMethod = FinanceServiceGrpc.getListLinkableTransfersMethod) == null) {
      synchronized (FinanceServiceGrpc.class) {
        if ((getListLinkableTransfersMethod = FinanceServiceGrpc.getListLinkableTransfersMethod) == null) {
          FinanceServiceGrpc.getListLinkableTransfersMethod = getListLinkableTransfersMethod =
              io.grpc.MethodDescriptor.<finance.v1.Finance.ListLinkableTransfersRequest, finance.v1.Finance.ListLinkableTransfersResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListLinkableTransfers"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.ListLinkableTransfersRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.ListLinkableTransfersResponse.getDefaultInstance()))
              .setSchemaDescriptor(new FinanceServiceMethodDescriptorSupplier("ListLinkableTransfers"))
              .build();
        }
      }
    }
    return getListLinkableTransfersMethod;
  }

  private static volatile io.grpc.MethodDescriptor<finance.v1.Finance.PreviewInstallmentSettlementRequest,
      finance.v1.Finance.PreviewInstallmentSettlementResponse> getPreviewInstallmentSettlementMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "PreviewInstallmentSettlement",
      requestType = finance.v1.Finance.PreviewInstallmentSettlementRequest.class,
      responseType = finance.v1.Finance.PreviewInstallmentSettlementResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<finance.v1.Finance.PreviewInstallmentSettlementRequest,
      finance.v1.Finance.PreviewInstallmentSettlementResponse> getPreviewInstallmentSettlementMethod() {
    io.grpc.MethodDescriptor<finance.v1.Finance.PreviewInstallmentSettlementRequest, finance.v1.Finance.PreviewInstallmentSettlementResponse> getPreviewInstallmentSettlementMethod;
    if ((getPreviewInstallmentSettlementMethod = FinanceServiceGrpc.getPreviewInstallmentSettlementMethod) == null) {
      synchronized (FinanceServiceGrpc.class) {
        if ((getPreviewInstallmentSettlementMethod = FinanceServiceGrpc.getPreviewInstallmentSettlementMethod) == null) {
          FinanceServiceGrpc.getPreviewInstallmentSettlementMethod = getPreviewInstallmentSettlementMethod =
              io.grpc.MethodDescriptor.<finance.v1.Finance.PreviewInstallmentSettlementRequest, finance.v1.Finance.PreviewInstallmentSettlementResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "PreviewInstallmentSettlement"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.PreviewInstallmentSettlementRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.PreviewInstallmentSettlementResponse.getDefaultInstance()))
              .setSchemaDescriptor(new FinanceServiceMethodDescriptorSupplier("PreviewInstallmentSettlement"))
              .build();
        }
      }
    }
    return getPreviewInstallmentSettlementMethod;
  }

  private static volatile io.grpc.MethodDescriptor<finance.v1.Finance.CreateInstallmentPlanRequest,
      finance.v1.Finance.CreateInstallmentPlanResponse> getCreateInstallmentPlanMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CreateInstallmentPlan",
      requestType = finance.v1.Finance.CreateInstallmentPlanRequest.class,
      responseType = finance.v1.Finance.CreateInstallmentPlanResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<finance.v1.Finance.CreateInstallmentPlanRequest,
      finance.v1.Finance.CreateInstallmentPlanResponse> getCreateInstallmentPlanMethod() {
    io.grpc.MethodDescriptor<finance.v1.Finance.CreateInstallmentPlanRequest, finance.v1.Finance.CreateInstallmentPlanResponse> getCreateInstallmentPlanMethod;
    if ((getCreateInstallmentPlanMethod = FinanceServiceGrpc.getCreateInstallmentPlanMethod) == null) {
      synchronized (FinanceServiceGrpc.class) {
        if ((getCreateInstallmentPlanMethod = FinanceServiceGrpc.getCreateInstallmentPlanMethod) == null) {
          FinanceServiceGrpc.getCreateInstallmentPlanMethod = getCreateInstallmentPlanMethod =
              io.grpc.MethodDescriptor.<finance.v1.Finance.CreateInstallmentPlanRequest, finance.v1.Finance.CreateInstallmentPlanResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CreateInstallmentPlan"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.CreateInstallmentPlanRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.CreateInstallmentPlanResponse.getDefaultInstance()))
              .setSchemaDescriptor(new FinanceServiceMethodDescriptorSupplier("CreateInstallmentPlan"))
              .build();
        }
      }
    }
    return getCreateInstallmentPlanMethod;
  }

  private static volatile io.grpc.MethodDescriptor<finance.v1.Finance.UpdateInstallmentPlanRequest,
      finance.v1.Finance.UpdateInstallmentPlanResponse> getUpdateInstallmentPlanMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "UpdateInstallmentPlan",
      requestType = finance.v1.Finance.UpdateInstallmentPlanRequest.class,
      responseType = finance.v1.Finance.UpdateInstallmentPlanResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<finance.v1.Finance.UpdateInstallmentPlanRequest,
      finance.v1.Finance.UpdateInstallmentPlanResponse> getUpdateInstallmentPlanMethod() {
    io.grpc.MethodDescriptor<finance.v1.Finance.UpdateInstallmentPlanRequest, finance.v1.Finance.UpdateInstallmentPlanResponse> getUpdateInstallmentPlanMethod;
    if ((getUpdateInstallmentPlanMethod = FinanceServiceGrpc.getUpdateInstallmentPlanMethod) == null) {
      synchronized (FinanceServiceGrpc.class) {
        if ((getUpdateInstallmentPlanMethod = FinanceServiceGrpc.getUpdateInstallmentPlanMethod) == null) {
          FinanceServiceGrpc.getUpdateInstallmentPlanMethod = getUpdateInstallmentPlanMethod =
              io.grpc.MethodDescriptor.<finance.v1.Finance.UpdateInstallmentPlanRequest, finance.v1.Finance.UpdateInstallmentPlanResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UpdateInstallmentPlan"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.UpdateInstallmentPlanRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.UpdateInstallmentPlanResponse.getDefaultInstance()))
              .setSchemaDescriptor(new FinanceServiceMethodDescriptorSupplier("UpdateInstallmentPlan"))
              .build();
        }
      }
    }
    return getUpdateInstallmentPlanMethod;
  }

  private static volatile io.grpc.MethodDescriptor<finance.v1.Finance.CancelInstallmentPlanRequest,
      finance.v1.Finance.CancelInstallmentPlanResponse> getCancelInstallmentPlanMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CancelInstallmentPlan",
      requestType = finance.v1.Finance.CancelInstallmentPlanRequest.class,
      responseType = finance.v1.Finance.CancelInstallmentPlanResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<finance.v1.Finance.CancelInstallmentPlanRequest,
      finance.v1.Finance.CancelInstallmentPlanResponse> getCancelInstallmentPlanMethod() {
    io.grpc.MethodDescriptor<finance.v1.Finance.CancelInstallmentPlanRequest, finance.v1.Finance.CancelInstallmentPlanResponse> getCancelInstallmentPlanMethod;
    if ((getCancelInstallmentPlanMethod = FinanceServiceGrpc.getCancelInstallmentPlanMethod) == null) {
      synchronized (FinanceServiceGrpc.class) {
        if ((getCancelInstallmentPlanMethod = FinanceServiceGrpc.getCancelInstallmentPlanMethod) == null) {
          FinanceServiceGrpc.getCancelInstallmentPlanMethod = getCancelInstallmentPlanMethod =
              io.grpc.MethodDescriptor.<finance.v1.Finance.CancelInstallmentPlanRequest, finance.v1.Finance.CancelInstallmentPlanResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CancelInstallmentPlan"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.CancelInstallmentPlanRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.CancelInstallmentPlanResponse.getDefaultInstance()))
              .setSchemaDescriptor(new FinanceServiceMethodDescriptorSupplier("CancelInstallmentPlan"))
              .build();
        }
      }
    }
    return getCancelInstallmentPlanMethod;
  }

  private static volatile io.grpc.MethodDescriptor<finance.v1.Finance.MarkInstallmentChargedRequest,
      finance.v1.Finance.MarkInstallmentChargedResponse> getMarkInstallmentChargedMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "MarkInstallmentCharged",
      requestType = finance.v1.Finance.MarkInstallmentChargedRequest.class,
      responseType = finance.v1.Finance.MarkInstallmentChargedResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<finance.v1.Finance.MarkInstallmentChargedRequest,
      finance.v1.Finance.MarkInstallmentChargedResponse> getMarkInstallmentChargedMethod() {
    io.grpc.MethodDescriptor<finance.v1.Finance.MarkInstallmentChargedRequest, finance.v1.Finance.MarkInstallmentChargedResponse> getMarkInstallmentChargedMethod;
    if ((getMarkInstallmentChargedMethod = FinanceServiceGrpc.getMarkInstallmentChargedMethod) == null) {
      synchronized (FinanceServiceGrpc.class) {
        if ((getMarkInstallmentChargedMethod = FinanceServiceGrpc.getMarkInstallmentChargedMethod) == null) {
          FinanceServiceGrpc.getMarkInstallmentChargedMethod = getMarkInstallmentChargedMethod =
              io.grpc.MethodDescriptor.<finance.v1.Finance.MarkInstallmentChargedRequest, finance.v1.Finance.MarkInstallmentChargedResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "MarkInstallmentCharged"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.MarkInstallmentChargedRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.MarkInstallmentChargedResponse.getDefaultInstance()))
              .setSchemaDescriptor(new FinanceServiceMethodDescriptorSupplier("MarkInstallmentCharged"))
              .build();
        }
      }
    }
    return getMarkInstallmentChargedMethod;
  }

  private static volatile io.grpc.MethodDescriptor<finance.v1.Finance.RecordInstallmentChargeRequest,
      finance.v1.Finance.RecordInstallmentChargeResponse> getRecordInstallmentChargeMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "RecordInstallmentCharge",
      requestType = finance.v1.Finance.RecordInstallmentChargeRequest.class,
      responseType = finance.v1.Finance.RecordInstallmentChargeResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<finance.v1.Finance.RecordInstallmentChargeRequest,
      finance.v1.Finance.RecordInstallmentChargeResponse> getRecordInstallmentChargeMethod() {
    io.grpc.MethodDescriptor<finance.v1.Finance.RecordInstallmentChargeRequest, finance.v1.Finance.RecordInstallmentChargeResponse> getRecordInstallmentChargeMethod;
    if ((getRecordInstallmentChargeMethod = FinanceServiceGrpc.getRecordInstallmentChargeMethod) == null) {
      synchronized (FinanceServiceGrpc.class) {
        if ((getRecordInstallmentChargeMethod = FinanceServiceGrpc.getRecordInstallmentChargeMethod) == null) {
          FinanceServiceGrpc.getRecordInstallmentChargeMethod = getRecordInstallmentChargeMethod =
              io.grpc.MethodDescriptor.<finance.v1.Finance.RecordInstallmentChargeRequest, finance.v1.Finance.RecordInstallmentChargeResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "RecordInstallmentCharge"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.RecordInstallmentChargeRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.RecordInstallmentChargeResponse.getDefaultInstance()))
              .setSchemaDescriptor(new FinanceServiceMethodDescriptorSupplier("RecordInstallmentCharge"))
              .build();
        }
      }
    }
    return getRecordInstallmentChargeMethod;
  }

  private static volatile io.grpc.MethodDescriptor<finance.v1.Finance.UndoInstallmentChargeRequest,
      finance.v1.Finance.UndoInstallmentChargeResponse> getUndoInstallmentChargeMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "UndoInstallmentCharge",
      requestType = finance.v1.Finance.UndoInstallmentChargeRequest.class,
      responseType = finance.v1.Finance.UndoInstallmentChargeResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<finance.v1.Finance.UndoInstallmentChargeRequest,
      finance.v1.Finance.UndoInstallmentChargeResponse> getUndoInstallmentChargeMethod() {
    io.grpc.MethodDescriptor<finance.v1.Finance.UndoInstallmentChargeRequest, finance.v1.Finance.UndoInstallmentChargeResponse> getUndoInstallmentChargeMethod;
    if ((getUndoInstallmentChargeMethod = FinanceServiceGrpc.getUndoInstallmentChargeMethod) == null) {
      synchronized (FinanceServiceGrpc.class) {
        if ((getUndoInstallmentChargeMethod = FinanceServiceGrpc.getUndoInstallmentChargeMethod) == null) {
          FinanceServiceGrpc.getUndoInstallmentChargeMethod = getUndoInstallmentChargeMethod =
              io.grpc.MethodDescriptor.<finance.v1.Finance.UndoInstallmentChargeRequest, finance.v1.Finance.UndoInstallmentChargeResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UndoInstallmentCharge"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.UndoInstallmentChargeRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.UndoInstallmentChargeResponse.getDefaultInstance()))
              .setSchemaDescriptor(new FinanceServiceMethodDescriptorSupplier("UndoInstallmentCharge"))
              .build();
        }
      }
    }
    return getUndoInstallmentChargeMethod;
  }

  private static volatile io.grpc.MethodDescriptor<finance.v1.Finance.RecordInstallmentPaymentRequest,
      finance.v1.Finance.RecordInstallmentPaymentResponse> getRecordInstallmentPaymentMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "RecordInstallmentPayment",
      requestType = finance.v1.Finance.RecordInstallmentPaymentRequest.class,
      responseType = finance.v1.Finance.RecordInstallmentPaymentResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<finance.v1.Finance.RecordInstallmentPaymentRequest,
      finance.v1.Finance.RecordInstallmentPaymentResponse> getRecordInstallmentPaymentMethod() {
    io.grpc.MethodDescriptor<finance.v1.Finance.RecordInstallmentPaymentRequest, finance.v1.Finance.RecordInstallmentPaymentResponse> getRecordInstallmentPaymentMethod;
    if ((getRecordInstallmentPaymentMethod = FinanceServiceGrpc.getRecordInstallmentPaymentMethod) == null) {
      synchronized (FinanceServiceGrpc.class) {
        if ((getRecordInstallmentPaymentMethod = FinanceServiceGrpc.getRecordInstallmentPaymentMethod) == null) {
          FinanceServiceGrpc.getRecordInstallmentPaymentMethod = getRecordInstallmentPaymentMethod =
              io.grpc.MethodDescriptor.<finance.v1.Finance.RecordInstallmentPaymentRequest, finance.v1.Finance.RecordInstallmentPaymentResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "RecordInstallmentPayment"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.RecordInstallmentPaymentRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.RecordInstallmentPaymentResponse.getDefaultInstance()))
              .setSchemaDescriptor(new FinanceServiceMethodDescriptorSupplier("RecordInstallmentPayment"))
              .build();
        }
      }
    }
    return getRecordInstallmentPaymentMethod;
  }

  private static volatile io.grpc.MethodDescriptor<finance.v1.Finance.UndoInstallmentPaymentRequest,
      finance.v1.Finance.UndoInstallmentPaymentResponse> getUndoInstallmentPaymentMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "UndoInstallmentPayment",
      requestType = finance.v1.Finance.UndoInstallmentPaymentRequest.class,
      responseType = finance.v1.Finance.UndoInstallmentPaymentResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<finance.v1.Finance.UndoInstallmentPaymentRequest,
      finance.v1.Finance.UndoInstallmentPaymentResponse> getUndoInstallmentPaymentMethod() {
    io.grpc.MethodDescriptor<finance.v1.Finance.UndoInstallmentPaymentRequest, finance.v1.Finance.UndoInstallmentPaymentResponse> getUndoInstallmentPaymentMethod;
    if ((getUndoInstallmentPaymentMethod = FinanceServiceGrpc.getUndoInstallmentPaymentMethod) == null) {
      synchronized (FinanceServiceGrpc.class) {
        if ((getUndoInstallmentPaymentMethod = FinanceServiceGrpc.getUndoInstallmentPaymentMethod) == null) {
          FinanceServiceGrpc.getUndoInstallmentPaymentMethod = getUndoInstallmentPaymentMethod =
              io.grpc.MethodDescriptor.<finance.v1.Finance.UndoInstallmentPaymentRequest, finance.v1.Finance.UndoInstallmentPaymentResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UndoInstallmentPayment"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.UndoInstallmentPaymentRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.UndoInstallmentPaymentResponse.getDefaultInstance()))
              .setSchemaDescriptor(new FinanceServiceMethodDescriptorSupplier("UndoInstallmentPayment"))
              .build();
        }
      }
    }
    return getUndoInstallmentPaymentMethod;
  }

  private static volatile io.grpc.MethodDescriptor<finance.v1.Finance.WaiveInstallmentRequest,
      finance.v1.Finance.WaiveInstallmentResponse> getWaiveInstallmentMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "WaiveInstallment",
      requestType = finance.v1.Finance.WaiveInstallmentRequest.class,
      responseType = finance.v1.Finance.WaiveInstallmentResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<finance.v1.Finance.WaiveInstallmentRequest,
      finance.v1.Finance.WaiveInstallmentResponse> getWaiveInstallmentMethod() {
    io.grpc.MethodDescriptor<finance.v1.Finance.WaiveInstallmentRequest, finance.v1.Finance.WaiveInstallmentResponse> getWaiveInstallmentMethod;
    if ((getWaiveInstallmentMethod = FinanceServiceGrpc.getWaiveInstallmentMethod) == null) {
      synchronized (FinanceServiceGrpc.class) {
        if ((getWaiveInstallmentMethod = FinanceServiceGrpc.getWaiveInstallmentMethod) == null) {
          FinanceServiceGrpc.getWaiveInstallmentMethod = getWaiveInstallmentMethod =
              io.grpc.MethodDescriptor.<finance.v1.Finance.WaiveInstallmentRequest, finance.v1.Finance.WaiveInstallmentResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "WaiveInstallment"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.WaiveInstallmentRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.WaiveInstallmentResponse.getDefaultInstance()))
              .setSchemaDescriptor(new FinanceServiceMethodDescriptorSupplier("WaiveInstallment"))
              .build();
        }
      }
    }
    return getWaiveInstallmentMethod;
  }

  private static volatile io.grpc.MethodDescriptor<finance.v1.Finance.SettleInstallmentPlanRequest,
      finance.v1.Finance.SettleInstallmentPlanResponse> getSettleInstallmentPlanMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "SettleInstallmentPlan",
      requestType = finance.v1.Finance.SettleInstallmentPlanRequest.class,
      responseType = finance.v1.Finance.SettleInstallmentPlanResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<finance.v1.Finance.SettleInstallmentPlanRequest,
      finance.v1.Finance.SettleInstallmentPlanResponse> getSettleInstallmentPlanMethod() {
    io.grpc.MethodDescriptor<finance.v1.Finance.SettleInstallmentPlanRequest, finance.v1.Finance.SettleInstallmentPlanResponse> getSettleInstallmentPlanMethod;
    if ((getSettleInstallmentPlanMethod = FinanceServiceGrpc.getSettleInstallmentPlanMethod) == null) {
      synchronized (FinanceServiceGrpc.class) {
        if ((getSettleInstallmentPlanMethod = FinanceServiceGrpc.getSettleInstallmentPlanMethod) == null) {
          FinanceServiceGrpc.getSettleInstallmentPlanMethod = getSettleInstallmentPlanMethod =
              io.grpc.MethodDescriptor.<finance.v1.Finance.SettleInstallmentPlanRequest, finance.v1.Finance.SettleInstallmentPlanResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "SettleInstallmentPlan"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.SettleInstallmentPlanRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.SettleInstallmentPlanResponse.getDefaultInstance()))
              .setSchemaDescriptor(new FinanceServiceMethodDescriptorSupplier("SettleInstallmentPlan"))
              .build();
        }
      }
    }
    return getSettleInstallmentPlanMethod;
  }

  private static volatile io.grpc.MethodDescriptor<finance.v1.Finance.UndoInstallmentSettlementRequest,
      finance.v1.Finance.UndoInstallmentSettlementResponse> getUndoInstallmentSettlementMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "UndoInstallmentSettlement",
      requestType = finance.v1.Finance.UndoInstallmentSettlementRequest.class,
      responseType = finance.v1.Finance.UndoInstallmentSettlementResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<finance.v1.Finance.UndoInstallmentSettlementRequest,
      finance.v1.Finance.UndoInstallmentSettlementResponse> getUndoInstallmentSettlementMethod() {
    io.grpc.MethodDescriptor<finance.v1.Finance.UndoInstallmentSettlementRequest, finance.v1.Finance.UndoInstallmentSettlementResponse> getUndoInstallmentSettlementMethod;
    if ((getUndoInstallmentSettlementMethod = FinanceServiceGrpc.getUndoInstallmentSettlementMethod) == null) {
      synchronized (FinanceServiceGrpc.class) {
        if ((getUndoInstallmentSettlementMethod = FinanceServiceGrpc.getUndoInstallmentSettlementMethod) == null) {
          FinanceServiceGrpc.getUndoInstallmentSettlementMethod = getUndoInstallmentSettlementMethod =
              io.grpc.MethodDescriptor.<finance.v1.Finance.UndoInstallmentSettlementRequest, finance.v1.Finance.UndoInstallmentSettlementResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UndoInstallmentSettlement"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.UndoInstallmentSettlementRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.UndoInstallmentSettlementResponse.getDefaultInstance()))
              .setSchemaDescriptor(new FinanceServiceMethodDescriptorSupplier("UndoInstallmentSettlement"))
              .build();
        }
      }
    }
    return getUndoInstallmentSettlementMethod;
  }

  private static volatile io.grpc.MethodDescriptor<finance.v1.Finance.UpdateSettingsRequest,
      finance.v1.Finance.UpdateSettingsResponse> getUpdateSettingsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "UpdateSettings",
      requestType = finance.v1.Finance.UpdateSettingsRequest.class,
      responseType = finance.v1.Finance.UpdateSettingsResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<finance.v1.Finance.UpdateSettingsRequest,
      finance.v1.Finance.UpdateSettingsResponse> getUpdateSettingsMethod() {
    io.grpc.MethodDescriptor<finance.v1.Finance.UpdateSettingsRequest, finance.v1.Finance.UpdateSettingsResponse> getUpdateSettingsMethod;
    if ((getUpdateSettingsMethod = FinanceServiceGrpc.getUpdateSettingsMethod) == null) {
      synchronized (FinanceServiceGrpc.class) {
        if ((getUpdateSettingsMethod = FinanceServiceGrpc.getUpdateSettingsMethod) == null) {
          FinanceServiceGrpc.getUpdateSettingsMethod = getUpdateSettingsMethod =
              io.grpc.MethodDescriptor.<finance.v1.Finance.UpdateSettingsRequest, finance.v1.Finance.UpdateSettingsResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UpdateSettings"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.UpdateSettingsRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.UpdateSettingsResponse.getDefaultInstance()))
              .setSchemaDescriptor(new FinanceServiceMethodDescriptorSupplier("UpdateSettings"))
              .build();
        }
      }
    }
    return getUpdateSettingsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<finance.v1.Finance.SetInterestTermsRequest,
      finance.v1.Finance.SetInterestTermsResponse> getSetInterestTermsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "SetInterestTerms",
      requestType = finance.v1.Finance.SetInterestTermsRequest.class,
      responseType = finance.v1.Finance.SetInterestTermsResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<finance.v1.Finance.SetInterestTermsRequest,
      finance.v1.Finance.SetInterestTermsResponse> getSetInterestTermsMethod() {
    io.grpc.MethodDescriptor<finance.v1.Finance.SetInterestTermsRequest, finance.v1.Finance.SetInterestTermsResponse> getSetInterestTermsMethod;
    if ((getSetInterestTermsMethod = FinanceServiceGrpc.getSetInterestTermsMethod) == null) {
      synchronized (FinanceServiceGrpc.class) {
        if ((getSetInterestTermsMethod = FinanceServiceGrpc.getSetInterestTermsMethod) == null) {
          FinanceServiceGrpc.getSetInterestTermsMethod = getSetInterestTermsMethod =
              io.grpc.MethodDescriptor.<finance.v1.Finance.SetInterestTermsRequest, finance.v1.Finance.SetInterestTermsResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "SetInterestTerms"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.SetInterestTermsRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.SetInterestTermsResponse.getDefaultInstance()))
              .setSchemaDescriptor(new FinanceServiceMethodDescriptorSupplier("SetInterestTerms"))
              .build();
        }
      }
    }
    return getSetInterestTermsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<finance.v1.Finance.ListInterestTermsRequest,
      finance.v1.Finance.ListInterestTermsResponse> getListInterestTermsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListInterestTerms",
      requestType = finance.v1.Finance.ListInterestTermsRequest.class,
      responseType = finance.v1.Finance.ListInterestTermsResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<finance.v1.Finance.ListInterestTermsRequest,
      finance.v1.Finance.ListInterestTermsResponse> getListInterestTermsMethod() {
    io.grpc.MethodDescriptor<finance.v1.Finance.ListInterestTermsRequest, finance.v1.Finance.ListInterestTermsResponse> getListInterestTermsMethod;
    if ((getListInterestTermsMethod = FinanceServiceGrpc.getListInterestTermsMethod) == null) {
      synchronized (FinanceServiceGrpc.class) {
        if ((getListInterestTermsMethod = FinanceServiceGrpc.getListInterestTermsMethod) == null) {
          FinanceServiceGrpc.getListInterestTermsMethod = getListInterestTermsMethod =
              io.grpc.MethodDescriptor.<finance.v1.Finance.ListInterestTermsRequest, finance.v1.Finance.ListInterestTermsResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListInterestTerms"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.ListInterestTermsRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.ListInterestTermsResponse.getDefaultInstance()))
              .setSchemaDescriptor(new FinanceServiceMethodDescriptorSupplier("ListInterestTerms"))
              .build();
        }
      }
    }
    return getListInterestTermsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<finance.v1.Finance.CancelScheduledInterestTermsRequest,
      finance.v1.Finance.CancelScheduledInterestTermsResponse> getCancelScheduledInterestTermsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CancelScheduledInterestTerms",
      requestType = finance.v1.Finance.CancelScheduledInterestTermsRequest.class,
      responseType = finance.v1.Finance.CancelScheduledInterestTermsResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<finance.v1.Finance.CancelScheduledInterestTermsRequest,
      finance.v1.Finance.CancelScheduledInterestTermsResponse> getCancelScheduledInterestTermsMethod() {
    io.grpc.MethodDescriptor<finance.v1.Finance.CancelScheduledInterestTermsRequest, finance.v1.Finance.CancelScheduledInterestTermsResponse> getCancelScheduledInterestTermsMethod;
    if ((getCancelScheduledInterestTermsMethod = FinanceServiceGrpc.getCancelScheduledInterestTermsMethod) == null) {
      synchronized (FinanceServiceGrpc.class) {
        if ((getCancelScheduledInterestTermsMethod = FinanceServiceGrpc.getCancelScheduledInterestTermsMethod) == null) {
          FinanceServiceGrpc.getCancelScheduledInterestTermsMethod = getCancelScheduledInterestTermsMethod =
              io.grpc.MethodDescriptor.<finance.v1.Finance.CancelScheduledInterestTermsRequest, finance.v1.Finance.CancelScheduledInterestTermsResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CancelScheduledInterestTerms"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.CancelScheduledInterestTermsRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.CancelScheduledInterestTermsResponse.getDefaultInstance()))
              .setSchemaDescriptor(new FinanceServiceMethodDescriptorSupplier("CancelScheduledInterestTerms"))
              .build();
        }
      }
    }
    return getCancelScheduledInterestTermsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<finance.v1.Finance.RecordInterestPaymentRequest,
      finance.v1.Finance.RecordInterestPaymentResponse> getRecordInterestPaymentMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "RecordInterestPayment",
      requestType = finance.v1.Finance.RecordInterestPaymentRequest.class,
      responseType = finance.v1.Finance.RecordInterestPaymentResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<finance.v1.Finance.RecordInterestPaymentRequest,
      finance.v1.Finance.RecordInterestPaymentResponse> getRecordInterestPaymentMethod() {
    io.grpc.MethodDescriptor<finance.v1.Finance.RecordInterestPaymentRequest, finance.v1.Finance.RecordInterestPaymentResponse> getRecordInterestPaymentMethod;
    if ((getRecordInterestPaymentMethod = FinanceServiceGrpc.getRecordInterestPaymentMethod) == null) {
      synchronized (FinanceServiceGrpc.class) {
        if ((getRecordInterestPaymentMethod = FinanceServiceGrpc.getRecordInterestPaymentMethod) == null) {
          FinanceServiceGrpc.getRecordInterestPaymentMethod = getRecordInterestPaymentMethod =
              io.grpc.MethodDescriptor.<finance.v1.Finance.RecordInterestPaymentRequest, finance.v1.Finance.RecordInterestPaymentResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "RecordInterestPayment"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.RecordInterestPaymentRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.RecordInterestPaymentResponse.getDefaultInstance()))
              .setSchemaDescriptor(new FinanceServiceMethodDescriptorSupplier("RecordInterestPayment"))
              .build();
        }
      }
    }
    return getRecordInterestPaymentMethod;
  }

  private static volatile io.grpc.MethodDescriptor<finance.v1.Finance.GetInterestProjectionRequest,
      finance.v1.Finance.GetInterestProjectionResponse> getGetInterestProjectionMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetInterestProjection",
      requestType = finance.v1.Finance.GetInterestProjectionRequest.class,
      responseType = finance.v1.Finance.GetInterestProjectionResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<finance.v1.Finance.GetInterestProjectionRequest,
      finance.v1.Finance.GetInterestProjectionResponse> getGetInterestProjectionMethod() {
    io.grpc.MethodDescriptor<finance.v1.Finance.GetInterestProjectionRequest, finance.v1.Finance.GetInterestProjectionResponse> getGetInterestProjectionMethod;
    if ((getGetInterestProjectionMethod = FinanceServiceGrpc.getGetInterestProjectionMethod) == null) {
      synchronized (FinanceServiceGrpc.class) {
        if ((getGetInterestProjectionMethod = FinanceServiceGrpc.getGetInterestProjectionMethod) == null) {
          FinanceServiceGrpc.getGetInterestProjectionMethod = getGetInterestProjectionMethod =
              io.grpc.MethodDescriptor.<finance.v1.Finance.GetInterestProjectionRequest, finance.v1.Finance.GetInterestProjectionResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetInterestProjection"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.GetInterestProjectionRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.GetInterestProjectionResponse.getDefaultInstance()))
              .setSchemaDescriptor(new FinanceServiceMethodDescriptorSupplier("GetInterestProjection"))
              .build();
        }
      }
    }
    return getGetInterestProjectionMethod;
  }

  private static volatile io.grpc.MethodDescriptor<finance.v1.Finance.GetInterestProjectionsRequest,
      finance.v1.Finance.GetInterestProjectionsResponse> getGetInterestProjectionsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetInterestProjections",
      requestType = finance.v1.Finance.GetInterestProjectionsRequest.class,
      responseType = finance.v1.Finance.GetInterestProjectionsResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<finance.v1.Finance.GetInterestProjectionsRequest,
      finance.v1.Finance.GetInterestProjectionsResponse> getGetInterestProjectionsMethod() {
    io.grpc.MethodDescriptor<finance.v1.Finance.GetInterestProjectionsRequest, finance.v1.Finance.GetInterestProjectionsResponse> getGetInterestProjectionsMethod;
    if ((getGetInterestProjectionsMethod = FinanceServiceGrpc.getGetInterestProjectionsMethod) == null) {
      synchronized (FinanceServiceGrpc.class) {
        if ((getGetInterestProjectionsMethod = FinanceServiceGrpc.getGetInterestProjectionsMethod) == null) {
          FinanceServiceGrpc.getGetInterestProjectionsMethod = getGetInterestProjectionsMethod =
              io.grpc.MethodDescriptor.<finance.v1.Finance.GetInterestProjectionsRequest, finance.v1.Finance.GetInterestProjectionsResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetInterestProjections"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.GetInterestProjectionsRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.GetInterestProjectionsResponse.getDefaultInstance()))
              .setSchemaDescriptor(new FinanceServiceMethodDescriptorSupplier("GetInterestProjections"))
              .build();
        }
      }
    }
    return getGetInterestProjectionsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<finance.v1.Finance.OpenTermDepositRequest,
      finance.v1.Finance.OpenTermDepositResponse> getOpenTermDepositMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "OpenTermDeposit",
      requestType = finance.v1.Finance.OpenTermDepositRequest.class,
      responseType = finance.v1.Finance.OpenTermDepositResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<finance.v1.Finance.OpenTermDepositRequest,
      finance.v1.Finance.OpenTermDepositResponse> getOpenTermDepositMethod() {
    io.grpc.MethodDescriptor<finance.v1.Finance.OpenTermDepositRequest, finance.v1.Finance.OpenTermDepositResponse> getOpenTermDepositMethod;
    if ((getOpenTermDepositMethod = FinanceServiceGrpc.getOpenTermDepositMethod) == null) {
      synchronized (FinanceServiceGrpc.class) {
        if ((getOpenTermDepositMethod = FinanceServiceGrpc.getOpenTermDepositMethod) == null) {
          FinanceServiceGrpc.getOpenTermDepositMethod = getOpenTermDepositMethod =
              io.grpc.MethodDescriptor.<finance.v1.Finance.OpenTermDepositRequest, finance.v1.Finance.OpenTermDepositResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "OpenTermDeposit"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.OpenTermDepositRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.OpenTermDepositResponse.getDefaultInstance()))
              .setSchemaDescriptor(new FinanceServiceMethodDescriptorSupplier("OpenTermDeposit"))
              .build();
        }
      }
    }
    return getOpenTermDepositMethod;
  }

  private static volatile io.grpc.MethodDescriptor<finance.v1.Finance.GetDepositContractRequest,
      finance.v1.Finance.GetDepositContractResponse> getGetDepositContractMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetDepositContract",
      requestType = finance.v1.Finance.GetDepositContractRequest.class,
      responseType = finance.v1.Finance.GetDepositContractResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<finance.v1.Finance.GetDepositContractRequest,
      finance.v1.Finance.GetDepositContractResponse> getGetDepositContractMethod() {
    io.grpc.MethodDescriptor<finance.v1.Finance.GetDepositContractRequest, finance.v1.Finance.GetDepositContractResponse> getGetDepositContractMethod;
    if ((getGetDepositContractMethod = FinanceServiceGrpc.getGetDepositContractMethod) == null) {
      synchronized (FinanceServiceGrpc.class) {
        if ((getGetDepositContractMethod = FinanceServiceGrpc.getGetDepositContractMethod) == null) {
          FinanceServiceGrpc.getGetDepositContractMethod = getGetDepositContractMethod =
              io.grpc.MethodDescriptor.<finance.v1.Finance.GetDepositContractRequest, finance.v1.Finance.GetDepositContractResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetDepositContract"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.GetDepositContractRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.GetDepositContractResponse.getDefaultInstance()))
              .setSchemaDescriptor(new FinanceServiceMethodDescriptorSupplier("GetDepositContract"))
              .build();
        }
      }
    }
    return getGetDepositContractMethod;
  }

  private static volatile io.grpc.MethodDescriptor<finance.v1.Finance.ListDepositContractsRequest,
      finance.v1.Finance.ListDepositContractsResponse> getListDepositContractsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListDepositContracts",
      requestType = finance.v1.Finance.ListDepositContractsRequest.class,
      responseType = finance.v1.Finance.ListDepositContractsResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<finance.v1.Finance.ListDepositContractsRequest,
      finance.v1.Finance.ListDepositContractsResponse> getListDepositContractsMethod() {
    io.grpc.MethodDescriptor<finance.v1.Finance.ListDepositContractsRequest, finance.v1.Finance.ListDepositContractsResponse> getListDepositContractsMethod;
    if ((getListDepositContractsMethod = FinanceServiceGrpc.getListDepositContractsMethod) == null) {
      synchronized (FinanceServiceGrpc.class) {
        if ((getListDepositContractsMethod = FinanceServiceGrpc.getListDepositContractsMethod) == null) {
          FinanceServiceGrpc.getListDepositContractsMethod = getListDepositContractsMethod =
              io.grpc.MethodDescriptor.<finance.v1.Finance.ListDepositContractsRequest, finance.v1.Finance.ListDepositContractsResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListDepositContracts"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.ListDepositContractsRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.ListDepositContractsResponse.getDefaultInstance()))
              .setSchemaDescriptor(new FinanceServiceMethodDescriptorSupplier("ListDepositContracts"))
              .build();
        }
      }
    }
    return getListDepositContractsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<finance.v1.Finance.CorrectDepositTermsRequest,
      finance.v1.Finance.CorrectDepositTermsResponse> getCorrectDepositTermsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CorrectDepositTerms",
      requestType = finance.v1.Finance.CorrectDepositTermsRequest.class,
      responseType = finance.v1.Finance.CorrectDepositTermsResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<finance.v1.Finance.CorrectDepositTermsRequest,
      finance.v1.Finance.CorrectDepositTermsResponse> getCorrectDepositTermsMethod() {
    io.grpc.MethodDescriptor<finance.v1.Finance.CorrectDepositTermsRequest, finance.v1.Finance.CorrectDepositTermsResponse> getCorrectDepositTermsMethod;
    if ((getCorrectDepositTermsMethod = FinanceServiceGrpc.getCorrectDepositTermsMethod) == null) {
      synchronized (FinanceServiceGrpc.class) {
        if ((getCorrectDepositTermsMethod = FinanceServiceGrpc.getCorrectDepositTermsMethod) == null) {
          FinanceServiceGrpc.getCorrectDepositTermsMethod = getCorrectDepositTermsMethod =
              io.grpc.MethodDescriptor.<finance.v1.Finance.CorrectDepositTermsRequest, finance.v1.Finance.CorrectDepositTermsResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CorrectDepositTerms"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.CorrectDepositTermsRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.CorrectDepositTermsResponse.getDefaultInstance()))
              .setSchemaDescriptor(new FinanceServiceMethodDescriptorSupplier("CorrectDepositTerms"))
              .build();
        }
      }
    }
    return getCorrectDepositTermsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<finance.v1.Finance.SetDepositAutoRenewRequest,
      finance.v1.Finance.SetDepositAutoRenewResponse> getSetDepositAutoRenewMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "SetDepositAutoRenew",
      requestType = finance.v1.Finance.SetDepositAutoRenewRequest.class,
      responseType = finance.v1.Finance.SetDepositAutoRenewResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<finance.v1.Finance.SetDepositAutoRenewRequest,
      finance.v1.Finance.SetDepositAutoRenewResponse> getSetDepositAutoRenewMethod() {
    io.grpc.MethodDescriptor<finance.v1.Finance.SetDepositAutoRenewRequest, finance.v1.Finance.SetDepositAutoRenewResponse> getSetDepositAutoRenewMethod;
    if ((getSetDepositAutoRenewMethod = FinanceServiceGrpc.getSetDepositAutoRenewMethod) == null) {
      synchronized (FinanceServiceGrpc.class) {
        if ((getSetDepositAutoRenewMethod = FinanceServiceGrpc.getSetDepositAutoRenewMethod) == null) {
          FinanceServiceGrpc.getSetDepositAutoRenewMethod = getSetDepositAutoRenewMethod =
              io.grpc.MethodDescriptor.<finance.v1.Finance.SetDepositAutoRenewRequest, finance.v1.Finance.SetDepositAutoRenewResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "SetDepositAutoRenew"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.SetDepositAutoRenewRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.SetDepositAutoRenewResponse.getDefaultInstance()))
              .setSchemaDescriptor(new FinanceServiceMethodDescriptorSupplier("SetDepositAutoRenew"))
              .build();
        }
      }
    }
    return getSetDepositAutoRenewMethod;
  }

  private static volatile io.grpc.MethodDescriptor<finance.v1.Finance.SettleDepositMaturityRequest,
      finance.v1.Finance.SettleDepositMaturityResponse> getSettleDepositMaturityMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "SettleDepositMaturity",
      requestType = finance.v1.Finance.SettleDepositMaturityRequest.class,
      responseType = finance.v1.Finance.SettleDepositMaturityResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<finance.v1.Finance.SettleDepositMaturityRequest,
      finance.v1.Finance.SettleDepositMaturityResponse> getSettleDepositMaturityMethod() {
    io.grpc.MethodDescriptor<finance.v1.Finance.SettleDepositMaturityRequest, finance.v1.Finance.SettleDepositMaturityResponse> getSettleDepositMaturityMethod;
    if ((getSettleDepositMaturityMethod = FinanceServiceGrpc.getSettleDepositMaturityMethod) == null) {
      synchronized (FinanceServiceGrpc.class) {
        if ((getSettleDepositMaturityMethod = FinanceServiceGrpc.getSettleDepositMaturityMethod) == null) {
          FinanceServiceGrpc.getSettleDepositMaturityMethod = getSettleDepositMaturityMethod =
              io.grpc.MethodDescriptor.<finance.v1.Finance.SettleDepositMaturityRequest, finance.v1.Finance.SettleDepositMaturityResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "SettleDepositMaturity"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.SettleDepositMaturityRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.SettleDepositMaturityResponse.getDefaultInstance()))
              .setSchemaDescriptor(new FinanceServiceMethodDescriptorSupplier("SettleDepositMaturity"))
              .build();
        }
      }
    }
    return getSettleDepositMaturityMethod;
  }

  private static volatile io.grpc.MethodDescriptor<finance.v1.Finance.EarlyWithdrawTermDepositRequest,
      finance.v1.Finance.EarlyWithdrawTermDepositResponse> getEarlyWithdrawTermDepositMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "EarlyWithdrawTermDeposit",
      requestType = finance.v1.Finance.EarlyWithdrawTermDepositRequest.class,
      responseType = finance.v1.Finance.EarlyWithdrawTermDepositResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<finance.v1.Finance.EarlyWithdrawTermDepositRequest,
      finance.v1.Finance.EarlyWithdrawTermDepositResponse> getEarlyWithdrawTermDepositMethod() {
    io.grpc.MethodDescriptor<finance.v1.Finance.EarlyWithdrawTermDepositRequest, finance.v1.Finance.EarlyWithdrawTermDepositResponse> getEarlyWithdrawTermDepositMethod;
    if ((getEarlyWithdrawTermDepositMethod = FinanceServiceGrpc.getEarlyWithdrawTermDepositMethod) == null) {
      synchronized (FinanceServiceGrpc.class) {
        if ((getEarlyWithdrawTermDepositMethod = FinanceServiceGrpc.getEarlyWithdrawTermDepositMethod) == null) {
          FinanceServiceGrpc.getEarlyWithdrawTermDepositMethod = getEarlyWithdrawTermDepositMethod =
              io.grpc.MethodDescriptor.<finance.v1.Finance.EarlyWithdrawTermDepositRequest, finance.v1.Finance.EarlyWithdrawTermDepositResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "EarlyWithdrawTermDeposit"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.EarlyWithdrawTermDepositRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.EarlyWithdrawTermDepositResponse.getDefaultInstance()))
              .setSchemaDescriptor(new FinanceServiceMethodDescriptorSupplier("EarlyWithdrawTermDeposit"))
              .build();
        }
      }
    }
    return getEarlyWithdrawTermDepositMethod;
  }

  private static volatile io.grpc.MethodDescriptor<finance.v1.Finance.CancelDepositContractRequest,
      finance.v1.Finance.CancelDepositContractResponse> getCancelDepositContractMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CancelDepositContract",
      requestType = finance.v1.Finance.CancelDepositContractRequest.class,
      responseType = finance.v1.Finance.CancelDepositContractResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<finance.v1.Finance.CancelDepositContractRequest,
      finance.v1.Finance.CancelDepositContractResponse> getCancelDepositContractMethod() {
    io.grpc.MethodDescriptor<finance.v1.Finance.CancelDepositContractRequest, finance.v1.Finance.CancelDepositContractResponse> getCancelDepositContractMethod;
    if ((getCancelDepositContractMethod = FinanceServiceGrpc.getCancelDepositContractMethod) == null) {
      synchronized (FinanceServiceGrpc.class) {
        if ((getCancelDepositContractMethod = FinanceServiceGrpc.getCancelDepositContractMethod) == null) {
          FinanceServiceGrpc.getCancelDepositContractMethod = getCancelDepositContractMethod =
              io.grpc.MethodDescriptor.<finance.v1.Finance.CancelDepositContractRequest, finance.v1.Finance.CancelDepositContractResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CancelDepositContract"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.CancelDepositContractRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.CancelDepositContractResponse.getDefaultInstance()))
              .setSchemaDescriptor(new FinanceServiceMethodDescriptorSupplier("CancelDepositContract"))
              .build();
        }
      }
    }
    return getCancelDepositContractMethod;
  }

  private static volatile io.grpc.MethodDescriptor<finance.v1.Finance.ListRenewalProposalsRequest,
      finance.v1.Finance.ListRenewalProposalsResponse> getListRenewalProposalsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListRenewalProposals",
      requestType = finance.v1.Finance.ListRenewalProposalsRequest.class,
      responseType = finance.v1.Finance.ListRenewalProposalsResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<finance.v1.Finance.ListRenewalProposalsRequest,
      finance.v1.Finance.ListRenewalProposalsResponse> getListRenewalProposalsMethod() {
    io.grpc.MethodDescriptor<finance.v1.Finance.ListRenewalProposalsRequest, finance.v1.Finance.ListRenewalProposalsResponse> getListRenewalProposalsMethod;
    if ((getListRenewalProposalsMethod = FinanceServiceGrpc.getListRenewalProposalsMethod) == null) {
      synchronized (FinanceServiceGrpc.class) {
        if ((getListRenewalProposalsMethod = FinanceServiceGrpc.getListRenewalProposalsMethod) == null) {
          FinanceServiceGrpc.getListRenewalProposalsMethod = getListRenewalProposalsMethod =
              io.grpc.MethodDescriptor.<finance.v1.Finance.ListRenewalProposalsRequest, finance.v1.Finance.ListRenewalProposalsResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListRenewalProposals"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.ListRenewalProposalsRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.ListRenewalProposalsResponse.getDefaultInstance()))
              .setSchemaDescriptor(new FinanceServiceMethodDescriptorSupplier("ListRenewalProposals"))
              .build();
        }
      }
    }
    return getListRenewalProposalsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<finance.v1.Finance.DismissRenewalProposalRequest,
      finance.v1.Finance.DismissRenewalProposalResponse> getDismissRenewalProposalMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "DismissRenewalProposal",
      requestType = finance.v1.Finance.DismissRenewalProposalRequest.class,
      responseType = finance.v1.Finance.DismissRenewalProposalResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<finance.v1.Finance.DismissRenewalProposalRequest,
      finance.v1.Finance.DismissRenewalProposalResponse> getDismissRenewalProposalMethod() {
    io.grpc.MethodDescriptor<finance.v1.Finance.DismissRenewalProposalRequest, finance.v1.Finance.DismissRenewalProposalResponse> getDismissRenewalProposalMethod;
    if ((getDismissRenewalProposalMethod = FinanceServiceGrpc.getDismissRenewalProposalMethod) == null) {
      synchronized (FinanceServiceGrpc.class) {
        if ((getDismissRenewalProposalMethod = FinanceServiceGrpc.getDismissRenewalProposalMethod) == null) {
          FinanceServiceGrpc.getDismissRenewalProposalMethod = getDismissRenewalProposalMethod =
              io.grpc.MethodDescriptor.<finance.v1.Finance.DismissRenewalProposalRequest, finance.v1.Finance.DismissRenewalProposalResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "DismissRenewalProposal"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.DismissRenewalProposalRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  finance.v1.Finance.DismissRenewalProposalResponse.getDefaultInstance()))
              .setSchemaDescriptor(new FinanceServiceMethodDescriptorSupplier("DismissRenewalProposal"))
              .build();
        }
      }
    }
    return getDismissRenewalProposalMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static FinanceServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<FinanceServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<FinanceServiceStub>() {
        @java.lang.Override
        public FinanceServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new FinanceServiceStub(channel, callOptions);
        }
      };
    return FinanceServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static FinanceServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<FinanceServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<FinanceServiceBlockingStub>() {
        @java.lang.Override
        public FinanceServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new FinanceServiceBlockingStub(channel, callOptions);
        }
      };
    return FinanceServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static FinanceServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<FinanceServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<FinanceServiceFutureStub>() {
        @java.lang.Override
        public FinanceServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new FinanceServiceFutureStub(channel, callOptions);
        }
      };
    return FinanceServiceFutureStub.newStub(factory, channel);
  }

  /**
   * <pre>
   * FinanceService keeps the money of a workspace (personal or family): accounts, categories, transactions,
   * transfers, budgets, debts and the reports on them. Every request names a workspace_id; the service checks the
   * membership with the workspace service and then the access of the caller to each account. Amounts are int64 minor
   * units of the currency of their account (the gateway sends int64 as a string); amounts of different currencies are
   * never added. Balances are never stored: they come from immutable ledger entries.
   * Safety contract of the writes: every create carries a required idempotency_key (a UUID); every update carries a
   * required expected_version (ABORTED when stale); void, delete, archive and restore are idempotent by state; undo is
   * accepted only inside the server-side grace period.
   * </pre>
   */
  public interface AsyncService {

    /**
     * <pre>
     * ListAccounts lists the accounts the caller can access, balances computed from the ledger. Permission: finance:ledger:read.
     * </pre>
     */
    default void listAccounts(finance.v1.Finance.ListAccountsRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.ListAccountsResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListAccountsMethod(), responseObserver);
    }

    /**
     * <pre>
     * GetAccount returns one account with its balance, opening balance and what the caller may do on it. Permission: finance:ledger:read.
     * </pre>
     */
    default void getAccount(finance.v1.Finance.GetAccountRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.GetAccountResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetAccountMethod(), responseObserver);
    }

    /**
     * <pre>
     * GetAccountSummary returns the income, expense, net, transfers and adjustments of an account in a month (transfers are never income or expense). Permission: finance:ledger:read.
     * </pre>
     */
    default void getAccountSummary(finance.v1.Finance.GetAccountSummaryRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.GetAccountSummaryResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetAccountSummaryMethod(), responseObserver);
    }

    /**
     * <pre>
     * ListAccountEntries lists the ledger history of one account, newest first. Permission: finance:ledger:read.
     * </pre>
     */
    default void listAccountEntries(finance.v1.Finance.ListAccountEntriesRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.ListAccountEntriesResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListAccountEntriesMethod(), responseObserver);
    }

    /**
     * <pre>
     * ListAccountAccess lists who may use a private or restricted account (its owner and managers only). Permission: finance:ledger:read.
     * </pre>
     */
    default void listAccountAccess(finance.v1.Finance.ListAccountAccessRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.ListAccountAccessResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListAccountAccessMethod(), responseObserver);
    }

    /**
     * <pre>
     * ListCategories lists the categories, archived ones on request. Permission: finance:ledger:read.
     * </pre>
     */
    default void listCategories(finance.v1.Finance.ListCategoriesRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.ListCategoriesResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListCategoriesMethod(), responseObserver);
    }

    /**
     * <pre>
     * ListSystemCategories lists the system categories every workspace shares. Permission: finance:system:write.
     * </pre>
     */
    default void listSystemCategories(finance.v1.Finance.ListSystemCategoriesRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.ListSystemCategoriesResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListSystemCategoriesMethod(), responseObserver);
    }

    /**
     * <pre>
     * PutSystemCategory creates a system category (version 0) or changes one by its key. A protected one keeps its
     * kind. Permission: finance:system:write.
     * </pre>
     */
    default void putSystemCategory(finance.v1.Finance.PutSystemCategoryRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.PutSystemCategoryResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getPutSystemCategoryMethod(), responseObserver);
    }

    /**
     * <pre>
     * ArchiveSystemCategory retires a system category (not a protected one). Idempotent by state. Permission:
     * finance:system:write.
     * </pre>
     */
    default void archiveSystemCategory(finance.v1.Finance.ArchiveSystemCategoryRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.ArchiveSystemCategoryResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getArchiveSystemCategoryMethod(), responseObserver);
    }

    /**
     * <pre>
     * RestoreSystemCategory brings a retired system category back. Idempotent by state. Permission: finance:system:write.
     * </pre>
     */
    default void restoreSystemCategory(finance.v1.Finance.RestoreSystemCategoryRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.RestoreSystemCategoryResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getRestoreSystemCategoryMethod(), responseObserver);
    }

    /**
     * <pre>
     * ListTransactions lists transactions of the accounts the caller can access, filtered, newest first. Permission: finance:ledger:read.
     * </pre>
     */
    default void listTransactions(finance.v1.Finance.ListTransactionsRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.ListTransactionsResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListTransactionsMethod(), responseObserver);
    }

    /**
     * <pre>
     * GetTransaction returns one transaction with its splits. Permission: finance:ledger:read.
     * </pre>
     */
    default void getTransaction(finance.v1.Finance.GetTransactionRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.GetTransactionResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetTransactionMethod(), responseObserver);
    }

    /**
     * <pre>
     * ListRefunds lists the refunds of one purchase. Permission: finance:ledger:read.
     * </pre>
     */
    default void listRefunds(finance.v1.Finance.ListRefundsRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.ListRefundsResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListRefundsMethod(), responseObserver);
    }

    /**
     * <pre>
     * ListBudgets returns the budgets in force in a month (effective-dated rules) with spent and remaining. Permission: finance:ledger:read.
     * </pre>
     */
    default void listBudgets(finance.v1.Finance.ListBudgetsRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.ListBudgetsResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListBudgetsMethod(), responseObserver);
    }

    /**
     * <pre>
     * ListBudgetHistory lists every budget rule of the workspace or of a category with its period. Permission: finance:ledger:read.
     * </pre>
     */
    default void listBudgetHistory(finance.v1.Finance.ListBudgetHistoryRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.ListBudgetHistoryResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListBudgetHistoryMethod(), responseObserver);
    }

    /**
     * <pre>
     * ListDebts lists the debts the caller can access. Permission: finance:ledger:read.
     * </pre>
     */
    default void listDebts(finance.v1.Finance.ListDebtsRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.ListDebtsResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListDebtsMethod(), responseObserver);
    }

    /**
     * <pre>
     * GetDebt returns one debt with outstanding, paid, interest and fee totals. Permission: finance:ledger:read.
     * </pre>
     */
    default void getDebt(finance.v1.Finance.GetDebtRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.GetDebtResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetDebtMethod(), responseObserver);
    }

    /**
     * <pre>
     * ListDebtPayments lists the payments of a debt. Permission: finance:ledger:read.
     * </pre>
     */
    default void listDebtPayments(finance.v1.Finance.ListDebtPaymentsRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.ListDebtPaymentsResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListDebtPaymentsMethod(), responseObserver);
    }

    /**
     * <pre>
     * GetQuickAdd returns what the quick add needs: categories and accounts in the order of the caller's own usage. Permission: finance:ledger:read.
     * </pre>
     */
    default void getQuickAdd(finance.v1.Finance.GetQuickAddRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.GetQuickAddResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetQuickAddMethod(), responseObserver);
    }

    /**
     * <pre>
     * GetDashboard returns the balances, income, expense, budget usage and (family) the family block of a month. Permission: finance:ledger:read.
     * </pre>
     */
    default void getDashboard(finance.v1.Finance.GetDashboardRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.GetDashboardResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetDashboardMethod(), responseObserver);
    }

    /**
     * <pre>
     * GetReport returns the analysis, cash flow and trends of a range. Permission: finance:ledger:read.
     * </pre>
     */
    default void getReport(finance.v1.Finance.GetReportRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.GetReportResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetReportMethod(), responseObserver);
    }

    /**
     * <pre>
     * ListSavingsGoals lists the savings goals the caller can see, with progress, pace and whether they are underfunded. Permission: finance:ledger:read.
     * </pre>
     */
    default void listSavingsGoals(finance.v1.Finance.ListSavingsGoalsRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.ListSavingsGoalsResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListSavingsGoalsMethod(), responseObserver);
    }

    /**
     * <pre>
     * GetSavingsGoal returns one goal with its allocations per account. Permission: finance:ledger:read.
     * </pre>
     */
    default void getSavingsGoal(finance.v1.Finance.GetSavingsGoalRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.GetSavingsGoalResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetSavingsGoalMethod(), responseObserver);
    }

    /**
     * <pre>
     * ListSavingsEntries lists the contributions and withdrawals of a goal or an account, newest first. Permission: finance:ledger:read.
     * </pre>
     */
    default void listSavingsEntries(finance.v1.Finance.ListSavingsEntriesRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.ListSavingsEntriesResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListSavingsEntriesMethod(), responseObserver);
    }

    /**
     * <pre>
     * GetSavingsReport returns the savings analytics of a range: totals, net contribution per month, goals per pace, savings rate. Permission: finance:ledger:read.
     * </pre>
     */
    default void getSavingsReport(finance.v1.Finance.GetSavingsReportRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.GetSavingsReportResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetSavingsReportMethod(), responseObserver);
    }

    /**
     * <pre>
     * StreamEvents is the realtime channel of a workspace: the first message is `ready`, then one message per change
     * made by any device or member (`entity` says what changed, a hint only: no data travels, the client reads again
     * through the normal calls) and a heartbeat every 25 seconds. The client reconnects when the stream ends and reads
     * again after `ready`, since messages are not kept while it is disconnected. Permission: finance:ledger:read.
     * </pre>
     */
    default void streamEvents(finance.v1.Finance.StreamEventsRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.StreamEventsResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getStreamEventsMethod(), responseObserver);
    }

    /**
     * <pre>
     * GetSettings returns the settings of the workspace. Permission: finance:ledger:read.
     * </pre>
     */
    default void getSettings(finance.v1.Finance.GetSettingsRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.GetSettingsResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetSettingsMethod(), responseObserver);
    }

    /**
     * <pre>
     * CreateAccount creates an account; the opening balance is posted to the ledger. Needs idempotency_key. Permission: finance:ledger:write.
     * </pre>
     */
    default void createAccount(finance.v1.Finance.CreateAccountRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.CreateAccountResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCreateAccountMethod(), responseObserver);
    }

    /**
     * <pre>
     * UpdateAccount changes the name or limit of an account (never the opening balance). Needs expected_version. Permission: finance:ledger:write.
     * </pre>
     */
    default void updateAccount(finance.v1.Finance.UpdateAccountRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.UpdateAccountResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUpdateAccountMethod(), responseObserver);
    }

    /**
     * <pre>
     * AdjustAccountBalance posts an adjustment so the balance equals the real balance, with a required reason. Needs idempotency_key. Permission: finance:ledger:write.
     * </pre>
     */
    default void adjustAccountBalance(finance.v1.Finance.AdjustAccountBalanceRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.AdjustAccountBalanceResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getAdjustAccountBalanceMethod(), responseObserver);
    }

    /**
     * <pre>
     * SetAccountAccess sets the visibility, include-in-overview and grants of an account. Permission: finance:ledger:write.
     * </pre>
     */
    default void setAccountAccess(finance.v1.Finance.SetAccountAccessRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.SetAccountAccessResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getSetAccountAccessMethod(), responseObserver);
    }

    /**
     * <pre>
     * ArchiveAccount archives an account with a zero balance (idempotent by state). Permission: finance:ledger:write.
     * </pre>
     */
    default void archiveAccount(finance.v1.Finance.ArchiveAccountRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.ArchiveAccountResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getArchiveAccountMethod(), responseObserver);
    }

    /**
     * <pre>
     * RestoreAccount restores an archived account (idempotent by state). Permission: finance:ledger:write.
     * </pre>
     */
    default void restoreAccount(finance.v1.Finance.RestoreAccountRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.RestoreAccountResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getRestoreAccountMethod(), responseObserver);
    }

    /**
     * <pre>
     * DeleteAccount deletes an account that never had an entry. Permission: finance:ledger:write.
     * </pre>
     */
    default void deleteAccount(finance.v1.Finance.DeleteAccountRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.DeleteAccountResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDeleteAccountMethod(), responseObserver);
    }

    /**
     * <pre>
     * CreateCategory creates a category. Permission: finance:ledger:write.
     * </pre>
     */
    default void createCategory(finance.v1.Finance.CreateCategoryRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.CreateCategoryResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCreateCategoryMethod(), responseObserver);
    }

    /**
     * <pre>
     * UpdateCategory changes the name, icon or colour of a category. Needs expected_version. Permission: finance:ledger:write.
     * </pre>
     */
    default void updateCategory(finance.v1.Finance.UpdateCategoryRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.UpdateCategoryResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUpdateCategoryMethod(), responseObserver);
    }

    /**
     * <pre>
     * ArchiveCategory archives a category and ends its budget rule from the current month (idempotent by state). Permission: finance:ledger:write.
     * </pre>
     */
    default void archiveCategory(finance.v1.Finance.ArchiveCategoryRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.ArchiveCategoryResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getArchiveCategoryMethod(), responseObserver);
    }

    /**
     * <pre>
     * RestoreCategory restores an archived category (idempotent by state). Permission: finance:ledger:write.
     * </pre>
     */
    default void restoreCategory(finance.v1.Finance.RestoreCategoryRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.RestoreCategoryResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getRestoreCategoryMethod(), responseObserver);
    }

    /**
     * <pre>
     * DeleteCategory deletes a category that was never used. Permission: finance:ledger:write.
     * </pre>
     */
    default void deleteCategory(finance.v1.Finance.DeleteCategoryRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.DeleteCategoryResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDeleteCategoryMethod(), responseObserver);
    }

    /**
     * <pre>
     * ReassignCategory merges the splits of a category into another of the same kind. Permission: finance:ledger:write.
     * </pre>
     */
    default void reassignCategory(finance.v1.Finance.ReassignCategoryRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.ReassignCategoryResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getReassignCategoryMethod(), responseObserver);
    }

    /**
     * <pre>
     * PreviewAccountMove reads what moving accounts to another workspace would do: the group that moves together, the
     * blockers, the counts and the category plan. Writes nothing. Permission: finance:ledger:write.
     * </pre>
     */
    default void previewAccountMove(finance.v1.Finance.PreviewAccountMoveRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.PreviewAccountMoveResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getPreviewAccountMoveMethod(), responseObserver);
    }

    /**
     * <pre>
     * MoveAccounts moves accounts, with their whole history and the accounts linked to them, to another workspace of the
     * caller. Needs idempotency_key. Permission: finance:ledger:write.
     * </pre>
     */
    default void moveAccounts(finance.v1.Finance.MoveAccountsRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.MoveAccountsResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getMoveAccountsMethod(), responseObserver);
    }

    /**
     * <pre>
     * CreateTransaction records an income or expense with splits. Needs idempotency_key. Permission: finance:ledger:write.
     * </pre>
     */
    default void createTransaction(finance.v1.Finance.CreateTransactionRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.CreateTransactionResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCreateTransactionMethod(), responseObserver);
    }

    /**
     * <pre>
     * UpdateTransaction changes a transaction; a money-affecting change posts reversals and new entries. Needs expected_version. Permission: finance:ledger:write.
     * </pre>
     */
    default void updateTransaction(finance.v1.Finance.UpdateTransactionRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.UpdateTransactionResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUpdateTransactionMethod(), responseObserver);
    }

    /**
     * <pre>
     * ListTransactionEvents lists what happened to the transactions that have a source (created, voided, restored), in
     * id order after after_id. Internal (no gateway route): the service role finance_event_reader of the services that
     * keep a record of those transactions. Permission: finance:event:read.
     * </pre>
     */
    default void listTransactionEvents(finance.v1.Finance.ListTransactionEventsRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.ListTransactionEventsResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListTransactionEventsMethod(), responseObserver);
    }

    /**
     * <pre>
     * ListTransactionsBySource returns the current state of the transactions of the given sources, for reconciliation.
     * Internal, same permission as ListTransactionEvents.
     * </pre>
     */
    default void listTransactionsBySource(finance.v1.Finance.ListTransactionsBySourceRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.ListTransactionsBySourceResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListTransactionsBySourceMethod(), responseObserver);
    }

    /**
     * <pre>
     * ResetWorkspaceData deletes everything a personal workspace holds (accounts, transactions, debts, budgets, ...) and
     * recreates its settings; the system categories stay. Internal (no gateway route): called by the workspace service.
     * Idempotent. Permission: finance:workspace:reset.
     * </pre>
     */
    default void resetWorkspaceData(finance.v1.Finance.ResetWorkspaceDataRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.ResetWorkspaceDataResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getResetWorkspaceDataMethod(), responseObserver);
    }

    /**
     * <pre>
     * DeleteTransaction voids a transaction (idempotent by state). Permission: finance:ledger:write.
     * </pre>
     */
    default void deleteTransaction(finance.v1.Finance.DeleteTransactionRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.DeleteTransactionResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDeleteTransactionMethod(), responseObserver);
    }

    /**
     * <pre>
     * UndoDeleteTransaction reposts a voided transaction within the undo grace period. Permission: finance:ledger:write.
     * </pre>
     */
    default void undoDeleteTransaction(finance.v1.Finance.UndoDeleteTransactionRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.UndoDeleteTransactionResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUndoDeleteTransactionMethod(), responseObserver);
    }

    /**
     * <pre>
     * CompleteTransaction posts a planned transaction (idempotent by state). Needs idempotency_key and expected_version. Permission: finance:ledger:write.
     * </pre>
     */
    default void completeTransaction(finance.v1.Finance.CompleteTransactionRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.CompleteTransactionResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCompleteTransactionMethod(), responseObserver);
    }

    /**
     * <pre>
     * CreateRefund records a refund linked to an expense. Needs idempotency_key. Permission: finance:ledger:write.
     * </pre>
     */
    default void createRefund(finance.v1.Finance.CreateRefundRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.CreateRefundResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCreateRefundMethod(), responseObserver);
    }

    /**
     * <pre>
     * CreateTransfer moves money between two accounts, with an optional fee. Needs idempotency_key. Permission: finance:ledger:write.
     * </pre>
     */
    default void createTransfer(finance.v1.Finance.CreateTransferRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.CreateTransferResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCreateTransferMethod(), responseObserver);
    }

    /**
     * <pre>
     * UpdateTransfer changes a transfer. Needs expected_version. Permission: finance:ledger:write.
     * </pre>
     */
    default void updateTransfer(finance.v1.Finance.UpdateTransferRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.UpdateTransferResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUpdateTransferMethod(), responseObserver);
    }

    /**
     * <pre>
     * DeleteTransfer voids a transfer (idempotent by state). Permission: finance:ledger:write.
     * </pre>
     */
    default void deleteTransfer(finance.v1.Finance.DeleteTransferRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.DeleteTransferResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDeleteTransferMethod(), responseObserver);
    }

    /**
     * <pre>
     * UndoDeleteTransfer reposts a voided transfer within the undo grace period. Permission: finance:ledger:write.
     * </pre>
     */
    default void undoDeleteTransfer(finance.v1.Finance.UndoDeleteTransferRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.UndoDeleteTransferResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUndoDeleteTransferMethod(), responseObserver);
    }

    /**
     * <pre>
     * SetWorkspaceBudget sets the workspace budget from a month on (a new effective-dated rule). Permission: finance:ledger:write.
     * </pre>
     */
    default void setWorkspaceBudget(finance.v1.Finance.SetWorkspaceBudgetRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.SetWorkspaceBudgetResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getSetWorkspaceBudgetMethod(), responseObserver);
    }

    /**
     * <pre>
     * SetCategoryBudget sets a category budget from a month on (a new effective-dated rule). Permission: finance:ledger:write.
     * </pre>
     */
    default void setCategoryBudget(finance.v1.Finance.SetCategoryBudgetRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.SetCategoryBudgetResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getSetCategoryBudgetMethod(), responseObserver);
    }

    /**
     * <pre>
     * ClearBudget ends a budget rule from a month on. Permission: finance:ledger:write.
     * </pre>
     */
    default void clearBudget(finance.v1.Finance.ClearBudgetRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.ClearBudgetResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getClearBudgetMethod(), responseObserver);
    }

    /**
     * <pre>
     * CreateDebt opens a lend or borrow debt and posts its ledger entry. Needs idempotency_key. Permission: finance:ledger:write.
     * </pre>
     */
    default void createDebt(finance.v1.Finance.CreateDebtRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.CreateDebtResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCreateDebtMethod(), responseObserver);
    }

    /**
     * <pre>
     * UpdateDebt changes the counterparty, due date or note. Needs expected_version. Permission: finance:ledger:write.
     * </pre>
     */
    default void updateDebt(finance.v1.Finance.UpdateDebtRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.UpdateDebtResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUpdateDebtMethod(), responseObserver);
    }

    /**
     * <pre>
     * VoidDebt voids a debt without payments (idempotent by state). Permission: finance:ledger:write.
     * </pre>
     */
    default void voidDebt(finance.v1.Finance.VoidDebtRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.VoidDebtResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getVoidDebtMethod(), responseObserver);
    }

    /**
     * <pre>
     * UndoVoidDebt reopens a voided debt within the undo grace period. Permission: finance:ledger:write.
     * </pre>
     */
    default void undoVoidDebt(finance.v1.Finance.UndoVoidDebtRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.UndoVoidDebtResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUndoVoidDebtMethod(), responseObserver);
    }

    /**
     * <pre>
     * RecordDebtPayment records a payment (principal + interest + fee). Needs idempotency_key. Permission: finance:ledger:write.
     * </pre>
     */
    default void recordDebtPayment(finance.v1.Finance.RecordDebtPaymentRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.RecordDebtPaymentResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getRecordDebtPaymentMethod(), responseObserver);
    }

    /**
     * <pre>
     * VoidDebtPayment voids a payment (idempotent by state). Permission: finance:ledger:write.
     * </pre>
     */
    default void voidDebtPayment(finance.v1.Finance.VoidDebtPaymentRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.VoidDebtPaymentResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getVoidDebtPaymentMethod(), responseObserver);
    }

    /**
     * <pre>
     * UndoVoidDebtPayment reposts a voided payment within the undo grace period. Permission: finance:ledger:write.
     * </pre>
     */
    default void undoVoidDebtPayment(finance.v1.Finance.UndoVoidDebtPaymentRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.UndoVoidDebtPaymentResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUndoVoidDebtPaymentMethod(), responseObserver);
    }

    /**
     * <pre>
     * AdjustDebt adjusts the outstanding principal with a required reason, no cash movement. Needs idempotency_key. Permission: finance:ledger:write.
     * </pre>
     */
    default void adjustDebt(finance.v1.Finance.AdjustDebtRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.AdjustDebtResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getAdjustDebtMethod(), responseObserver);
    }

    /**
     * <pre>
     * ConvertDebtToLoan turns a debt into a loan paid monthly; its earlier payments stay as history. Needs expected_version and idempotency_key. Permission: finance:ledger:write.
     * </pre>
     */
    default void convertDebtToLoan(finance.v1.Finance.ConvertDebtToLoanRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.ConvertDebtToLoanResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getConvertDebtToLoanMethod(), responseObserver);
    }

    /**
     * <pre>
     * RemoveDebtLoan drops the loan terms of a debt and its generated schedule; every payment is kept. Needs expected_version. Permission: finance:ledger:write.
     * </pre>
     */
    default void removeDebtLoan(finance.v1.Finance.RemoveDebtLoanRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.RemoveDebtLoanResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getRemoveDebtLoanMethod(), responseObserver);
    }

    /**
     * <pre>
     * SetDebtRate adds (or changes the one of the same day) a rate change of a loan; the periods not paid yet are recomputed. Permission: finance:ledger:write.
     * </pre>
     */
    default void setDebtRate(finance.v1.Finance.SetDebtRateRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.SetDebtRateResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getSetDebtRateMethod(), responseObserver);
    }

    /**
     * <pre>
     * DeleteDebtRate removes a rate change of a loan; the periods not paid yet are recomputed. Permission: finance:ledger:write.
     * </pre>
     */
    default void deleteDebtRate(finance.v1.Finance.DeleteDebtRateRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.DeleteDebtRateResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDeleteDebtRateMethod(), responseObserver);
    }

    /**
     * <pre>
     * PreviewDebtSchedule computes the schedule of loan terms without saving anything. Permission: finance:ledger:read.
     * </pre>
     */
    default void previewDebtSchedule(finance.v1.Finance.PreviewDebtScheduleRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.PreviewDebtScheduleResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getPreviewDebtScheduleMethod(), responseObserver);
    }

    /**
     * <pre>
     * CreateSavingsGoal creates a savings goal. A goal is not an account: it holds allocations of money that sits in real accounts. Needs idempotency_key. Permission: finance:ledger:write.
     * </pre>
     */
    default void createSavingsGoal(finance.v1.Finance.CreateSavingsGoalRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.CreateSavingsGoalResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCreateSavingsGoalMethod(), responseObserver);
    }

    /**
     * <pre>
     * UpdateSavingsGoal changes the name, note, target, target date, monthly amount or reminder day. Needs expected_version. Permission: finance:ledger:write.
     * </pre>
     */
    default void updateSavingsGoal(finance.v1.Finance.UpdateSavingsGoalRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.UpdateSavingsGoalResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUpdateSavingsGoalMethod(), responseObserver);
    }

    /**
     * <pre>
     * SetSavingsGoalAccess sets the visibility and the grants of a goal. Needs expected_version. Permission: finance:ledger:write.
     * </pre>
     */
    default void setSavingsGoalAccess(finance.v1.Finance.SetSavingsGoalAccessRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.SetSavingsGoalAccessResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getSetSavingsGoalAccessMethod(), responseObserver);
    }

    /**
     * <pre>
     * ArchiveSavingsGoal archives a goal without allocation (idempotent by state). Permission: finance:ledger:write.
     * </pre>
     */
    default void archiveSavingsGoal(finance.v1.Finance.ArchiveSavingsGoalRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.ArchiveSavingsGoalResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getArchiveSavingsGoalMethod(), responseObserver);
    }

    /**
     * <pre>
     * RestoreSavingsGoal restores an archived goal (idempotent by state). Permission: finance:ledger:write.
     * </pre>
     */
    default void restoreSavingsGoal(finance.v1.Finance.RestoreSavingsGoalRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.RestoreSavingsGoalResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getRestoreSavingsGoalMethod(), responseObserver);
    }

    /**
     * <pre>
     * AddSavingsContribution allocates money of an account to a goal; it moves no money and posts no ledger entry. Needs idempotency_key. Permission: finance:ledger:write.
     * </pre>
     */
    default void addSavingsContribution(finance.v1.Finance.AddSavingsContributionRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.AddSavingsContributionResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getAddSavingsContributionMethod(), responseObserver);
    }

    /**
     * <pre>
     * WithdrawSavings releases money allocated on an account back to it; it moves no money. Needs idempotency_key. Permission: finance:ledger:write.
     * </pre>
     */
    default void withdrawSavings(finance.v1.Finance.WithdrawSavingsRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.WithdrawSavingsResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getWithdrawSavingsMethod(), responseObserver);
    }

    /**
     * <pre>
     * UseSavings links an expense, a transfer or a debt payment that exists to a goal: the goal gives that much of its money to it. It moves no money and posts no ledger entry. Needs idempotency_key. Permission: finance:ledger:write.
     * </pre>
     */
    default void useSavings(finance.v1.Finance.UseSavingsRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.UseSavingsResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUseSavingsMethod(), responseObserver);
    }

    /**
     * <pre>
     * MarkSavingsGoalUsed confirms the goal did its job; release_unused gives back what it still holds. Needs idempotency_key. Permission: finance:ledger:write.
     * </pre>
     */
    default void markSavingsGoalUsed(finance.v1.Finance.MarkSavingsGoalUsedRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.MarkSavingsGoalUsedResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getMarkSavingsGoalUsedMethod(), responseObserver);
    }

    /**
     * <pre>
     * ReopenSavingsGoal takes a goal back from used (idempotent by state). Permission: finance:ledger:write.
     * </pre>
     */
    default void reopenSavingsGoal(finance.v1.Finance.ReopenSavingsGoalRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.ReopenSavingsGoalResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getReopenSavingsGoalMethod(), responseObserver);
    }

    /**
     * <pre>
     * ListInstallmentPlans lists the installment plans of the cards the caller can see (by account / status) with the card's installment breakdown. Permission: finance:ledger:read.
     * </pre>
     */
    default void listInstallmentPlans(finance.v1.Finance.ListInstallmentPlansRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.ListInstallmentPlansResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListInstallmentPlansMethod(), responseObserver);
    }

    /**
     * <pre>
     * GetInstallmentPlan returns one plan with its periods, allocations and settlement. Permission: finance:ledger:read.
     * </pre>
     */
    default void getInstallmentPlan(finance.v1.Finance.GetInstallmentPlanRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.GetInstallmentPlanResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetInstallmentPlanMethod(), responseObserver);
    }

    /**
     * <pre>
     * ListLinkableTransfers lists the posted transfers into the card of a plan with what of each is allocated. Permission: finance:ledger:read.
     * </pre>
     */
    default void listLinkableTransfers(finance.v1.Finance.ListLinkableTransfersRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.ListLinkableTransfersResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListLinkableTransfersMethod(), responseObserver);
    }

    /**
     * <pre>
     * PreviewInstallmentSettlement reads what an early settlement would close; it suggests no amount. Permission: finance:ledger:read.
     * </pre>
     */
    default void previewInstallmentSettlement(finance.v1.Finance.PreviewInstallmentSettlementRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.PreviewInstallmentSettlementResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getPreviewInstallmentSettlementMethod(), responseObserver);
    }

    /**
     * <pre>
     * CreateInstallmentPlan creates a plan and its whole schedule (metadata: it posts no entry itself). Needs idempotency_key. Permission: finance:ledger:write.
     * </pre>
     */
    default void createInstallmentPlan(finance.v1.Finance.CreateInstallmentPlanRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.CreateInstallmentPlanResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCreateInstallmentPlanMethod(), responseObserver);
    }

    /**
     * <pre>
     * UpdateInstallmentPlan changes the name and the note. Needs expected_version. Permission: finance:ledger:write.
     * </pre>
     */
    default void updateInstallmentPlan(finance.v1.Finance.UpdateInstallmentPlanRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.UpdateInstallmentPlanResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUpdateInstallmentPlanMethod(), responseObserver);
    }

    /**
     * <pre>
     * CancelInstallmentPlan cancels a plan: its open periods are cancelled, nothing is deleted or reversed. Permission: finance:ledger:write.
     * </pre>
     */
    default void cancelInstallmentPlan(finance.v1.Finance.CancelInstallmentPlanRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.CancelInstallmentPlanResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCancelInstallmentPlanMethod(), responseObserver);
    }

    /**
     * <pre>
     * MarkInstallmentCharged marks that the bank/merchant charged a period (bank conversion, full upfront). Permission: finance:ledger:write.
     * </pre>
     */
    default void markInstallmentCharged(finance.v1.Finance.MarkInstallmentChargedRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.MarkInstallmentChargedResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getMarkInstallmentChargedMethod(), responseObserver);
    }

    /**
     * <pre>
     * RecordInstallmentCharge records a real merchant charge of a monthly_charges period: it posts one expense. Needs idempotency_key. Permission: finance:ledger:write.
     * </pre>
     */
    default void recordInstallmentCharge(finance.v1.Finance.RecordInstallmentChargeRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.RecordInstallmentChargeResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getRecordInstallmentChargeMethod(), responseObserver);
    }

    /**
     * <pre>
     * UndoInstallmentCharge voids the expense of a charge through the plan and returns the period to planned. Permission: finance:ledger:write.
     * </pre>
     */
    default void undoInstallmentCharge(finance.v1.Finance.UndoInstallmentChargeRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.UndoInstallmentChargeResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUndoInstallmentChargeMethod(), responseObserver);
    }

    /**
     * <pre>
     * RecordInstallmentPayment allocates (part of) a transfer bank -&gt; card to periods; the transfer is created or linked. Needs idempotency_key. Permission: finance:ledger:write.
     * </pre>
     */
    default void recordInstallmentPayment(finance.v1.Finance.RecordInstallmentPaymentRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.RecordInstallmentPaymentResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getRecordInstallmentPaymentMethod(), responseObserver);
    }

    /**
     * <pre>
     * UndoInstallmentPayment voids one allocation; the transfer stays as an ordinary repayment. Permission: finance:ledger:write.
     * </pre>
     */
    default void undoInstallmentPayment(finance.v1.Finance.UndoInstallmentPaymentRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.UndoInstallmentPaymentResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUndoInstallmentPaymentMethod(), responseObserver);
    }

    /**
     * <pre>
     * WaiveInstallment forgives the remaining part of a period. Permission: finance:ledger:write.
     * </pre>
     */
    default void waiveInstallment(finance.v1.Finance.WaiveInstallmentRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.WaiveInstallmentResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getWaiveInstallmentMethod(), responseObserver);
    }

    /**
     * <pre>
     * SettleInstallmentPlan settles a plan early; every amount is explicit. Needs idempotency_key. Permission: finance:ledger:write.
     * </pre>
     */
    default void settleInstallmentPlan(finance.v1.Finance.SettleInstallmentPlanRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.SettleInstallmentPlanResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getSettleInstallmentPlanMethod(), responseObserver);
    }

    /**
     * <pre>
     * UndoInstallmentSettlement reverses a settlement within the undo grace period. Permission: finance:ledger:write.
     * </pre>
     */
    default void undoInstallmentSettlement(finance.v1.Finance.UndoInstallmentSettlementRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.UndoInstallmentSettlementResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUndoInstallmentSettlementMethod(), responseObserver);
    }

    /**
     * <pre>
     * UpdateSettings changes the settings of the workspace. Permission: finance:settings:write.
     * </pre>
     */
    default void updateSettings(finance.v1.Finance.UpdateSettingsRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.UpdateSettingsResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUpdateSettingsMethod(), responseObserver);
    }

    /**
     * <pre>
     * SetInterestTerms sets the interest terms of a savings account from effective_from (half-open [effective_from, next
     * change)): it closes the row in force at that date and inserts the new one; past rows never change. A term deposit's
     * rate is fixed for its term and refused here unless its contract is floating. Needs idempotency_key. Permission: finance:ledger:write.
     * </pre>
     */
    default void setInterestTerms(finance.v1.Finance.SetInterestTermsRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.SetInterestTermsResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getSetInterestTermsMethod(), responseObserver);
    }

    /**
     * <pre>
     * ListInterestTerms lists the rate history of an account, oldest first, including rows scheduled for the future. Permission: finance:ledger:read.
     * </pre>
     */
    default void listInterestTerms(finance.v1.Finance.ListInterestTermsRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.ListInterestTermsResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListInterestTermsMethod(), responseObserver);
    }

    /**
     * <pre>
     * CancelScheduledInterestTerms removes a row that has not taken effect yet and reopens the row before it. Permission: finance:ledger:write.
     * </pre>
     */
    default void cancelScheduledInterestTerms(finance.v1.Finance.CancelScheduledInterestTermsRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.CancelScheduledInterestTermsResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCancelScheduledInterestTermsMethod(), responseObserver);
    }

    /**
     * <pre>
     * RecordInterestPayment records interest a bank really paid for a period: an income on the interest_received category
     * plus the link to the savings account or contract it belongs to. One receipt per period. Needs idempotency_key. Permission: finance:ledger:write.
     * </pre>
     */
    default void recordInterestPayment(finance.v1.Finance.RecordInterestPaymentRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.RecordInterestPaymentResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getRecordInterestPaymentMethod(), responseObserver);
    }

    /**
     * <pre>
     * GetInterestProjection estimates the interest of one account with the monthly rows. An estimate, never posted. Permission: finance:ledger:read.
     * </pre>
     */
    default void getInterestProjection(finance.v1.Finance.GetInterestProjectionRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.GetInterestProjectionResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetInterestProjectionMethod(), responseObserver);
    }

    /**
     * <pre>
     * GetInterestProjections is the batch form for lists: the summary of many accounts in a constant number of queries. Permission: finance:ledger:read.
     * </pre>
     */
    default void getInterestProjections(finance.v1.Finance.GetInterestProjectionsRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.GetInterestProjectionsResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetInterestProjectionsMethod(), responseObserver);
    }

    /**
     * <pre>
     * OpenTermDeposit creates the term-deposit account, its contract and the funding transfer from another account in one
     * atomic write. The start date is today. Needs idempotency_key. Permission: finance:ledger:write.
     * </pre>
     */
    default void openTermDeposit(finance.v1.Finance.OpenTermDepositRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.OpenTermDepositResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getOpenTermDepositMethod(), responseObserver);
    }

    /**
     * <pre>
     * GetDepositContract returns the contract of a term-deposit account (or by contract id) with its renewal chain, events and open proposal. Permission: finance:ledger:read.
     * </pre>
     */
    default void getDepositContract(finance.v1.Finance.GetDepositContractRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.GetDepositContractResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetDepositContractMethod(), responseObserver);
    }

    /**
     * <pre>
     * ListDepositContracts lists the contracts of the accounts the caller can view. Permission: finance:ledger:read.
     * </pre>
     */
    default void listDepositContracts(finance.v1.Finance.ListDepositContractsRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.ListDepositContractsResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListDepositContractsMethod(), responseObserver);
    }

    /**
     * <pre>
     * CorrectDepositTerms fixes a data-entry mistake of a contract while nothing depends on it yet. Needs expected_version. Permission: finance:ledger:write.
     * </pre>
     */
    default void correctDepositTerms(finance.v1.Finance.CorrectDepositTermsRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.CorrectDepositTermsResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCorrectDepositTermsMethod(), responseObserver);
    }

    /**
     * <pre>
     * SetDepositAutoRenew turns the renewal at maturity on or off. Needs expected_version. Permission: finance:ledger:write.
     * </pre>
     */
    default void setDepositAutoRenew(finance.v1.Finance.SetDepositAutoRenewRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.SetDepositAutoRenewResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getSetDepositAutoRenewMethod(), responseObserver);
    }

    /**
     * <pre>
     * SettleDepositMaturity settles a matured contract: pays it out or renews it into a new account and contract, in one
     * atomic write. Needs idempotency_key and expected_version. Permission: finance:ledger:write.
     * </pre>
     */
    default void settleDepositMaturity(finance.v1.Finance.SettleDepositMaturityRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.SettleDepositMaturityResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getSettleDepositMaturityMethod(), responseObserver);
    }

    /**
     * <pre>
     * EarlyWithdrawTermDeposit withdraws a whole deposit before its maturity date from bank-confirmed amounts. Needs idempotency_key and expected_version. Permission: finance:ledger:write.
     * </pre>
     */
    default void earlyWithdrawTermDeposit(finance.v1.Finance.EarlyWithdrawTermDepositRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.EarlyWithdrawTermDepositResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getEarlyWithdrawTermDepositMethod(), responseObserver);
    }

    /**
     * <pre>
     * CancelDepositContract cancels a contract that was entered by mistake and reverses its entries. Needs idempotency_key and expected_version. Permission: finance:ledger:write.
     * </pre>
     */
    default void cancelDepositContract(finance.v1.Finance.CancelDepositContractRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.CancelDepositContractResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCancelDepositContractMethod(), responseObserver);
    }

    /**
     * <pre>
     * ListRenewalProposals lists the maturities that wait for an action. Permission: finance:ledger:read.
     * </pre>
     */
    default void listRenewalProposals(finance.v1.Finance.ListRenewalProposalsRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.ListRenewalProposalsResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListRenewalProposalsMethod(), responseObserver);
    }

    /**
     * <pre>
     * DismissRenewalProposal closes a proposal without settling: the contract stays matured. Idempotent by state. Permission: finance:ledger:write.
     * </pre>
     */
    default void dismissRenewalProposal(finance.v1.Finance.DismissRenewalProposalRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.DismissRenewalProposalResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDismissRenewalProposalMethod(), responseObserver);
    }
  }

  /**
   * Base class for the server implementation of the service FinanceService.
   * <pre>
   * FinanceService keeps the money of a workspace (personal or family): accounts, categories, transactions,
   * transfers, budgets, debts and the reports on them. Every request names a workspace_id; the service checks the
   * membership with the workspace service and then the access of the caller to each account. Amounts are int64 minor
   * units of the currency of their account (the gateway sends int64 as a string); amounts of different currencies are
   * never added. Balances are never stored: they come from immutable ledger entries.
   * Safety contract of the writes: every create carries a required idempotency_key (a UUID); every update carries a
   * required expected_version (ABORTED when stale); void, delete, archive and restore are idempotent by state; undo is
   * accepted only inside the server-side grace period.
   * </pre>
   */
  public static abstract class FinanceServiceImplBase
      implements io.grpc.BindableService, AsyncService {

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return FinanceServiceGrpc.bindService(this);
    }
  }

  /**
   * A stub to allow clients to do asynchronous rpc calls to service FinanceService.
   * <pre>
   * FinanceService keeps the money of a workspace (personal or family): accounts, categories, transactions,
   * transfers, budgets, debts and the reports on them. Every request names a workspace_id; the service checks the
   * membership with the workspace service and then the access of the caller to each account. Amounts are int64 minor
   * units of the currency of their account (the gateway sends int64 as a string); amounts of different currencies are
   * never added. Balances are never stored: they come from immutable ledger entries.
   * Safety contract of the writes: every create carries a required idempotency_key (a UUID); every update carries a
   * required expected_version (ABORTED when stale); void, delete, archive and restore are idempotent by state; undo is
   * accepted only inside the server-side grace period.
   * </pre>
   */
  public static final class FinanceServiceStub
      extends io.grpc.stub.AbstractAsyncStub<FinanceServiceStub> {
    private FinanceServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected FinanceServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new FinanceServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * ListAccounts lists the accounts the caller can access, balances computed from the ledger. Permission: finance:ledger:read.
     * </pre>
     */
    public void listAccounts(finance.v1.Finance.ListAccountsRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.ListAccountsResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListAccountsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * GetAccount returns one account with its balance, opening balance and what the caller may do on it. Permission: finance:ledger:read.
     * </pre>
     */
    public void getAccount(finance.v1.Finance.GetAccountRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.GetAccountResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetAccountMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * GetAccountSummary returns the income, expense, net, transfers and adjustments of an account in a month (transfers are never income or expense). Permission: finance:ledger:read.
     * </pre>
     */
    public void getAccountSummary(finance.v1.Finance.GetAccountSummaryRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.GetAccountSummaryResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetAccountSummaryMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * ListAccountEntries lists the ledger history of one account, newest first. Permission: finance:ledger:read.
     * </pre>
     */
    public void listAccountEntries(finance.v1.Finance.ListAccountEntriesRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.ListAccountEntriesResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListAccountEntriesMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * ListAccountAccess lists who may use a private or restricted account (its owner and managers only). Permission: finance:ledger:read.
     * </pre>
     */
    public void listAccountAccess(finance.v1.Finance.ListAccountAccessRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.ListAccountAccessResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListAccountAccessMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * ListCategories lists the categories, archived ones on request. Permission: finance:ledger:read.
     * </pre>
     */
    public void listCategories(finance.v1.Finance.ListCategoriesRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.ListCategoriesResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListCategoriesMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * ListSystemCategories lists the system categories every workspace shares. Permission: finance:system:write.
     * </pre>
     */
    public void listSystemCategories(finance.v1.Finance.ListSystemCategoriesRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.ListSystemCategoriesResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListSystemCategoriesMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * PutSystemCategory creates a system category (version 0) or changes one by its key. A protected one keeps its
     * kind. Permission: finance:system:write.
     * </pre>
     */
    public void putSystemCategory(finance.v1.Finance.PutSystemCategoryRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.PutSystemCategoryResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getPutSystemCategoryMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * ArchiveSystemCategory retires a system category (not a protected one). Idempotent by state. Permission:
     * finance:system:write.
     * </pre>
     */
    public void archiveSystemCategory(finance.v1.Finance.ArchiveSystemCategoryRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.ArchiveSystemCategoryResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getArchiveSystemCategoryMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * RestoreSystemCategory brings a retired system category back. Idempotent by state. Permission: finance:system:write.
     * </pre>
     */
    public void restoreSystemCategory(finance.v1.Finance.RestoreSystemCategoryRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.RestoreSystemCategoryResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getRestoreSystemCategoryMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * ListTransactions lists transactions of the accounts the caller can access, filtered, newest first. Permission: finance:ledger:read.
     * </pre>
     */
    public void listTransactions(finance.v1.Finance.ListTransactionsRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.ListTransactionsResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListTransactionsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * GetTransaction returns one transaction with its splits. Permission: finance:ledger:read.
     * </pre>
     */
    public void getTransaction(finance.v1.Finance.GetTransactionRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.GetTransactionResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetTransactionMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * ListRefunds lists the refunds of one purchase. Permission: finance:ledger:read.
     * </pre>
     */
    public void listRefunds(finance.v1.Finance.ListRefundsRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.ListRefundsResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListRefundsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * ListBudgets returns the budgets in force in a month (effective-dated rules) with spent and remaining. Permission: finance:ledger:read.
     * </pre>
     */
    public void listBudgets(finance.v1.Finance.ListBudgetsRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.ListBudgetsResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListBudgetsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * ListBudgetHistory lists every budget rule of the workspace or of a category with its period. Permission: finance:ledger:read.
     * </pre>
     */
    public void listBudgetHistory(finance.v1.Finance.ListBudgetHistoryRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.ListBudgetHistoryResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListBudgetHistoryMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * ListDebts lists the debts the caller can access. Permission: finance:ledger:read.
     * </pre>
     */
    public void listDebts(finance.v1.Finance.ListDebtsRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.ListDebtsResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListDebtsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * GetDebt returns one debt with outstanding, paid, interest and fee totals. Permission: finance:ledger:read.
     * </pre>
     */
    public void getDebt(finance.v1.Finance.GetDebtRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.GetDebtResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetDebtMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * ListDebtPayments lists the payments of a debt. Permission: finance:ledger:read.
     * </pre>
     */
    public void listDebtPayments(finance.v1.Finance.ListDebtPaymentsRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.ListDebtPaymentsResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListDebtPaymentsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * GetQuickAdd returns what the quick add needs: categories and accounts in the order of the caller's own usage. Permission: finance:ledger:read.
     * </pre>
     */
    public void getQuickAdd(finance.v1.Finance.GetQuickAddRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.GetQuickAddResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetQuickAddMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * GetDashboard returns the balances, income, expense, budget usage and (family) the family block of a month. Permission: finance:ledger:read.
     * </pre>
     */
    public void getDashboard(finance.v1.Finance.GetDashboardRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.GetDashboardResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetDashboardMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * GetReport returns the analysis, cash flow and trends of a range. Permission: finance:ledger:read.
     * </pre>
     */
    public void getReport(finance.v1.Finance.GetReportRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.GetReportResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetReportMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * ListSavingsGoals lists the savings goals the caller can see, with progress, pace and whether they are underfunded. Permission: finance:ledger:read.
     * </pre>
     */
    public void listSavingsGoals(finance.v1.Finance.ListSavingsGoalsRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.ListSavingsGoalsResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListSavingsGoalsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * GetSavingsGoal returns one goal with its allocations per account. Permission: finance:ledger:read.
     * </pre>
     */
    public void getSavingsGoal(finance.v1.Finance.GetSavingsGoalRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.GetSavingsGoalResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetSavingsGoalMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * ListSavingsEntries lists the contributions and withdrawals of a goal or an account, newest first. Permission: finance:ledger:read.
     * </pre>
     */
    public void listSavingsEntries(finance.v1.Finance.ListSavingsEntriesRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.ListSavingsEntriesResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListSavingsEntriesMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * GetSavingsReport returns the savings analytics of a range: totals, net contribution per month, goals per pace, savings rate. Permission: finance:ledger:read.
     * </pre>
     */
    public void getSavingsReport(finance.v1.Finance.GetSavingsReportRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.GetSavingsReportResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetSavingsReportMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * StreamEvents is the realtime channel of a workspace: the first message is `ready`, then one message per change
     * made by any device or member (`entity` says what changed, a hint only: no data travels, the client reads again
     * through the normal calls) and a heartbeat every 25 seconds. The client reconnects when the stream ends and reads
     * again after `ready`, since messages are not kept while it is disconnected. Permission: finance:ledger:read.
     * </pre>
     */
    public void streamEvents(finance.v1.Finance.StreamEventsRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.StreamEventsResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncServerStreamingCall(
          getChannel().newCall(getStreamEventsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * GetSettings returns the settings of the workspace. Permission: finance:ledger:read.
     * </pre>
     */
    public void getSettings(finance.v1.Finance.GetSettingsRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.GetSettingsResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetSettingsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * CreateAccount creates an account; the opening balance is posted to the ledger. Needs idempotency_key. Permission: finance:ledger:write.
     * </pre>
     */
    public void createAccount(finance.v1.Finance.CreateAccountRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.CreateAccountResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCreateAccountMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * UpdateAccount changes the name or limit of an account (never the opening balance). Needs expected_version. Permission: finance:ledger:write.
     * </pre>
     */
    public void updateAccount(finance.v1.Finance.UpdateAccountRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.UpdateAccountResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUpdateAccountMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * AdjustAccountBalance posts an adjustment so the balance equals the real balance, with a required reason. Needs idempotency_key. Permission: finance:ledger:write.
     * </pre>
     */
    public void adjustAccountBalance(finance.v1.Finance.AdjustAccountBalanceRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.AdjustAccountBalanceResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getAdjustAccountBalanceMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * SetAccountAccess sets the visibility, include-in-overview and grants of an account. Permission: finance:ledger:write.
     * </pre>
     */
    public void setAccountAccess(finance.v1.Finance.SetAccountAccessRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.SetAccountAccessResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getSetAccountAccessMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * ArchiveAccount archives an account with a zero balance (idempotent by state). Permission: finance:ledger:write.
     * </pre>
     */
    public void archiveAccount(finance.v1.Finance.ArchiveAccountRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.ArchiveAccountResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getArchiveAccountMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * RestoreAccount restores an archived account (idempotent by state). Permission: finance:ledger:write.
     * </pre>
     */
    public void restoreAccount(finance.v1.Finance.RestoreAccountRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.RestoreAccountResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getRestoreAccountMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * DeleteAccount deletes an account that never had an entry. Permission: finance:ledger:write.
     * </pre>
     */
    public void deleteAccount(finance.v1.Finance.DeleteAccountRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.DeleteAccountResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDeleteAccountMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * CreateCategory creates a category. Permission: finance:ledger:write.
     * </pre>
     */
    public void createCategory(finance.v1.Finance.CreateCategoryRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.CreateCategoryResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCreateCategoryMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * UpdateCategory changes the name, icon or colour of a category. Needs expected_version. Permission: finance:ledger:write.
     * </pre>
     */
    public void updateCategory(finance.v1.Finance.UpdateCategoryRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.UpdateCategoryResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUpdateCategoryMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * ArchiveCategory archives a category and ends its budget rule from the current month (idempotent by state). Permission: finance:ledger:write.
     * </pre>
     */
    public void archiveCategory(finance.v1.Finance.ArchiveCategoryRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.ArchiveCategoryResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getArchiveCategoryMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * RestoreCategory restores an archived category (idempotent by state). Permission: finance:ledger:write.
     * </pre>
     */
    public void restoreCategory(finance.v1.Finance.RestoreCategoryRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.RestoreCategoryResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getRestoreCategoryMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * DeleteCategory deletes a category that was never used. Permission: finance:ledger:write.
     * </pre>
     */
    public void deleteCategory(finance.v1.Finance.DeleteCategoryRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.DeleteCategoryResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDeleteCategoryMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * ReassignCategory merges the splits of a category into another of the same kind. Permission: finance:ledger:write.
     * </pre>
     */
    public void reassignCategory(finance.v1.Finance.ReassignCategoryRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.ReassignCategoryResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getReassignCategoryMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * PreviewAccountMove reads what moving accounts to another workspace would do: the group that moves together, the
     * blockers, the counts and the category plan. Writes nothing. Permission: finance:ledger:write.
     * </pre>
     */
    public void previewAccountMove(finance.v1.Finance.PreviewAccountMoveRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.PreviewAccountMoveResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getPreviewAccountMoveMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * MoveAccounts moves accounts, with their whole history and the accounts linked to them, to another workspace of the
     * caller. Needs idempotency_key. Permission: finance:ledger:write.
     * </pre>
     */
    public void moveAccounts(finance.v1.Finance.MoveAccountsRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.MoveAccountsResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getMoveAccountsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * CreateTransaction records an income or expense with splits. Needs idempotency_key. Permission: finance:ledger:write.
     * </pre>
     */
    public void createTransaction(finance.v1.Finance.CreateTransactionRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.CreateTransactionResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCreateTransactionMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * UpdateTransaction changes a transaction; a money-affecting change posts reversals and new entries. Needs expected_version. Permission: finance:ledger:write.
     * </pre>
     */
    public void updateTransaction(finance.v1.Finance.UpdateTransactionRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.UpdateTransactionResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUpdateTransactionMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * ListTransactionEvents lists what happened to the transactions that have a source (created, voided, restored), in
     * id order after after_id. Internal (no gateway route): the service role finance_event_reader of the services that
     * keep a record of those transactions. Permission: finance:event:read.
     * </pre>
     */
    public void listTransactionEvents(finance.v1.Finance.ListTransactionEventsRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.ListTransactionEventsResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListTransactionEventsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * ListTransactionsBySource returns the current state of the transactions of the given sources, for reconciliation.
     * Internal, same permission as ListTransactionEvents.
     * </pre>
     */
    public void listTransactionsBySource(finance.v1.Finance.ListTransactionsBySourceRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.ListTransactionsBySourceResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListTransactionsBySourceMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * ResetWorkspaceData deletes everything a personal workspace holds (accounts, transactions, debts, budgets, ...) and
     * recreates its settings; the system categories stay. Internal (no gateway route): called by the workspace service.
     * Idempotent. Permission: finance:workspace:reset.
     * </pre>
     */
    public void resetWorkspaceData(finance.v1.Finance.ResetWorkspaceDataRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.ResetWorkspaceDataResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getResetWorkspaceDataMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * DeleteTransaction voids a transaction (idempotent by state). Permission: finance:ledger:write.
     * </pre>
     */
    public void deleteTransaction(finance.v1.Finance.DeleteTransactionRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.DeleteTransactionResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDeleteTransactionMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * UndoDeleteTransaction reposts a voided transaction within the undo grace period. Permission: finance:ledger:write.
     * </pre>
     */
    public void undoDeleteTransaction(finance.v1.Finance.UndoDeleteTransactionRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.UndoDeleteTransactionResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUndoDeleteTransactionMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * CompleteTransaction posts a planned transaction (idempotent by state). Needs idempotency_key and expected_version. Permission: finance:ledger:write.
     * </pre>
     */
    public void completeTransaction(finance.v1.Finance.CompleteTransactionRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.CompleteTransactionResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCompleteTransactionMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * CreateRefund records a refund linked to an expense. Needs idempotency_key. Permission: finance:ledger:write.
     * </pre>
     */
    public void createRefund(finance.v1.Finance.CreateRefundRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.CreateRefundResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCreateRefundMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * CreateTransfer moves money between two accounts, with an optional fee. Needs idempotency_key. Permission: finance:ledger:write.
     * </pre>
     */
    public void createTransfer(finance.v1.Finance.CreateTransferRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.CreateTransferResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCreateTransferMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * UpdateTransfer changes a transfer. Needs expected_version. Permission: finance:ledger:write.
     * </pre>
     */
    public void updateTransfer(finance.v1.Finance.UpdateTransferRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.UpdateTransferResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUpdateTransferMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * DeleteTransfer voids a transfer (idempotent by state). Permission: finance:ledger:write.
     * </pre>
     */
    public void deleteTransfer(finance.v1.Finance.DeleteTransferRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.DeleteTransferResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDeleteTransferMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * UndoDeleteTransfer reposts a voided transfer within the undo grace period. Permission: finance:ledger:write.
     * </pre>
     */
    public void undoDeleteTransfer(finance.v1.Finance.UndoDeleteTransferRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.UndoDeleteTransferResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUndoDeleteTransferMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * SetWorkspaceBudget sets the workspace budget from a month on (a new effective-dated rule). Permission: finance:ledger:write.
     * </pre>
     */
    public void setWorkspaceBudget(finance.v1.Finance.SetWorkspaceBudgetRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.SetWorkspaceBudgetResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getSetWorkspaceBudgetMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * SetCategoryBudget sets a category budget from a month on (a new effective-dated rule). Permission: finance:ledger:write.
     * </pre>
     */
    public void setCategoryBudget(finance.v1.Finance.SetCategoryBudgetRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.SetCategoryBudgetResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getSetCategoryBudgetMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * ClearBudget ends a budget rule from a month on. Permission: finance:ledger:write.
     * </pre>
     */
    public void clearBudget(finance.v1.Finance.ClearBudgetRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.ClearBudgetResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getClearBudgetMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * CreateDebt opens a lend or borrow debt and posts its ledger entry. Needs idempotency_key. Permission: finance:ledger:write.
     * </pre>
     */
    public void createDebt(finance.v1.Finance.CreateDebtRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.CreateDebtResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCreateDebtMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * UpdateDebt changes the counterparty, due date or note. Needs expected_version. Permission: finance:ledger:write.
     * </pre>
     */
    public void updateDebt(finance.v1.Finance.UpdateDebtRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.UpdateDebtResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUpdateDebtMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * VoidDebt voids a debt without payments (idempotent by state). Permission: finance:ledger:write.
     * </pre>
     */
    public void voidDebt(finance.v1.Finance.VoidDebtRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.VoidDebtResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getVoidDebtMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * UndoVoidDebt reopens a voided debt within the undo grace period. Permission: finance:ledger:write.
     * </pre>
     */
    public void undoVoidDebt(finance.v1.Finance.UndoVoidDebtRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.UndoVoidDebtResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUndoVoidDebtMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * RecordDebtPayment records a payment (principal + interest + fee). Needs idempotency_key. Permission: finance:ledger:write.
     * </pre>
     */
    public void recordDebtPayment(finance.v1.Finance.RecordDebtPaymentRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.RecordDebtPaymentResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getRecordDebtPaymentMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * VoidDebtPayment voids a payment (idempotent by state). Permission: finance:ledger:write.
     * </pre>
     */
    public void voidDebtPayment(finance.v1.Finance.VoidDebtPaymentRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.VoidDebtPaymentResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getVoidDebtPaymentMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * UndoVoidDebtPayment reposts a voided payment within the undo grace period. Permission: finance:ledger:write.
     * </pre>
     */
    public void undoVoidDebtPayment(finance.v1.Finance.UndoVoidDebtPaymentRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.UndoVoidDebtPaymentResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUndoVoidDebtPaymentMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * AdjustDebt adjusts the outstanding principal with a required reason, no cash movement. Needs idempotency_key. Permission: finance:ledger:write.
     * </pre>
     */
    public void adjustDebt(finance.v1.Finance.AdjustDebtRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.AdjustDebtResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getAdjustDebtMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * ConvertDebtToLoan turns a debt into a loan paid monthly; its earlier payments stay as history. Needs expected_version and idempotency_key. Permission: finance:ledger:write.
     * </pre>
     */
    public void convertDebtToLoan(finance.v1.Finance.ConvertDebtToLoanRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.ConvertDebtToLoanResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getConvertDebtToLoanMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * RemoveDebtLoan drops the loan terms of a debt and its generated schedule; every payment is kept. Needs expected_version. Permission: finance:ledger:write.
     * </pre>
     */
    public void removeDebtLoan(finance.v1.Finance.RemoveDebtLoanRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.RemoveDebtLoanResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getRemoveDebtLoanMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * SetDebtRate adds (or changes the one of the same day) a rate change of a loan; the periods not paid yet are recomputed. Permission: finance:ledger:write.
     * </pre>
     */
    public void setDebtRate(finance.v1.Finance.SetDebtRateRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.SetDebtRateResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getSetDebtRateMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * DeleteDebtRate removes a rate change of a loan; the periods not paid yet are recomputed. Permission: finance:ledger:write.
     * </pre>
     */
    public void deleteDebtRate(finance.v1.Finance.DeleteDebtRateRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.DeleteDebtRateResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDeleteDebtRateMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * PreviewDebtSchedule computes the schedule of loan terms without saving anything. Permission: finance:ledger:read.
     * </pre>
     */
    public void previewDebtSchedule(finance.v1.Finance.PreviewDebtScheduleRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.PreviewDebtScheduleResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getPreviewDebtScheduleMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * CreateSavingsGoal creates a savings goal. A goal is not an account: it holds allocations of money that sits in real accounts. Needs idempotency_key. Permission: finance:ledger:write.
     * </pre>
     */
    public void createSavingsGoal(finance.v1.Finance.CreateSavingsGoalRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.CreateSavingsGoalResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCreateSavingsGoalMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * UpdateSavingsGoal changes the name, note, target, target date, monthly amount or reminder day. Needs expected_version. Permission: finance:ledger:write.
     * </pre>
     */
    public void updateSavingsGoal(finance.v1.Finance.UpdateSavingsGoalRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.UpdateSavingsGoalResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUpdateSavingsGoalMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * SetSavingsGoalAccess sets the visibility and the grants of a goal. Needs expected_version. Permission: finance:ledger:write.
     * </pre>
     */
    public void setSavingsGoalAccess(finance.v1.Finance.SetSavingsGoalAccessRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.SetSavingsGoalAccessResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getSetSavingsGoalAccessMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * ArchiveSavingsGoal archives a goal without allocation (idempotent by state). Permission: finance:ledger:write.
     * </pre>
     */
    public void archiveSavingsGoal(finance.v1.Finance.ArchiveSavingsGoalRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.ArchiveSavingsGoalResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getArchiveSavingsGoalMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * RestoreSavingsGoal restores an archived goal (idempotent by state). Permission: finance:ledger:write.
     * </pre>
     */
    public void restoreSavingsGoal(finance.v1.Finance.RestoreSavingsGoalRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.RestoreSavingsGoalResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getRestoreSavingsGoalMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * AddSavingsContribution allocates money of an account to a goal; it moves no money and posts no ledger entry. Needs idempotency_key. Permission: finance:ledger:write.
     * </pre>
     */
    public void addSavingsContribution(finance.v1.Finance.AddSavingsContributionRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.AddSavingsContributionResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getAddSavingsContributionMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * WithdrawSavings releases money allocated on an account back to it; it moves no money. Needs idempotency_key. Permission: finance:ledger:write.
     * </pre>
     */
    public void withdrawSavings(finance.v1.Finance.WithdrawSavingsRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.WithdrawSavingsResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getWithdrawSavingsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * UseSavings links an expense, a transfer or a debt payment that exists to a goal: the goal gives that much of its money to it. It moves no money and posts no ledger entry. Needs idempotency_key. Permission: finance:ledger:write.
     * </pre>
     */
    public void useSavings(finance.v1.Finance.UseSavingsRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.UseSavingsResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUseSavingsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * MarkSavingsGoalUsed confirms the goal did its job; release_unused gives back what it still holds. Needs idempotency_key. Permission: finance:ledger:write.
     * </pre>
     */
    public void markSavingsGoalUsed(finance.v1.Finance.MarkSavingsGoalUsedRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.MarkSavingsGoalUsedResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getMarkSavingsGoalUsedMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * ReopenSavingsGoal takes a goal back from used (idempotent by state). Permission: finance:ledger:write.
     * </pre>
     */
    public void reopenSavingsGoal(finance.v1.Finance.ReopenSavingsGoalRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.ReopenSavingsGoalResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getReopenSavingsGoalMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * ListInstallmentPlans lists the installment plans of the cards the caller can see (by account / status) with the card's installment breakdown. Permission: finance:ledger:read.
     * </pre>
     */
    public void listInstallmentPlans(finance.v1.Finance.ListInstallmentPlansRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.ListInstallmentPlansResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListInstallmentPlansMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * GetInstallmentPlan returns one plan with its periods, allocations and settlement. Permission: finance:ledger:read.
     * </pre>
     */
    public void getInstallmentPlan(finance.v1.Finance.GetInstallmentPlanRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.GetInstallmentPlanResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetInstallmentPlanMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * ListLinkableTransfers lists the posted transfers into the card of a plan with what of each is allocated. Permission: finance:ledger:read.
     * </pre>
     */
    public void listLinkableTransfers(finance.v1.Finance.ListLinkableTransfersRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.ListLinkableTransfersResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListLinkableTransfersMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * PreviewInstallmentSettlement reads what an early settlement would close; it suggests no amount. Permission: finance:ledger:read.
     * </pre>
     */
    public void previewInstallmentSettlement(finance.v1.Finance.PreviewInstallmentSettlementRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.PreviewInstallmentSettlementResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getPreviewInstallmentSettlementMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * CreateInstallmentPlan creates a plan and its whole schedule (metadata: it posts no entry itself). Needs idempotency_key. Permission: finance:ledger:write.
     * </pre>
     */
    public void createInstallmentPlan(finance.v1.Finance.CreateInstallmentPlanRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.CreateInstallmentPlanResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCreateInstallmentPlanMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * UpdateInstallmentPlan changes the name and the note. Needs expected_version. Permission: finance:ledger:write.
     * </pre>
     */
    public void updateInstallmentPlan(finance.v1.Finance.UpdateInstallmentPlanRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.UpdateInstallmentPlanResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUpdateInstallmentPlanMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * CancelInstallmentPlan cancels a plan: its open periods are cancelled, nothing is deleted or reversed. Permission: finance:ledger:write.
     * </pre>
     */
    public void cancelInstallmentPlan(finance.v1.Finance.CancelInstallmentPlanRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.CancelInstallmentPlanResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCancelInstallmentPlanMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * MarkInstallmentCharged marks that the bank/merchant charged a period (bank conversion, full upfront). Permission: finance:ledger:write.
     * </pre>
     */
    public void markInstallmentCharged(finance.v1.Finance.MarkInstallmentChargedRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.MarkInstallmentChargedResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getMarkInstallmentChargedMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * RecordInstallmentCharge records a real merchant charge of a monthly_charges period: it posts one expense. Needs idempotency_key. Permission: finance:ledger:write.
     * </pre>
     */
    public void recordInstallmentCharge(finance.v1.Finance.RecordInstallmentChargeRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.RecordInstallmentChargeResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getRecordInstallmentChargeMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * UndoInstallmentCharge voids the expense of a charge through the plan and returns the period to planned. Permission: finance:ledger:write.
     * </pre>
     */
    public void undoInstallmentCharge(finance.v1.Finance.UndoInstallmentChargeRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.UndoInstallmentChargeResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUndoInstallmentChargeMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * RecordInstallmentPayment allocates (part of) a transfer bank -&gt; card to periods; the transfer is created or linked. Needs idempotency_key. Permission: finance:ledger:write.
     * </pre>
     */
    public void recordInstallmentPayment(finance.v1.Finance.RecordInstallmentPaymentRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.RecordInstallmentPaymentResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getRecordInstallmentPaymentMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * UndoInstallmentPayment voids one allocation; the transfer stays as an ordinary repayment. Permission: finance:ledger:write.
     * </pre>
     */
    public void undoInstallmentPayment(finance.v1.Finance.UndoInstallmentPaymentRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.UndoInstallmentPaymentResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUndoInstallmentPaymentMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * WaiveInstallment forgives the remaining part of a period. Permission: finance:ledger:write.
     * </pre>
     */
    public void waiveInstallment(finance.v1.Finance.WaiveInstallmentRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.WaiveInstallmentResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getWaiveInstallmentMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * SettleInstallmentPlan settles a plan early; every amount is explicit. Needs idempotency_key. Permission: finance:ledger:write.
     * </pre>
     */
    public void settleInstallmentPlan(finance.v1.Finance.SettleInstallmentPlanRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.SettleInstallmentPlanResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getSettleInstallmentPlanMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * UndoInstallmentSettlement reverses a settlement within the undo grace period. Permission: finance:ledger:write.
     * </pre>
     */
    public void undoInstallmentSettlement(finance.v1.Finance.UndoInstallmentSettlementRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.UndoInstallmentSettlementResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUndoInstallmentSettlementMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * UpdateSettings changes the settings of the workspace. Permission: finance:settings:write.
     * </pre>
     */
    public void updateSettings(finance.v1.Finance.UpdateSettingsRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.UpdateSettingsResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUpdateSettingsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * SetInterestTerms sets the interest terms of a savings account from effective_from (half-open [effective_from, next
     * change)): it closes the row in force at that date and inserts the new one; past rows never change. A term deposit's
     * rate is fixed for its term and refused here unless its contract is floating. Needs idempotency_key. Permission: finance:ledger:write.
     * </pre>
     */
    public void setInterestTerms(finance.v1.Finance.SetInterestTermsRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.SetInterestTermsResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getSetInterestTermsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * ListInterestTerms lists the rate history of an account, oldest first, including rows scheduled for the future. Permission: finance:ledger:read.
     * </pre>
     */
    public void listInterestTerms(finance.v1.Finance.ListInterestTermsRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.ListInterestTermsResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListInterestTermsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * CancelScheduledInterestTerms removes a row that has not taken effect yet and reopens the row before it. Permission: finance:ledger:write.
     * </pre>
     */
    public void cancelScheduledInterestTerms(finance.v1.Finance.CancelScheduledInterestTermsRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.CancelScheduledInterestTermsResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCancelScheduledInterestTermsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * RecordInterestPayment records interest a bank really paid for a period: an income on the interest_received category
     * plus the link to the savings account or contract it belongs to. One receipt per period. Needs idempotency_key. Permission: finance:ledger:write.
     * </pre>
     */
    public void recordInterestPayment(finance.v1.Finance.RecordInterestPaymentRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.RecordInterestPaymentResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getRecordInterestPaymentMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * GetInterestProjection estimates the interest of one account with the monthly rows. An estimate, never posted. Permission: finance:ledger:read.
     * </pre>
     */
    public void getInterestProjection(finance.v1.Finance.GetInterestProjectionRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.GetInterestProjectionResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetInterestProjectionMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * GetInterestProjections is the batch form for lists: the summary of many accounts in a constant number of queries. Permission: finance:ledger:read.
     * </pre>
     */
    public void getInterestProjections(finance.v1.Finance.GetInterestProjectionsRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.GetInterestProjectionsResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetInterestProjectionsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * OpenTermDeposit creates the term-deposit account, its contract and the funding transfer from another account in one
     * atomic write. The start date is today. Needs idempotency_key. Permission: finance:ledger:write.
     * </pre>
     */
    public void openTermDeposit(finance.v1.Finance.OpenTermDepositRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.OpenTermDepositResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getOpenTermDepositMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * GetDepositContract returns the contract of a term-deposit account (or by contract id) with its renewal chain, events and open proposal. Permission: finance:ledger:read.
     * </pre>
     */
    public void getDepositContract(finance.v1.Finance.GetDepositContractRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.GetDepositContractResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetDepositContractMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * ListDepositContracts lists the contracts of the accounts the caller can view. Permission: finance:ledger:read.
     * </pre>
     */
    public void listDepositContracts(finance.v1.Finance.ListDepositContractsRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.ListDepositContractsResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListDepositContractsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * CorrectDepositTerms fixes a data-entry mistake of a contract while nothing depends on it yet. Needs expected_version. Permission: finance:ledger:write.
     * </pre>
     */
    public void correctDepositTerms(finance.v1.Finance.CorrectDepositTermsRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.CorrectDepositTermsResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCorrectDepositTermsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * SetDepositAutoRenew turns the renewal at maturity on or off. Needs expected_version. Permission: finance:ledger:write.
     * </pre>
     */
    public void setDepositAutoRenew(finance.v1.Finance.SetDepositAutoRenewRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.SetDepositAutoRenewResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getSetDepositAutoRenewMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * SettleDepositMaturity settles a matured contract: pays it out or renews it into a new account and contract, in one
     * atomic write. Needs idempotency_key and expected_version. Permission: finance:ledger:write.
     * </pre>
     */
    public void settleDepositMaturity(finance.v1.Finance.SettleDepositMaturityRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.SettleDepositMaturityResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getSettleDepositMaturityMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * EarlyWithdrawTermDeposit withdraws a whole deposit before its maturity date from bank-confirmed amounts. Needs idempotency_key and expected_version. Permission: finance:ledger:write.
     * </pre>
     */
    public void earlyWithdrawTermDeposit(finance.v1.Finance.EarlyWithdrawTermDepositRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.EarlyWithdrawTermDepositResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getEarlyWithdrawTermDepositMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * CancelDepositContract cancels a contract that was entered by mistake and reverses its entries. Needs idempotency_key and expected_version. Permission: finance:ledger:write.
     * </pre>
     */
    public void cancelDepositContract(finance.v1.Finance.CancelDepositContractRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.CancelDepositContractResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCancelDepositContractMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * ListRenewalProposals lists the maturities that wait for an action. Permission: finance:ledger:read.
     * </pre>
     */
    public void listRenewalProposals(finance.v1.Finance.ListRenewalProposalsRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.ListRenewalProposalsResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListRenewalProposalsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * DismissRenewalProposal closes a proposal without settling: the contract stays matured. Idempotent by state. Permission: finance:ledger:write.
     * </pre>
     */
    public void dismissRenewalProposal(finance.v1.Finance.DismissRenewalProposalRequest request,
        io.grpc.stub.StreamObserver<finance.v1.Finance.DismissRenewalProposalResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDismissRenewalProposalMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   * A stub to allow clients to do synchronous rpc calls to service FinanceService.
   * <pre>
   * FinanceService keeps the money of a workspace (personal or family): accounts, categories, transactions,
   * transfers, budgets, debts and the reports on them. Every request names a workspace_id; the service checks the
   * membership with the workspace service and then the access of the caller to each account. Amounts are int64 minor
   * units of the currency of their account (the gateway sends int64 as a string); amounts of different currencies are
   * never added. Balances are never stored: they come from immutable ledger entries.
   * Safety contract of the writes: every create carries a required idempotency_key (a UUID); every update carries a
   * required expected_version (ABORTED when stale); void, delete, archive and restore are idempotent by state; undo is
   * accepted only inside the server-side grace period.
   * </pre>
   */
  public static final class FinanceServiceBlockingStub
      extends io.grpc.stub.AbstractBlockingStub<FinanceServiceBlockingStub> {
    private FinanceServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected FinanceServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new FinanceServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * ListAccounts lists the accounts the caller can access, balances computed from the ledger. Permission: finance:ledger:read.
     * </pre>
     */
    public finance.v1.Finance.ListAccountsResponse listAccounts(finance.v1.Finance.ListAccountsRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListAccountsMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * GetAccount returns one account with its balance, opening balance and what the caller may do on it. Permission: finance:ledger:read.
     * </pre>
     */
    public finance.v1.Finance.GetAccountResponse getAccount(finance.v1.Finance.GetAccountRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetAccountMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * GetAccountSummary returns the income, expense, net, transfers and adjustments of an account in a month (transfers are never income or expense). Permission: finance:ledger:read.
     * </pre>
     */
    public finance.v1.Finance.GetAccountSummaryResponse getAccountSummary(finance.v1.Finance.GetAccountSummaryRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetAccountSummaryMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * ListAccountEntries lists the ledger history of one account, newest first. Permission: finance:ledger:read.
     * </pre>
     */
    public finance.v1.Finance.ListAccountEntriesResponse listAccountEntries(finance.v1.Finance.ListAccountEntriesRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListAccountEntriesMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * ListAccountAccess lists who may use a private or restricted account (its owner and managers only). Permission: finance:ledger:read.
     * </pre>
     */
    public finance.v1.Finance.ListAccountAccessResponse listAccountAccess(finance.v1.Finance.ListAccountAccessRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListAccountAccessMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * ListCategories lists the categories, archived ones on request. Permission: finance:ledger:read.
     * </pre>
     */
    public finance.v1.Finance.ListCategoriesResponse listCategories(finance.v1.Finance.ListCategoriesRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListCategoriesMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * ListSystemCategories lists the system categories every workspace shares. Permission: finance:system:write.
     * </pre>
     */
    public finance.v1.Finance.ListSystemCategoriesResponse listSystemCategories(finance.v1.Finance.ListSystemCategoriesRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListSystemCategoriesMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * PutSystemCategory creates a system category (version 0) or changes one by its key. A protected one keeps its
     * kind. Permission: finance:system:write.
     * </pre>
     */
    public finance.v1.Finance.PutSystemCategoryResponse putSystemCategory(finance.v1.Finance.PutSystemCategoryRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getPutSystemCategoryMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * ArchiveSystemCategory retires a system category (not a protected one). Idempotent by state. Permission:
     * finance:system:write.
     * </pre>
     */
    public finance.v1.Finance.ArchiveSystemCategoryResponse archiveSystemCategory(finance.v1.Finance.ArchiveSystemCategoryRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getArchiveSystemCategoryMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * RestoreSystemCategory brings a retired system category back. Idempotent by state. Permission: finance:system:write.
     * </pre>
     */
    public finance.v1.Finance.RestoreSystemCategoryResponse restoreSystemCategory(finance.v1.Finance.RestoreSystemCategoryRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getRestoreSystemCategoryMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * ListTransactions lists transactions of the accounts the caller can access, filtered, newest first. Permission: finance:ledger:read.
     * </pre>
     */
    public finance.v1.Finance.ListTransactionsResponse listTransactions(finance.v1.Finance.ListTransactionsRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListTransactionsMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * GetTransaction returns one transaction with its splits. Permission: finance:ledger:read.
     * </pre>
     */
    public finance.v1.Finance.GetTransactionResponse getTransaction(finance.v1.Finance.GetTransactionRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetTransactionMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * ListRefunds lists the refunds of one purchase. Permission: finance:ledger:read.
     * </pre>
     */
    public finance.v1.Finance.ListRefundsResponse listRefunds(finance.v1.Finance.ListRefundsRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListRefundsMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * ListBudgets returns the budgets in force in a month (effective-dated rules) with spent and remaining. Permission: finance:ledger:read.
     * </pre>
     */
    public finance.v1.Finance.ListBudgetsResponse listBudgets(finance.v1.Finance.ListBudgetsRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListBudgetsMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * ListBudgetHistory lists every budget rule of the workspace or of a category with its period. Permission: finance:ledger:read.
     * </pre>
     */
    public finance.v1.Finance.ListBudgetHistoryResponse listBudgetHistory(finance.v1.Finance.ListBudgetHistoryRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListBudgetHistoryMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * ListDebts lists the debts the caller can access. Permission: finance:ledger:read.
     * </pre>
     */
    public finance.v1.Finance.ListDebtsResponse listDebts(finance.v1.Finance.ListDebtsRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListDebtsMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * GetDebt returns one debt with outstanding, paid, interest and fee totals. Permission: finance:ledger:read.
     * </pre>
     */
    public finance.v1.Finance.GetDebtResponse getDebt(finance.v1.Finance.GetDebtRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetDebtMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * ListDebtPayments lists the payments of a debt. Permission: finance:ledger:read.
     * </pre>
     */
    public finance.v1.Finance.ListDebtPaymentsResponse listDebtPayments(finance.v1.Finance.ListDebtPaymentsRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListDebtPaymentsMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * GetQuickAdd returns what the quick add needs: categories and accounts in the order of the caller's own usage. Permission: finance:ledger:read.
     * </pre>
     */
    public finance.v1.Finance.GetQuickAddResponse getQuickAdd(finance.v1.Finance.GetQuickAddRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetQuickAddMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * GetDashboard returns the balances, income, expense, budget usage and (family) the family block of a month. Permission: finance:ledger:read.
     * </pre>
     */
    public finance.v1.Finance.GetDashboardResponse getDashboard(finance.v1.Finance.GetDashboardRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetDashboardMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * GetReport returns the analysis, cash flow and trends of a range. Permission: finance:ledger:read.
     * </pre>
     */
    public finance.v1.Finance.GetReportResponse getReport(finance.v1.Finance.GetReportRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetReportMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * ListSavingsGoals lists the savings goals the caller can see, with progress, pace and whether they are underfunded. Permission: finance:ledger:read.
     * </pre>
     */
    public finance.v1.Finance.ListSavingsGoalsResponse listSavingsGoals(finance.v1.Finance.ListSavingsGoalsRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListSavingsGoalsMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * GetSavingsGoal returns one goal with its allocations per account. Permission: finance:ledger:read.
     * </pre>
     */
    public finance.v1.Finance.GetSavingsGoalResponse getSavingsGoal(finance.v1.Finance.GetSavingsGoalRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetSavingsGoalMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * ListSavingsEntries lists the contributions and withdrawals of a goal or an account, newest first. Permission: finance:ledger:read.
     * </pre>
     */
    public finance.v1.Finance.ListSavingsEntriesResponse listSavingsEntries(finance.v1.Finance.ListSavingsEntriesRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListSavingsEntriesMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * GetSavingsReport returns the savings analytics of a range: totals, net contribution per month, goals per pace, savings rate. Permission: finance:ledger:read.
     * </pre>
     */
    public finance.v1.Finance.GetSavingsReportResponse getSavingsReport(finance.v1.Finance.GetSavingsReportRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetSavingsReportMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * StreamEvents is the realtime channel of a workspace: the first message is `ready`, then one message per change
     * made by any device or member (`entity` says what changed, a hint only: no data travels, the client reads again
     * through the normal calls) and a heartbeat every 25 seconds. The client reconnects when the stream ends and reads
     * again after `ready`, since messages are not kept while it is disconnected. Permission: finance:ledger:read.
     * </pre>
     */
    public java.util.Iterator<finance.v1.Finance.StreamEventsResponse> streamEvents(
        finance.v1.Finance.StreamEventsRequest request) {
      return io.grpc.stub.ClientCalls.blockingServerStreamingCall(
          getChannel(), getStreamEventsMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * GetSettings returns the settings of the workspace. Permission: finance:ledger:read.
     * </pre>
     */
    public finance.v1.Finance.GetSettingsResponse getSettings(finance.v1.Finance.GetSettingsRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetSettingsMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * CreateAccount creates an account; the opening balance is posted to the ledger. Needs idempotency_key. Permission: finance:ledger:write.
     * </pre>
     */
    public finance.v1.Finance.CreateAccountResponse createAccount(finance.v1.Finance.CreateAccountRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCreateAccountMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * UpdateAccount changes the name or limit of an account (never the opening balance). Needs expected_version. Permission: finance:ledger:write.
     * </pre>
     */
    public finance.v1.Finance.UpdateAccountResponse updateAccount(finance.v1.Finance.UpdateAccountRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUpdateAccountMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * AdjustAccountBalance posts an adjustment so the balance equals the real balance, with a required reason. Needs idempotency_key. Permission: finance:ledger:write.
     * </pre>
     */
    public finance.v1.Finance.AdjustAccountBalanceResponse adjustAccountBalance(finance.v1.Finance.AdjustAccountBalanceRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getAdjustAccountBalanceMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * SetAccountAccess sets the visibility, include-in-overview and grants of an account. Permission: finance:ledger:write.
     * </pre>
     */
    public finance.v1.Finance.SetAccountAccessResponse setAccountAccess(finance.v1.Finance.SetAccountAccessRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getSetAccountAccessMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * ArchiveAccount archives an account with a zero balance (idempotent by state). Permission: finance:ledger:write.
     * </pre>
     */
    public finance.v1.Finance.ArchiveAccountResponse archiveAccount(finance.v1.Finance.ArchiveAccountRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getArchiveAccountMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * RestoreAccount restores an archived account (idempotent by state). Permission: finance:ledger:write.
     * </pre>
     */
    public finance.v1.Finance.RestoreAccountResponse restoreAccount(finance.v1.Finance.RestoreAccountRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getRestoreAccountMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * DeleteAccount deletes an account that never had an entry. Permission: finance:ledger:write.
     * </pre>
     */
    public finance.v1.Finance.DeleteAccountResponse deleteAccount(finance.v1.Finance.DeleteAccountRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDeleteAccountMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * CreateCategory creates a category. Permission: finance:ledger:write.
     * </pre>
     */
    public finance.v1.Finance.CreateCategoryResponse createCategory(finance.v1.Finance.CreateCategoryRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCreateCategoryMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * UpdateCategory changes the name, icon or colour of a category. Needs expected_version. Permission: finance:ledger:write.
     * </pre>
     */
    public finance.v1.Finance.UpdateCategoryResponse updateCategory(finance.v1.Finance.UpdateCategoryRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUpdateCategoryMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * ArchiveCategory archives a category and ends its budget rule from the current month (idempotent by state). Permission: finance:ledger:write.
     * </pre>
     */
    public finance.v1.Finance.ArchiveCategoryResponse archiveCategory(finance.v1.Finance.ArchiveCategoryRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getArchiveCategoryMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * RestoreCategory restores an archived category (idempotent by state). Permission: finance:ledger:write.
     * </pre>
     */
    public finance.v1.Finance.RestoreCategoryResponse restoreCategory(finance.v1.Finance.RestoreCategoryRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getRestoreCategoryMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * DeleteCategory deletes a category that was never used. Permission: finance:ledger:write.
     * </pre>
     */
    public finance.v1.Finance.DeleteCategoryResponse deleteCategory(finance.v1.Finance.DeleteCategoryRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDeleteCategoryMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * ReassignCategory merges the splits of a category into another of the same kind. Permission: finance:ledger:write.
     * </pre>
     */
    public finance.v1.Finance.ReassignCategoryResponse reassignCategory(finance.v1.Finance.ReassignCategoryRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getReassignCategoryMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * PreviewAccountMove reads what moving accounts to another workspace would do: the group that moves together, the
     * blockers, the counts and the category plan. Writes nothing. Permission: finance:ledger:write.
     * </pre>
     */
    public finance.v1.Finance.PreviewAccountMoveResponse previewAccountMove(finance.v1.Finance.PreviewAccountMoveRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getPreviewAccountMoveMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * MoveAccounts moves accounts, with their whole history and the accounts linked to them, to another workspace of the
     * caller. Needs idempotency_key. Permission: finance:ledger:write.
     * </pre>
     */
    public finance.v1.Finance.MoveAccountsResponse moveAccounts(finance.v1.Finance.MoveAccountsRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getMoveAccountsMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * CreateTransaction records an income or expense with splits. Needs idempotency_key. Permission: finance:ledger:write.
     * </pre>
     */
    public finance.v1.Finance.CreateTransactionResponse createTransaction(finance.v1.Finance.CreateTransactionRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCreateTransactionMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * UpdateTransaction changes a transaction; a money-affecting change posts reversals and new entries. Needs expected_version. Permission: finance:ledger:write.
     * </pre>
     */
    public finance.v1.Finance.UpdateTransactionResponse updateTransaction(finance.v1.Finance.UpdateTransactionRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUpdateTransactionMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * ListTransactionEvents lists what happened to the transactions that have a source (created, voided, restored), in
     * id order after after_id. Internal (no gateway route): the service role finance_event_reader of the services that
     * keep a record of those transactions. Permission: finance:event:read.
     * </pre>
     */
    public finance.v1.Finance.ListTransactionEventsResponse listTransactionEvents(finance.v1.Finance.ListTransactionEventsRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListTransactionEventsMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * ListTransactionsBySource returns the current state of the transactions of the given sources, for reconciliation.
     * Internal, same permission as ListTransactionEvents.
     * </pre>
     */
    public finance.v1.Finance.ListTransactionsBySourceResponse listTransactionsBySource(finance.v1.Finance.ListTransactionsBySourceRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListTransactionsBySourceMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * ResetWorkspaceData deletes everything a personal workspace holds (accounts, transactions, debts, budgets, ...) and
     * recreates its settings; the system categories stay. Internal (no gateway route): called by the workspace service.
     * Idempotent. Permission: finance:workspace:reset.
     * </pre>
     */
    public finance.v1.Finance.ResetWorkspaceDataResponse resetWorkspaceData(finance.v1.Finance.ResetWorkspaceDataRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getResetWorkspaceDataMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * DeleteTransaction voids a transaction (idempotent by state). Permission: finance:ledger:write.
     * </pre>
     */
    public finance.v1.Finance.DeleteTransactionResponse deleteTransaction(finance.v1.Finance.DeleteTransactionRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDeleteTransactionMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * UndoDeleteTransaction reposts a voided transaction within the undo grace period. Permission: finance:ledger:write.
     * </pre>
     */
    public finance.v1.Finance.UndoDeleteTransactionResponse undoDeleteTransaction(finance.v1.Finance.UndoDeleteTransactionRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUndoDeleteTransactionMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * CompleteTransaction posts a planned transaction (idempotent by state). Needs idempotency_key and expected_version. Permission: finance:ledger:write.
     * </pre>
     */
    public finance.v1.Finance.CompleteTransactionResponse completeTransaction(finance.v1.Finance.CompleteTransactionRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCompleteTransactionMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * CreateRefund records a refund linked to an expense. Needs idempotency_key. Permission: finance:ledger:write.
     * </pre>
     */
    public finance.v1.Finance.CreateRefundResponse createRefund(finance.v1.Finance.CreateRefundRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCreateRefundMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * CreateTransfer moves money between two accounts, with an optional fee. Needs idempotency_key. Permission: finance:ledger:write.
     * </pre>
     */
    public finance.v1.Finance.CreateTransferResponse createTransfer(finance.v1.Finance.CreateTransferRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCreateTransferMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * UpdateTransfer changes a transfer. Needs expected_version. Permission: finance:ledger:write.
     * </pre>
     */
    public finance.v1.Finance.UpdateTransferResponse updateTransfer(finance.v1.Finance.UpdateTransferRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUpdateTransferMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * DeleteTransfer voids a transfer (idempotent by state). Permission: finance:ledger:write.
     * </pre>
     */
    public finance.v1.Finance.DeleteTransferResponse deleteTransfer(finance.v1.Finance.DeleteTransferRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDeleteTransferMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * UndoDeleteTransfer reposts a voided transfer within the undo grace period. Permission: finance:ledger:write.
     * </pre>
     */
    public finance.v1.Finance.UndoDeleteTransferResponse undoDeleteTransfer(finance.v1.Finance.UndoDeleteTransferRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUndoDeleteTransferMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * SetWorkspaceBudget sets the workspace budget from a month on (a new effective-dated rule). Permission: finance:ledger:write.
     * </pre>
     */
    public finance.v1.Finance.SetWorkspaceBudgetResponse setWorkspaceBudget(finance.v1.Finance.SetWorkspaceBudgetRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getSetWorkspaceBudgetMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * SetCategoryBudget sets a category budget from a month on (a new effective-dated rule). Permission: finance:ledger:write.
     * </pre>
     */
    public finance.v1.Finance.SetCategoryBudgetResponse setCategoryBudget(finance.v1.Finance.SetCategoryBudgetRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getSetCategoryBudgetMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * ClearBudget ends a budget rule from a month on. Permission: finance:ledger:write.
     * </pre>
     */
    public finance.v1.Finance.ClearBudgetResponse clearBudget(finance.v1.Finance.ClearBudgetRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getClearBudgetMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * CreateDebt opens a lend or borrow debt and posts its ledger entry. Needs idempotency_key. Permission: finance:ledger:write.
     * </pre>
     */
    public finance.v1.Finance.CreateDebtResponse createDebt(finance.v1.Finance.CreateDebtRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCreateDebtMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * UpdateDebt changes the counterparty, due date or note. Needs expected_version. Permission: finance:ledger:write.
     * </pre>
     */
    public finance.v1.Finance.UpdateDebtResponse updateDebt(finance.v1.Finance.UpdateDebtRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUpdateDebtMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * VoidDebt voids a debt without payments (idempotent by state). Permission: finance:ledger:write.
     * </pre>
     */
    public finance.v1.Finance.VoidDebtResponse voidDebt(finance.v1.Finance.VoidDebtRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getVoidDebtMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * UndoVoidDebt reopens a voided debt within the undo grace period. Permission: finance:ledger:write.
     * </pre>
     */
    public finance.v1.Finance.UndoVoidDebtResponse undoVoidDebt(finance.v1.Finance.UndoVoidDebtRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUndoVoidDebtMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * RecordDebtPayment records a payment (principal + interest + fee). Needs idempotency_key. Permission: finance:ledger:write.
     * </pre>
     */
    public finance.v1.Finance.RecordDebtPaymentResponse recordDebtPayment(finance.v1.Finance.RecordDebtPaymentRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getRecordDebtPaymentMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * VoidDebtPayment voids a payment (idempotent by state). Permission: finance:ledger:write.
     * </pre>
     */
    public finance.v1.Finance.VoidDebtPaymentResponse voidDebtPayment(finance.v1.Finance.VoidDebtPaymentRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getVoidDebtPaymentMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * UndoVoidDebtPayment reposts a voided payment within the undo grace period. Permission: finance:ledger:write.
     * </pre>
     */
    public finance.v1.Finance.UndoVoidDebtPaymentResponse undoVoidDebtPayment(finance.v1.Finance.UndoVoidDebtPaymentRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUndoVoidDebtPaymentMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * AdjustDebt adjusts the outstanding principal with a required reason, no cash movement. Needs idempotency_key. Permission: finance:ledger:write.
     * </pre>
     */
    public finance.v1.Finance.AdjustDebtResponse adjustDebt(finance.v1.Finance.AdjustDebtRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getAdjustDebtMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * ConvertDebtToLoan turns a debt into a loan paid monthly; its earlier payments stay as history. Needs expected_version and idempotency_key. Permission: finance:ledger:write.
     * </pre>
     */
    public finance.v1.Finance.ConvertDebtToLoanResponse convertDebtToLoan(finance.v1.Finance.ConvertDebtToLoanRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getConvertDebtToLoanMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * RemoveDebtLoan drops the loan terms of a debt and its generated schedule; every payment is kept. Needs expected_version. Permission: finance:ledger:write.
     * </pre>
     */
    public finance.v1.Finance.RemoveDebtLoanResponse removeDebtLoan(finance.v1.Finance.RemoveDebtLoanRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getRemoveDebtLoanMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * SetDebtRate adds (or changes the one of the same day) a rate change of a loan; the periods not paid yet are recomputed. Permission: finance:ledger:write.
     * </pre>
     */
    public finance.v1.Finance.SetDebtRateResponse setDebtRate(finance.v1.Finance.SetDebtRateRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getSetDebtRateMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * DeleteDebtRate removes a rate change of a loan; the periods not paid yet are recomputed. Permission: finance:ledger:write.
     * </pre>
     */
    public finance.v1.Finance.DeleteDebtRateResponse deleteDebtRate(finance.v1.Finance.DeleteDebtRateRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDeleteDebtRateMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * PreviewDebtSchedule computes the schedule of loan terms without saving anything. Permission: finance:ledger:read.
     * </pre>
     */
    public finance.v1.Finance.PreviewDebtScheduleResponse previewDebtSchedule(finance.v1.Finance.PreviewDebtScheduleRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getPreviewDebtScheduleMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * CreateSavingsGoal creates a savings goal. A goal is not an account: it holds allocations of money that sits in real accounts. Needs idempotency_key. Permission: finance:ledger:write.
     * </pre>
     */
    public finance.v1.Finance.CreateSavingsGoalResponse createSavingsGoal(finance.v1.Finance.CreateSavingsGoalRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCreateSavingsGoalMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * UpdateSavingsGoal changes the name, note, target, target date, monthly amount or reminder day. Needs expected_version. Permission: finance:ledger:write.
     * </pre>
     */
    public finance.v1.Finance.UpdateSavingsGoalResponse updateSavingsGoal(finance.v1.Finance.UpdateSavingsGoalRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUpdateSavingsGoalMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * SetSavingsGoalAccess sets the visibility and the grants of a goal. Needs expected_version. Permission: finance:ledger:write.
     * </pre>
     */
    public finance.v1.Finance.SetSavingsGoalAccessResponse setSavingsGoalAccess(finance.v1.Finance.SetSavingsGoalAccessRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getSetSavingsGoalAccessMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * ArchiveSavingsGoal archives a goal without allocation (idempotent by state). Permission: finance:ledger:write.
     * </pre>
     */
    public finance.v1.Finance.ArchiveSavingsGoalResponse archiveSavingsGoal(finance.v1.Finance.ArchiveSavingsGoalRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getArchiveSavingsGoalMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * RestoreSavingsGoal restores an archived goal (idempotent by state). Permission: finance:ledger:write.
     * </pre>
     */
    public finance.v1.Finance.RestoreSavingsGoalResponse restoreSavingsGoal(finance.v1.Finance.RestoreSavingsGoalRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getRestoreSavingsGoalMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * AddSavingsContribution allocates money of an account to a goal; it moves no money and posts no ledger entry. Needs idempotency_key. Permission: finance:ledger:write.
     * </pre>
     */
    public finance.v1.Finance.AddSavingsContributionResponse addSavingsContribution(finance.v1.Finance.AddSavingsContributionRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getAddSavingsContributionMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * WithdrawSavings releases money allocated on an account back to it; it moves no money. Needs idempotency_key. Permission: finance:ledger:write.
     * </pre>
     */
    public finance.v1.Finance.WithdrawSavingsResponse withdrawSavings(finance.v1.Finance.WithdrawSavingsRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getWithdrawSavingsMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * UseSavings links an expense, a transfer or a debt payment that exists to a goal: the goal gives that much of its money to it. It moves no money and posts no ledger entry. Needs idempotency_key. Permission: finance:ledger:write.
     * </pre>
     */
    public finance.v1.Finance.UseSavingsResponse useSavings(finance.v1.Finance.UseSavingsRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUseSavingsMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * MarkSavingsGoalUsed confirms the goal did its job; release_unused gives back what it still holds. Needs idempotency_key. Permission: finance:ledger:write.
     * </pre>
     */
    public finance.v1.Finance.MarkSavingsGoalUsedResponse markSavingsGoalUsed(finance.v1.Finance.MarkSavingsGoalUsedRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getMarkSavingsGoalUsedMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * ReopenSavingsGoal takes a goal back from used (idempotent by state). Permission: finance:ledger:write.
     * </pre>
     */
    public finance.v1.Finance.ReopenSavingsGoalResponse reopenSavingsGoal(finance.v1.Finance.ReopenSavingsGoalRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getReopenSavingsGoalMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * ListInstallmentPlans lists the installment plans of the cards the caller can see (by account / status) with the card's installment breakdown. Permission: finance:ledger:read.
     * </pre>
     */
    public finance.v1.Finance.ListInstallmentPlansResponse listInstallmentPlans(finance.v1.Finance.ListInstallmentPlansRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListInstallmentPlansMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * GetInstallmentPlan returns one plan with its periods, allocations and settlement. Permission: finance:ledger:read.
     * </pre>
     */
    public finance.v1.Finance.GetInstallmentPlanResponse getInstallmentPlan(finance.v1.Finance.GetInstallmentPlanRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetInstallmentPlanMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * ListLinkableTransfers lists the posted transfers into the card of a plan with what of each is allocated. Permission: finance:ledger:read.
     * </pre>
     */
    public finance.v1.Finance.ListLinkableTransfersResponse listLinkableTransfers(finance.v1.Finance.ListLinkableTransfersRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListLinkableTransfersMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * PreviewInstallmentSettlement reads what an early settlement would close; it suggests no amount. Permission: finance:ledger:read.
     * </pre>
     */
    public finance.v1.Finance.PreviewInstallmentSettlementResponse previewInstallmentSettlement(finance.v1.Finance.PreviewInstallmentSettlementRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getPreviewInstallmentSettlementMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * CreateInstallmentPlan creates a plan and its whole schedule (metadata: it posts no entry itself). Needs idempotency_key. Permission: finance:ledger:write.
     * </pre>
     */
    public finance.v1.Finance.CreateInstallmentPlanResponse createInstallmentPlan(finance.v1.Finance.CreateInstallmentPlanRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCreateInstallmentPlanMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * UpdateInstallmentPlan changes the name and the note. Needs expected_version. Permission: finance:ledger:write.
     * </pre>
     */
    public finance.v1.Finance.UpdateInstallmentPlanResponse updateInstallmentPlan(finance.v1.Finance.UpdateInstallmentPlanRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUpdateInstallmentPlanMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * CancelInstallmentPlan cancels a plan: its open periods are cancelled, nothing is deleted or reversed. Permission: finance:ledger:write.
     * </pre>
     */
    public finance.v1.Finance.CancelInstallmentPlanResponse cancelInstallmentPlan(finance.v1.Finance.CancelInstallmentPlanRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCancelInstallmentPlanMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * MarkInstallmentCharged marks that the bank/merchant charged a period (bank conversion, full upfront). Permission: finance:ledger:write.
     * </pre>
     */
    public finance.v1.Finance.MarkInstallmentChargedResponse markInstallmentCharged(finance.v1.Finance.MarkInstallmentChargedRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getMarkInstallmentChargedMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * RecordInstallmentCharge records a real merchant charge of a monthly_charges period: it posts one expense. Needs idempotency_key. Permission: finance:ledger:write.
     * </pre>
     */
    public finance.v1.Finance.RecordInstallmentChargeResponse recordInstallmentCharge(finance.v1.Finance.RecordInstallmentChargeRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getRecordInstallmentChargeMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * UndoInstallmentCharge voids the expense of a charge through the plan and returns the period to planned. Permission: finance:ledger:write.
     * </pre>
     */
    public finance.v1.Finance.UndoInstallmentChargeResponse undoInstallmentCharge(finance.v1.Finance.UndoInstallmentChargeRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUndoInstallmentChargeMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * RecordInstallmentPayment allocates (part of) a transfer bank -&gt; card to periods; the transfer is created or linked. Needs idempotency_key. Permission: finance:ledger:write.
     * </pre>
     */
    public finance.v1.Finance.RecordInstallmentPaymentResponse recordInstallmentPayment(finance.v1.Finance.RecordInstallmentPaymentRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getRecordInstallmentPaymentMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * UndoInstallmentPayment voids one allocation; the transfer stays as an ordinary repayment. Permission: finance:ledger:write.
     * </pre>
     */
    public finance.v1.Finance.UndoInstallmentPaymentResponse undoInstallmentPayment(finance.v1.Finance.UndoInstallmentPaymentRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUndoInstallmentPaymentMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * WaiveInstallment forgives the remaining part of a period. Permission: finance:ledger:write.
     * </pre>
     */
    public finance.v1.Finance.WaiveInstallmentResponse waiveInstallment(finance.v1.Finance.WaiveInstallmentRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getWaiveInstallmentMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * SettleInstallmentPlan settles a plan early; every amount is explicit. Needs idempotency_key. Permission: finance:ledger:write.
     * </pre>
     */
    public finance.v1.Finance.SettleInstallmentPlanResponse settleInstallmentPlan(finance.v1.Finance.SettleInstallmentPlanRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getSettleInstallmentPlanMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * UndoInstallmentSettlement reverses a settlement within the undo grace period. Permission: finance:ledger:write.
     * </pre>
     */
    public finance.v1.Finance.UndoInstallmentSettlementResponse undoInstallmentSettlement(finance.v1.Finance.UndoInstallmentSettlementRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUndoInstallmentSettlementMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * UpdateSettings changes the settings of the workspace. Permission: finance:settings:write.
     * </pre>
     */
    public finance.v1.Finance.UpdateSettingsResponse updateSettings(finance.v1.Finance.UpdateSettingsRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUpdateSettingsMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * SetInterestTerms sets the interest terms of a savings account from effective_from (half-open [effective_from, next
     * change)): it closes the row in force at that date and inserts the new one; past rows never change. A term deposit's
     * rate is fixed for its term and refused here unless its contract is floating. Needs idempotency_key. Permission: finance:ledger:write.
     * </pre>
     */
    public finance.v1.Finance.SetInterestTermsResponse setInterestTerms(finance.v1.Finance.SetInterestTermsRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getSetInterestTermsMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * ListInterestTerms lists the rate history of an account, oldest first, including rows scheduled for the future. Permission: finance:ledger:read.
     * </pre>
     */
    public finance.v1.Finance.ListInterestTermsResponse listInterestTerms(finance.v1.Finance.ListInterestTermsRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListInterestTermsMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * CancelScheduledInterestTerms removes a row that has not taken effect yet and reopens the row before it. Permission: finance:ledger:write.
     * </pre>
     */
    public finance.v1.Finance.CancelScheduledInterestTermsResponse cancelScheduledInterestTerms(finance.v1.Finance.CancelScheduledInterestTermsRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCancelScheduledInterestTermsMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * RecordInterestPayment records interest a bank really paid for a period: an income on the interest_received category
     * plus the link to the savings account or contract it belongs to. One receipt per period. Needs idempotency_key. Permission: finance:ledger:write.
     * </pre>
     */
    public finance.v1.Finance.RecordInterestPaymentResponse recordInterestPayment(finance.v1.Finance.RecordInterestPaymentRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getRecordInterestPaymentMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * GetInterestProjection estimates the interest of one account with the monthly rows. An estimate, never posted. Permission: finance:ledger:read.
     * </pre>
     */
    public finance.v1.Finance.GetInterestProjectionResponse getInterestProjection(finance.v1.Finance.GetInterestProjectionRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetInterestProjectionMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * GetInterestProjections is the batch form for lists: the summary of many accounts in a constant number of queries. Permission: finance:ledger:read.
     * </pre>
     */
    public finance.v1.Finance.GetInterestProjectionsResponse getInterestProjections(finance.v1.Finance.GetInterestProjectionsRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetInterestProjectionsMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * OpenTermDeposit creates the term-deposit account, its contract and the funding transfer from another account in one
     * atomic write. The start date is today. Needs idempotency_key. Permission: finance:ledger:write.
     * </pre>
     */
    public finance.v1.Finance.OpenTermDepositResponse openTermDeposit(finance.v1.Finance.OpenTermDepositRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getOpenTermDepositMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * GetDepositContract returns the contract of a term-deposit account (or by contract id) with its renewal chain, events and open proposal. Permission: finance:ledger:read.
     * </pre>
     */
    public finance.v1.Finance.GetDepositContractResponse getDepositContract(finance.v1.Finance.GetDepositContractRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetDepositContractMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * ListDepositContracts lists the contracts of the accounts the caller can view. Permission: finance:ledger:read.
     * </pre>
     */
    public finance.v1.Finance.ListDepositContractsResponse listDepositContracts(finance.v1.Finance.ListDepositContractsRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListDepositContractsMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * CorrectDepositTerms fixes a data-entry mistake of a contract while nothing depends on it yet. Needs expected_version. Permission: finance:ledger:write.
     * </pre>
     */
    public finance.v1.Finance.CorrectDepositTermsResponse correctDepositTerms(finance.v1.Finance.CorrectDepositTermsRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCorrectDepositTermsMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * SetDepositAutoRenew turns the renewal at maturity on or off. Needs expected_version. Permission: finance:ledger:write.
     * </pre>
     */
    public finance.v1.Finance.SetDepositAutoRenewResponse setDepositAutoRenew(finance.v1.Finance.SetDepositAutoRenewRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getSetDepositAutoRenewMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * SettleDepositMaturity settles a matured contract: pays it out or renews it into a new account and contract, in one
     * atomic write. Needs idempotency_key and expected_version. Permission: finance:ledger:write.
     * </pre>
     */
    public finance.v1.Finance.SettleDepositMaturityResponse settleDepositMaturity(finance.v1.Finance.SettleDepositMaturityRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getSettleDepositMaturityMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * EarlyWithdrawTermDeposit withdraws a whole deposit before its maturity date from bank-confirmed amounts. Needs idempotency_key and expected_version. Permission: finance:ledger:write.
     * </pre>
     */
    public finance.v1.Finance.EarlyWithdrawTermDepositResponse earlyWithdrawTermDeposit(finance.v1.Finance.EarlyWithdrawTermDepositRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getEarlyWithdrawTermDepositMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * CancelDepositContract cancels a contract that was entered by mistake and reverses its entries. Needs idempotency_key and expected_version. Permission: finance:ledger:write.
     * </pre>
     */
    public finance.v1.Finance.CancelDepositContractResponse cancelDepositContract(finance.v1.Finance.CancelDepositContractRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCancelDepositContractMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * ListRenewalProposals lists the maturities that wait for an action. Permission: finance:ledger:read.
     * </pre>
     */
    public finance.v1.Finance.ListRenewalProposalsResponse listRenewalProposals(finance.v1.Finance.ListRenewalProposalsRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListRenewalProposalsMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * DismissRenewalProposal closes a proposal without settling: the contract stays matured. Idempotent by state. Permission: finance:ledger:write.
     * </pre>
     */
    public finance.v1.Finance.DismissRenewalProposalResponse dismissRenewalProposal(finance.v1.Finance.DismissRenewalProposalRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDismissRenewalProposalMethod(), getCallOptions(), request);
    }
  }

  /**
   * A stub to allow clients to do ListenableFuture-style rpc calls to service FinanceService.
   * <pre>
   * FinanceService keeps the money of a workspace (personal or family): accounts, categories, transactions,
   * transfers, budgets, debts and the reports on them. Every request names a workspace_id; the service checks the
   * membership with the workspace service and then the access of the caller to each account. Amounts are int64 minor
   * units of the currency of their account (the gateway sends int64 as a string); amounts of different currencies are
   * never added. Balances are never stored: they come from immutable ledger entries.
   * Safety contract of the writes: every create carries a required idempotency_key (a UUID); every update carries a
   * required expected_version (ABORTED when stale); void, delete, archive and restore are idempotent by state; undo is
   * accepted only inside the server-side grace period.
   * </pre>
   */
  public static final class FinanceServiceFutureStub
      extends io.grpc.stub.AbstractFutureStub<FinanceServiceFutureStub> {
    private FinanceServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected FinanceServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new FinanceServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * ListAccounts lists the accounts the caller can access, balances computed from the ledger. Permission: finance:ledger:read.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<finance.v1.Finance.ListAccountsResponse> listAccounts(
        finance.v1.Finance.ListAccountsRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListAccountsMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * GetAccount returns one account with its balance, opening balance and what the caller may do on it. Permission: finance:ledger:read.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<finance.v1.Finance.GetAccountResponse> getAccount(
        finance.v1.Finance.GetAccountRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetAccountMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * GetAccountSummary returns the income, expense, net, transfers and adjustments of an account in a month (transfers are never income or expense). Permission: finance:ledger:read.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<finance.v1.Finance.GetAccountSummaryResponse> getAccountSummary(
        finance.v1.Finance.GetAccountSummaryRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetAccountSummaryMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * ListAccountEntries lists the ledger history of one account, newest first. Permission: finance:ledger:read.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<finance.v1.Finance.ListAccountEntriesResponse> listAccountEntries(
        finance.v1.Finance.ListAccountEntriesRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListAccountEntriesMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * ListAccountAccess lists who may use a private or restricted account (its owner and managers only). Permission: finance:ledger:read.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<finance.v1.Finance.ListAccountAccessResponse> listAccountAccess(
        finance.v1.Finance.ListAccountAccessRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListAccountAccessMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * ListCategories lists the categories, archived ones on request. Permission: finance:ledger:read.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<finance.v1.Finance.ListCategoriesResponse> listCategories(
        finance.v1.Finance.ListCategoriesRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListCategoriesMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * ListSystemCategories lists the system categories every workspace shares. Permission: finance:system:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<finance.v1.Finance.ListSystemCategoriesResponse> listSystemCategories(
        finance.v1.Finance.ListSystemCategoriesRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListSystemCategoriesMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * PutSystemCategory creates a system category (version 0) or changes one by its key. A protected one keeps its
     * kind. Permission: finance:system:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<finance.v1.Finance.PutSystemCategoryResponse> putSystemCategory(
        finance.v1.Finance.PutSystemCategoryRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getPutSystemCategoryMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * ArchiveSystemCategory retires a system category (not a protected one). Idempotent by state. Permission:
     * finance:system:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<finance.v1.Finance.ArchiveSystemCategoryResponse> archiveSystemCategory(
        finance.v1.Finance.ArchiveSystemCategoryRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getArchiveSystemCategoryMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * RestoreSystemCategory brings a retired system category back. Idempotent by state. Permission: finance:system:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<finance.v1.Finance.RestoreSystemCategoryResponse> restoreSystemCategory(
        finance.v1.Finance.RestoreSystemCategoryRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getRestoreSystemCategoryMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * ListTransactions lists transactions of the accounts the caller can access, filtered, newest first. Permission: finance:ledger:read.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<finance.v1.Finance.ListTransactionsResponse> listTransactions(
        finance.v1.Finance.ListTransactionsRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListTransactionsMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * GetTransaction returns one transaction with its splits. Permission: finance:ledger:read.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<finance.v1.Finance.GetTransactionResponse> getTransaction(
        finance.v1.Finance.GetTransactionRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetTransactionMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * ListRefunds lists the refunds of one purchase. Permission: finance:ledger:read.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<finance.v1.Finance.ListRefundsResponse> listRefunds(
        finance.v1.Finance.ListRefundsRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListRefundsMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * ListBudgets returns the budgets in force in a month (effective-dated rules) with spent and remaining. Permission: finance:ledger:read.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<finance.v1.Finance.ListBudgetsResponse> listBudgets(
        finance.v1.Finance.ListBudgetsRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListBudgetsMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * ListBudgetHistory lists every budget rule of the workspace or of a category with its period. Permission: finance:ledger:read.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<finance.v1.Finance.ListBudgetHistoryResponse> listBudgetHistory(
        finance.v1.Finance.ListBudgetHistoryRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListBudgetHistoryMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * ListDebts lists the debts the caller can access. Permission: finance:ledger:read.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<finance.v1.Finance.ListDebtsResponse> listDebts(
        finance.v1.Finance.ListDebtsRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListDebtsMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * GetDebt returns one debt with outstanding, paid, interest and fee totals. Permission: finance:ledger:read.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<finance.v1.Finance.GetDebtResponse> getDebt(
        finance.v1.Finance.GetDebtRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetDebtMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * ListDebtPayments lists the payments of a debt. Permission: finance:ledger:read.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<finance.v1.Finance.ListDebtPaymentsResponse> listDebtPayments(
        finance.v1.Finance.ListDebtPaymentsRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListDebtPaymentsMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * GetQuickAdd returns what the quick add needs: categories and accounts in the order of the caller's own usage. Permission: finance:ledger:read.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<finance.v1.Finance.GetQuickAddResponse> getQuickAdd(
        finance.v1.Finance.GetQuickAddRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetQuickAddMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * GetDashboard returns the balances, income, expense, budget usage and (family) the family block of a month. Permission: finance:ledger:read.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<finance.v1.Finance.GetDashboardResponse> getDashboard(
        finance.v1.Finance.GetDashboardRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetDashboardMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * GetReport returns the analysis, cash flow and trends of a range. Permission: finance:ledger:read.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<finance.v1.Finance.GetReportResponse> getReport(
        finance.v1.Finance.GetReportRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetReportMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * ListSavingsGoals lists the savings goals the caller can see, with progress, pace and whether they are underfunded. Permission: finance:ledger:read.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<finance.v1.Finance.ListSavingsGoalsResponse> listSavingsGoals(
        finance.v1.Finance.ListSavingsGoalsRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListSavingsGoalsMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * GetSavingsGoal returns one goal with its allocations per account. Permission: finance:ledger:read.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<finance.v1.Finance.GetSavingsGoalResponse> getSavingsGoal(
        finance.v1.Finance.GetSavingsGoalRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetSavingsGoalMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * ListSavingsEntries lists the contributions and withdrawals of a goal or an account, newest first. Permission: finance:ledger:read.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<finance.v1.Finance.ListSavingsEntriesResponse> listSavingsEntries(
        finance.v1.Finance.ListSavingsEntriesRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListSavingsEntriesMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * GetSavingsReport returns the savings analytics of a range: totals, net contribution per month, goals per pace, savings rate. Permission: finance:ledger:read.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<finance.v1.Finance.GetSavingsReportResponse> getSavingsReport(
        finance.v1.Finance.GetSavingsReportRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetSavingsReportMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * GetSettings returns the settings of the workspace. Permission: finance:ledger:read.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<finance.v1.Finance.GetSettingsResponse> getSettings(
        finance.v1.Finance.GetSettingsRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetSettingsMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * CreateAccount creates an account; the opening balance is posted to the ledger. Needs idempotency_key. Permission: finance:ledger:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<finance.v1.Finance.CreateAccountResponse> createAccount(
        finance.v1.Finance.CreateAccountRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCreateAccountMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * UpdateAccount changes the name or limit of an account (never the opening balance). Needs expected_version. Permission: finance:ledger:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<finance.v1.Finance.UpdateAccountResponse> updateAccount(
        finance.v1.Finance.UpdateAccountRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUpdateAccountMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * AdjustAccountBalance posts an adjustment so the balance equals the real balance, with a required reason. Needs idempotency_key. Permission: finance:ledger:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<finance.v1.Finance.AdjustAccountBalanceResponse> adjustAccountBalance(
        finance.v1.Finance.AdjustAccountBalanceRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getAdjustAccountBalanceMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * SetAccountAccess sets the visibility, include-in-overview and grants of an account. Permission: finance:ledger:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<finance.v1.Finance.SetAccountAccessResponse> setAccountAccess(
        finance.v1.Finance.SetAccountAccessRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getSetAccountAccessMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * ArchiveAccount archives an account with a zero balance (idempotent by state). Permission: finance:ledger:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<finance.v1.Finance.ArchiveAccountResponse> archiveAccount(
        finance.v1.Finance.ArchiveAccountRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getArchiveAccountMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * RestoreAccount restores an archived account (idempotent by state). Permission: finance:ledger:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<finance.v1.Finance.RestoreAccountResponse> restoreAccount(
        finance.v1.Finance.RestoreAccountRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getRestoreAccountMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * DeleteAccount deletes an account that never had an entry. Permission: finance:ledger:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<finance.v1.Finance.DeleteAccountResponse> deleteAccount(
        finance.v1.Finance.DeleteAccountRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getDeleteAccountMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * CreateCategory creates a category. Permission: finance:ledger:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<finance.v1.Finance.CreateCategoryResponse> createCategory(
        finance.v1.Finance.CreateCategoryRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCreateCategoryMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * UpdateCategory changes the name, icon or colour of a category. Needs expected_version. Permission: finance:ledger:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<finance.v1.Finance.UpdateCategoryResponse> updateCategory(
        finance.v1.Finance.UpdateCategoryRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUpdateCategoryMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * ArchiveCategory archives a category and ends its budget rule from the current month (idempotent by state). Permission: finance:ledger:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<finance.v1.Finance.ArchiveCategoryResponse> archiveCategory(
        finance.v1.Finance.ArchiveCategoryRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getArchiveCategoryMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * RestoreCategory restores an archived category (idempotent by state). Permission: finance:ledger:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<finance.v1.Finance.RestoreCategoryResponse> restoreCategory(
        finance.v1.Finance.RestoreCategoryRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getRestoreCategoryMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * DeleteCategory deletes a category that was never used. Permission: finance:ledger:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<finance.v1.Finance.DeleteCategoryResponse> deleteCategory(
        finance.v1.Finance.DeleteCategoryRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getDeleteCategoryMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * ReassignCategory merges the splits of a category into another of the same kind. Permission: finance:ledger:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<finance.v1.Finance.ReassignCategoryResponse> reassignCategory(
        finance.v1.Finance.ReassignCategoryRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getReassignCategoryMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * PreviewAccountMove reads what moving accounts to another workspace would do: the group that moves together, the
     * blockers, the counts and the category plan. Writes nothing. Permission: finance:ledger:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<finance.v1.Finance.PreviewAccountMoveResponse> previewAccountMove(
        finance.v1.Finance.PreviewAccountMoveRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getPreviewAccountMoveMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * MoveAccounts moves accounts, with their whole history and the accounts linked to them, to another workspace of the
     * caller. Needs idempotency_key. Permission: finance:ledger:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<finance.v1.Finance.MoveAccountsResponse> moveAccounts(
        finance.v1.Finance.MoveAccountsRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getMoveAccountsMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * CreateTransaction records an income or expense with splits. Needs idempotency_key. Permission: finance:ledger:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<finance.v1.Finance.CreateTransactionResponse> createTransaction(
        finance.v1.Finance.CreateTransactionRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCreateTransactionMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * UpdateTransaction changes a transaction; a money-affecting change posts reversals and new entries. Needs expected_version. Permission: finance:ledger:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<finance.v1.Finance.UpdateTransactionResponse> updateTransaction(
        finance.v1.Finance.UpdateTransactionRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUpdateTransactionMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * ListTransactionEvents lists what happened to the transactions that have a source (created, voided, restored), in
     * id order after after_id. Internal (no gateway route): the service role finance_event_reader of the services that
     * keep a record of those transactions. Permission: finance:event:read.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<finance.v1.Finance.ListTransactionEventsResponse> listTransactionEvents(
        finance.v1.Finance.ListTransactionEventsRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListTransactionEventsMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * ListTransactionsBySource returns the current state of the transactions of the given sources, for reconciliation.
     * Internal, same permission as ListTransactionEvents.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<finance.v1.Finance.ListTransactionsBySourceResponse> listTransactionsBySource(
        finance.v1.Finance.ListTransactionsBySourceRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListTransactionsBySourceMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * ResetWorkspaceData deletes everything a personal workspace holds (accounts, transactions, debts, budgets, ...) and
     * recreates its settings; the system categories stay. Internal (no gateway route): called by the workspace service.
     * Idempotent. Permission: finance:workspace:reset.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<finance.v1.Finance.ResetWorkspaceDataResponse> resetWorkspaceData(
        finance.v1.Finance.ResetWorkspaceDataRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getResetWorkspaceDataMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * DeleteTransaction voids a transaction (idempotent by state). Permission: finance:ledger:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<finance.v1.Finance.DeleteTransactionResponse> deleteTransaction(
        finance.v1.Finance.DeleteTransactionRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getDeleteTransactionMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * UndoDeleteTransaction reposts a voided transaction within the undo grace period. Permission: finance:ledger:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<finance.v1.Finance.UndoDeleteTransactionResponse> undoDeleteTransaction(
        finance.v1.Finance.UndoDeleteTransactionRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUndoDeleteTransactionMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * CompleteTransaction posts a planned transaction (idempotent by state). Needs idempotency_key and expected_version. Permission: finance:ledger:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<finance.v1.Finance.CompleteTransactionResponse> completeTransaction(
        finance.v1.Finance.CompleteTransactionRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCompleteTransactionMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * CreateRefund records a refund linked to an expense. Needs idempotency_key. Permission: finance:ledger:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<finance.v1.Finance.CreateRefundResponse> createRefund(
        finance.v1.Finance.CreateRefundRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCreateRefundMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * CreateTransfer moves money between two accounts, with an optional fee. Needs idempotency_key. Permission: finance:ledger:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<finance.v1.Finance.CreateTransferResponse> createTransfer(
        finance.v1.Finance.CreateTransferRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCreateTransferMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * UpdateTransfer changes a transfer. Needs expected_version. Permission: finance:ledger:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<finance.v1.Finance.UpdateTransferResponse> updateTransfer(
        finance.v1.Finance.UpdateTransferRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUpdateTransferMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * DeleteTransfer voids a transfer (idempotent by state). Permission: finance:ledger:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<finance.v1.Finance.DeleteTransferResponse> deleteTransfer(
        finance.v1.Finance.DeleteTransferRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getDeleteTransferMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * UndoDeleteTransfer reposts a voided transfer within the undo grace period. Permission: finance:ledger:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<finance.v1.Finance.UndoDeleteTransferResponse> undoDeleteTransfer(
        finance.v1.Finance.UndoDeleteTransferRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUndoDeleteTransferMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * SetWorkspaceBudget sets the workspace budget from a month on (a new effective-dated rule). Permission: finance:ledger:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<finance.v1.Finance.SetWorkspaceBudgetResponse> setWorkspaceBudget(
        finance.v1.Finance.SetWorkspaceBudgetRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getSetWorkspaceBudgetMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * SetCategoryBudget sets a category budget from a month on (a new effective-dated rule). Permission: finance:ledger:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<finance.v1.Finance.SetCategoryBudgetResponse> setCategoryBudget(
        finance.v1.Finance.SetCategoryBudgetRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getSetCategoryBudgetMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * ClearBudget ends a budget rule from a month on. Permission: finance:ledger:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<finance.v1.Finance.ClearBudgetResponse> clearBudget(
        finance.v1.Finance.ClearBudgetRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getClearBudgetMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * CreateDebt opens a lend or borrow debt and posts its ledger entry. Needs idempotency_key. Permission: finance:ledger:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<finance.v1.Finance.CreateDebtResponse> createDebt(
        finance.v1.Finance.CreateDebtRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCreateDebtMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * UpdateDebt changes the counterparty, due date or note. Needs expected_version. Permission: finance:ledger:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<finance.v1.Finance.UpdateDebtResponse> updateDebt(
        finance.v1.Finance.UpdateDebtRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUpdateDebtMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * VoidDebt voids a debt without payments (idempotent by state). Permission: finance:ledger:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<finance.v1.Finance.VoidDebtResponse> voidDebt(
        finance.v1.Finance.VoidDebtRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getVoidDebtMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * UndoVoidDebt reopens a voided debt within the undo grace period. Permission: finance:ledger:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<finance.v1.Finance.UndoVoidDebtResponse> undoVoidDebt(
        finance.v1.Finance.UndoVoidDebtRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUndoVoidDebtMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * RecordDebtPayment records a payment (principal + interest + fee). Needs idempotency_key. Permission: finance:ledger:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<finance.v1.Finance.RecordDebtPaymentResponse> recordDebtPayment(
        finance.v1.Finance.RecordDebtPaymentRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getRecordDebtPaymentMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * VoidDebtPayment voids a payment (idempotent by state). Permission: finance:ledger:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<finance.v1.Finance.VoidDebtPaymentResponse> voidDebtPayment(
        finance.v1.Finance.VoidDebtPaymentRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getVoidDebtPaymentMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * UndoVoidDebtPayment reposts a voided payment within the undo grace period. Permission: finance:ledger:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<finance.v1.Finance.UndoVoidDebtPaymentResponse> undoVoidDebtPayment(
        finance.v1.Finance.UndoVoidDebtPaymentRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUndoVoidDebtPaymentMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * AdjustDebt adjusts the outstanding principal with a required reason, no cash movement. Needs idempotency_key. Permission: finance:ledger:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<finance.v1.Finance.AdjustDebtResponse> adjustDebt(
        finance.v1.Finance.AdjustDebtRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getAdjustDebtMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * ConvertDebtToLoan turns a debt into a loan paid monthly; its earlier payments stay as history. Needs expected_version and idempotency_key. Permission: finance:ledger:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<finance.v1.Finance.ConvertDebtToLoanResponse> convertDebtToLoan(
        finance.v1.Finance.ConvertDebtToLoanRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getConvertDebtToLoanMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * RemoveDebtLoan drops the loan terms of a debt and its generated schedule; every payment is kept. Needs expected_version. Permission: finance:ledger:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<finance.v1.Finance.RemoveDebtLoanResponse> removeDebtLoan(
        finance.v1.Finance.RemoveDebtLoanRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getRemoveDebtLoanMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * SetDebtRate adds (or changes the one of the same day) a rate change of a loan; the periods not paid yet are recomputed. Permission: finance:ledger:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<finance.v1.Finance.SetDebtRateResponse> setDebtRate(
        finance.v1.Finance.SetDebtRateRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getSetDebtRateMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * DeleteDebtRate removes a rate change of a loan; the periods not paid yet are recomputed. Permission: finance:ledger:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<finance.v1.Finance.DeleteDebtRateResponse> deleteDebtRate(
        finance.v1.Finance.DeleteDebtRateRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getDeleteDebtRateMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * PreviewDebtSchedule computes the schedule of loan terms without saving anything. Permission: finance:ledger:read.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<finance.v1.Finance.PreviewDebtScheduleResponse> previewDebtSchedule(
        finance.v1.Finance.PreviewDebtScheduleRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getPreviewDebtScheduleMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * CreateSavingsGoal creates a savings goal. A goal is not an account: it holds allocations of money that sits in real accounts. Needs idempotency_key. Permission: finance:ledger:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<finance.v1.Finance.CreateSavingsGoalResponse> createSavingsGoal(
        finance.v1.Finance.CreateSavingsGoalRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCreateSavingsGoalMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * UpdateSavingsGoal changes the name, note, target, target date, monthly amount or reminder day. Needs expected_version. Permission: finance:ledger:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<finance.v1.Finance.UpdateSavingsGoalResponse> updateSavingsGoal(
        finance.v1.Finance.UpdateSavingsGoalRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUpdateSavingsGoalMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * SetSavingsGoalAccess sets the visibility and the grants of a goal. Needs expected_version. Permission: finance:ledger:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<finance.v1.Finance.SetSavingsGoalAccessResponse> setSavingsGoalAccess(
        finance.v1.Finance.SetSavingsGoalAccessRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getSetSavingsGoalAccessMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * ArchiveSavingsGoal archives a goal without allocation (idempotent by state). Permission: finance:ledger:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<finance.v1.Finance.ArchiveSavingsGoalResponse> archiveSavingsGoal(
        finance.v1.Finance.ArchiveSavingsGoalRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getArchiveSavingsGoalMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * RestoreSavingsGoal restores an archived goal (idempotent by state). Permission: finance:ledger:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<finance.v1.Finance.RestoreSavingsGoalResponse> restoreSavingsGoal(
        finance.v1.Finance.RestoreSavingsGoalRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getRestoreSavingsGoalMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * AddSavingsContribution allocates money of an account to a goal; it moves no money and posts no ledger entry. Needs idempotency_key. Permission: finance:ledger:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<finance.v1.Finance.AddSavingsContributionResponse> addSavingsContribution(
        finance.v1.Finance.AddSavingsContributionRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getAddSavingsContributionMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * WithdrawSavings releases money allocated on an account back to it; it moves no money. Needs idempotency_key. Permission: finance:ledger:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<finance.v1.Finance.WithdrawSavingsResponse> withdrawSavings(
        finance.v1.Finance.WithdrawSavingsRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getWithdrawSavingsMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * UseSavings links an expense, a transfer or a debt payment that exists to a goal: the goal gives that much of its money to it. It moves no money and posts no ledger entry. Needs idempotency_key. Permission: finance:ledger:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<finance.v1.Finance.UseSavingsResponse> useSavings(
        finance.v1.Finance.UseSavingsRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUseSavingsMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * MarkSavingsGoalUsed confirms the goal did its job; release_unused gives back what it still holds. Needs idempotency_key. Permission: finance:ledger:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<finance.v1.Finance.MarkSavingsGoalUsedResponse> markSavingsGoalUsed(
        finance.v1.Finance.MarkSavingsGoalUsedRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getMarkSavingsGoalUsedMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * ReopenSavingsGoal takes a goal back from used (idempotent by state). Permission: finance:ledger:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<finance.v1.Finance.ReopenSavingsGoalResponse> reopenSavingsGoal(
        finance.v1.Finance.ReopenSavingsGoalRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getReopenSavingsGoalMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * ListInstallmentPlans lists the installment plans of the cards the caller can see (by account / status) with the card's installment breakdown. Permission: finance:ledger:read.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<finance.v1.Finance.ListInstallmentPlansResponse> listInstallmentPlans(
        finance.v1.Finance.ListInstallmentPlansRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListInstallmentPlansMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * GetInstallmentPlan returns one plan with its periods, allocations and settlement. Permission: finance:ledger:read.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<finance.v1.Finance.GetInstallmentPlanResponse> getInstallmentPlan(
        finance.v1.Finance.GetInstallmentPlanRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetInstallmentPlanMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * ListLinkableTransfers lists the posted transfers into the card of a plan with what of each is allocated. Permission: finance:ledger:read.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<finance.v1.Finance.ListLinkableTransfersResponse> listLinkableTransfers(
        finance.v1.Finance.ListLinkableTransfersRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListLinkableTransfersMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * PreviewInstallmentSettlement reads what an early settlement would close; it suggests no amount. Permission: finance:ledger:read.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<finance.v1.Finance.PreviewInstallmentSettlementResponse> previewInstallmentSettlement(
        finance.v1.Finance.PreviewInstallmentSettlementRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getPreviewInstallmentSettlementMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * CreateInstallmentPlan creates a plan and its whole schedule (metadata: it posts no entry itself). Needs idempotency_key. Permission: finance:ledger:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<finance.v1.Finance.CreateInstallmentPlanResponse> createInstallmentPlan(
        finance.v1.Finance.CreateInstallmentPlanRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCreateInstallmentPlanMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * UpdateInstallmentPlan changes the name and the note. Needs expected_version. Permission: finance:ledger:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<finance.v1.Finance.UpdateInstallmentPlanResponse> updateInstallmentPlan(
        finance.v1.Finance.UpdateInstallmentPlanRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUpdateInstallmentPlanMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * CancelInstallmentPlan cancels a plan: its open periods are cancelled, nothing is deleted or reversed. Permission: finance:ledger:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<finance.v1.Finance.CancelInstallmentPlanResponse> cancelInstallmentPlan(
        finance.v1.Finance.CancelInstallmentPlanRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCancelInstallmentPlanMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * MarkInstallmentCharged marks that the bank/merchant charged a period (bank conversion, full upfront). Permission: finance:ledger:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<finance.v1.Finance.MarkInstallmentChargedResponse> markInstallmentCharged(
        finance.v1.Finance.MarkInstallmentChargedRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getMarkInstallmentChargedMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * RecordInstallmentCharge records a real merchant charge of a monthly_charges period: it posts one expense. Needs idempotency_key. Permission: finance:ledger:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<finance.v1.Finance.RecordInstallmentChargeResponse> recordInstallmentCharge(
        finance.v1.Finance.RecordInstallmentChargeRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getRecordInstallmentChargeMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * UndoInstallmentCharge voids the expense of a charge through the plan and returns the period to planned. Permission: finance:ledger:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<finance.v1.Finance.UndoInstallmentChargeResponse> undoInstallmentCharge(
        finance.v1.Finance.UndoInstallmentChargeRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUndoInstallmentChargeMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * RecordInstallmentPayment allocates (part of) a transfer bank -&gt; card to periods; the transfer is created or linked. Needs idempotency_key. Permission: finance:ledger:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<finance.v1.Finance.RecordInstallmentPaymentResponse> recordInstallmentPayment(
        finance.v1.Finance.RecordInstallmentPaymentRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getRecordInstallmentPaymentMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * UndoInstallmentPayment voids one allocation; the transfer stays as an ordinary repayment. Permission: finance:ledger:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<finance.v1.Finance.UndoInstallmentPaymentResponse> undoInstallmentPayment(
        finance.v1.Finance.UndoInstallmentPaymentRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUndoInstallmentPaymentMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * WaiveInstallment forgives the remaining part of a period. Permission: finance:ledger:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<finance.v1.Finance.WaiveInstallmentResponse> waiveInstallment(
        finance.v1.Finance.WaiveInstallmentRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getWaiveInstallmentMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * SettleInstallmentPlan settles a plan early; every amount is explicit. Needs idempotency_key. Permission: finance:ledger:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<finance.v1.Finance.SettleInstallmentPlanResponse> settleInstallmentPlan(
        finance.v1.Finance.SettleInstallmentPlanRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getSettleInstallmentPlanMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * UndoInstallmentSettlement reverses a settlement within the undo grace period. Permission: finance:ledger:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<finance.v1.Finance.UndoInstallmentSettlementResponse> undoInstallmentSettlement(
        finance.v1.Finance.UndoInstallmentSettlementRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUndoInstallmentSettlementMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * UpdateSettings changes the settings of the workspace. Permission: finance:settings:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<finance.v1.Finance.UpdateSettingsResponse> updateSettings(
        finance.v1.Finance.UpdateSettingsRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUpdateSettingsMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * SetInterestTerms sets the interest terms of a savings account from effective_from (half-open [effective_from, next
     * change)): it closes the row in force at that date and inserts the new one; past rows never change. A term deposit's
     * rate is fixed for its term and refused here unless its contract is floating. Needs idempotency_key. Permission: finance:ledger:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<finance.v1.Finance.SetInterestTermsResponse> setInterestTerms(
        finance.v1.Finance.SetInterestTermsRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getSetInterestTermsMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * ListInterestTerms lists the rate history of an account, oldest first, including rows scheduled for the future. Permission: finance:ledger:read.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<finance.v1.Finance.ListInterestTermsResponse> listInterestTerms(
        finance.v1.Finance.ListInterestTermsRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListInterestTermsMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * CancelScheduledInterestTerms removes a row that has not taken effect yet and reopens the row before it. Permission: finance:ledger:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<finance.v1.Finance.CancelScheduledInterestTermsResponse> cancelScheduledInterestTerms(
        finance.v1.Finance.CancelScheduledInterestTermsRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCancelScheduledInterestTermsMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * RecordInterestPayment records interest a bank really paid for a period: an income on the interest_received category
     * plus the link to the savings account or contract it belongs to. One receipt per period. Needs idempotency_key. Permission: finance:ledger:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<finance.v1.Finance.RecordInterestPaymentResponse> recordInterestPayment(
        finance.v1.Finance.RecordInterestPaymentRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getRecordInterestPaymentMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * GetInterestProjection estimates the interest of one account with the monthly rows. An estimate, never posted. Permission: finance:ledger:read.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<finance.v1.Finance.GetInterestProjectionResponse> getInterestProjection(
        finance.v1.Finance.GetInterestProjectionRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetInterestProjectionMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * GetInterestProjections is the batch form for lists: the summary of many accounts in a constant number of queries. Permission: finance:ledger:read.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<finance.v1.Finance.GetInterestProjectionsResponse> getInterestProjections(
        finance.v1.Finance.GetInterestProjectionsRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetInterestProjectionsMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * OpenTermDeposit creates the term-deposit account, its contract and the funding transfer from another account in one
     * atomic write. The start date is today. Needs idempotency_key. Permission: finance:ledger:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<finance.v1.Finance.OpenTermDepositResponse> openTermDeposit(
        finance.v1.Finance.OpenTermDepositRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getOpenTermDepositMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * GetDepositContract returns the contract of a term-deposit account (or by contract id) with its renewal chain, events and open proposal. Permission: finance:ledger:read.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<finance.v1.Finance.GetDepositContractResponse> getDepositContract(
        finance.v1.Finance.GetDepositContractRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetDepositContractMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * ListDepositContracts lists the contracts of the accounts the caller can view. Permission: finance:ledger:read.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<finance.v1.Finance.ListDepositContractsResponse> listDepositContracts(
        finance.v1.Finance.ListDepositContractsRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListDepositContractsMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * CorrectDepositTerms fixes a data-entry mistake of a contract while nothing depends on it yet. Needs expected_version. Permission: finance:ledger:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<finance.v1.Finance.CorrectDepositTermsResponse> correctDepositTerms(
        finance.v1.Finance.CorrectDepositTermsRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCorrectDepositTermsMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * SetDepositAutoRenew turns the renewal at maturity on or off. Needs expected_version. Permission: finance:ledger:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<finance.v1.Finance.SetDepositAutoRenewResponse> setDepositAutoRenew(
        finance.v1.Finance.SetDepositAutoRenewRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getSetDepositAutoRenewMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * SettleDepositMaturity settles a matured contract: pays it out or renews it into a new account and contract, in one
     * atomic write. Needs idempotency_key and expected_version. Permission: finance:ledger:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<finance.v1.Finance.SettleDepositMaturityResponse> settleDepositMaturity(
        finance.v1.Finance.SettleDepositMaturityRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getSettleDepositMaturityMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * EarlyWithdrawTermDeposit withdraws a whole deposit before its maturity date from bank-confirmed amounts. Needs idempotency_key and expected_version. Permission: finance:ledger:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<finance.v1.Finance.EarlyWithdrawTermDepositResponse> earlyWithdrawTermDeposit(
        finance.v1.Finance.EarlyWithdrawTermDepositRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getEarlyWithdrawTermDepositMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * CancelDepositContract cancels a contract that was entered by mistake and reverses its entries. Needs idempotency_key and expected_version. Permission: finance:ledger:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<finance.v1.Finance.CancelDepositContractResponse> cancelDepositContract(
        finance.v1.Finance.CancelDepositContractRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCancelDepositContractMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * ListRenewalProposals lists the maturities that wait for an action. Permission: finance:ledger:read.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<finance.v1.Finance.ListRenewalProposalsResponse> listRenewalProposals(
        finance.v1.Finance.ListRenewalProposalsRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListRenewalProposalsMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * DismissRenewalProposal closes a proposal without settling: the contract stays matured. Idempotent by state. Permission: finance:ledger:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<finance.v1.Finance.DismissRenewalProposalResponse> dismissRenewalProposal(
        finance.v1.Finance.DismissRenewalProposalRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getDismissRenewalProposalMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_LIST_ACCOUNTS = 0;
  private static final int METHODID_GET_ACCOUNT = 1;
  private static final int METHODID_GET_ACCOUNT_SUMMARY = 2;
  private static final int METHODID_LIST_ACCOUNT_ENTRIES = 3;
  private static final int METHODID_LIST_ACCOUNT_ACCESS = 4;
  private static final int METHODID_LIST_CATEGORIES = 5;
  private static final int METHODID_LIST_SYSTEM_CATEGORIES = 6;
  private static final int METHODID_PUT_SYSTEM_CATEGORY = 7;
  private static final int METHODID_ARCHIVE_SYSTEM_CATEGORY = 8;
  private static final int METHODID_RESTORE_SYSTEM_CATEGORY = 9;
  private static final int METHODID_LIST_TRANSACTIONS = 10;
  private static final int METHODID_GET_TRANSACTION = 11;
  private static final int METHODID_LIST_REFUNDS = 12;
  private static final int METHODID_LIST_BUDGETS = 13;
  private static final int METHODID_LIST_BUDGET_HISTORY = 14;
  private static final int METHODID_LIST_DEBTS = 15;
  private static final int METHODID_GET_DEBT = 16;
  private static final int METHODID_LIST_DEBT_PAYMENTS = 17;
  private static final int METHODID_GET_QUICK_ADD = 18;
  private static final int METHODID_GET_DASHBOARD = 19;
  private static final int METHODID_GET_REPORT = 20;
  private static final int METHODID_LIST_SAVINGS_GOALS = 21;
  private static final int METHODID_GET_SAVINGS_GOAL = 22;
  private static final int METHODID_LIST_SAVINGS_ENTRIES = 23;
  private static final int METHODID_GET_SAVINGS_REPORT = 24;
  private static final int METHODID_STREAM_EVENTS = 25;
  private static final int METHODID_GET_SETTINGS = 26;
  private static final int METHODID_CREATE_ACCOUNT = 27;
  private static final int METHODID_UPDATE_ACCOUNT = 28;
  private static final int METHODID_ADJUST_ACCOUNT_BALANCE = 29;
  private static final int METHODID_SET_ACCOUNT_ACCESS = 30;
  private static final int METHODID_ARCHIVE_ACCOUNT = 31;
  private static final int METHODID_RESTORE_ACCOUNT = 32;
  private static final int METHODID_DELETE_ACCOUNT = 33;
  private static final int METHODID_CREATE_CATEGORY = 34;
  private static final int METHODID_UPDATE_CATEGORY = 35;
  private static final int METHODID_ARCHIVE_CATEGORY = 36;
  private static final int METHODID_RESTORE_CATEGORY = 37;
  private static final int METHODID_DELETE_CATEGORY = 38;
  private static final int METHODID_REASSIGN_CATEGORY = 39;
  private static final int METHODID_PREVIEW_ACCOUNT_MOVE = 40;
  private static final int METHODID_MOVE_ACCOUNTS = 41;
  private static final int METHODID_CREATE_TRANSACTION = 42;
  private static final int METHODID_UPDATE_TRANSACTION = 43;
  private static final int METHODID_LIST_TRANSACTION_EVENTS = 44;
  private static final int METHODID_LIST_TRANSACTIONS_BY_SOURCE = 45;
  private static final int METHODID_RESET_WORKSPACE_DATA = 46;
  private static final int METHODID_DELETE_TRANSACTION = 47;
  private static final int METHODID_UNDO_DELETE_TRANSACTION = 48;
  private static final int METHODID_COMPLETE_TRANSACTION = 49;
  private static final int METHODID_CREATE_REFUND = 50;
  private static final int METHODID_CREATE_TRANSFER = 51;
  private static final int METHODID_UPDATE_TRANSFER = 52;
  private static final int METHODID_DELETE_TRANSFER = 53;
  private static final int METHODID_UNDO_DELETE_TRANSFER = 54;
  private static final int METHODID_SET_WORKSPACE_BUDGET = 55;
  private static final int METHODID_SET_CATEGORY_BUDGET = 56;
  private static final int METHODID_CLEAR_BUDGET = 57;
  private static final int METHODID_CREATE_DEBT = 58;
  private static final int METHODID_UPDATE_DEBT = 59;
  private static final int METHODID_VOID_DEBT = 60;
  private static final int METHODID_UNDO_VOID_DEBT = 61;
  private static final int METHODID_RECORD_DEBT_PAYMENT = 62;
  private static final int METHODID_VOID_DEBT_PAYMENT = 63;
  private static final int METHODID_UNDO_VOID_DEBT_PAYMENT = 64;
  private static final int METHODID_ADJUST_DEBT = 65;
  private static final int METHODID_CONVERT_DEBT_TO_LOAN = 66;
  private static final int METHODID_REMOVE_DEBT_LOAN = 67;
  private static final int METHODID_SET_DEBT_RATE = 68;
  private static final int METHODID_DELETE_DEBT_RATE = 69;
  private static final int METHODID_PREVIEW_DEBT_SCHEDULE = 70;
  private static final int METHODID_CREATE_SAVINGS_GOAL = 71;
  private static final int METHODID_UPDATE_SAVINGS_GOAL = 72;
  private static final int METHODID_SET_SAVINGS_GOAL_ACCESS = 73;
  private static final int METHODID_ARCHIVE_SAVINGS_GOAL = 74;
  private static final int METHODID_RESTORE_SAVINGS_GOAL = 75;
  private static final int METHODID_ADD_SAVINGS_CONTRIBUTION = 76;
  private static final int METHODID_WITHDRAW_SAVINGS = 77;
  private static final int METHODID_USE_SAVINGS = 78;
  private static final int METHODID_MARK_SAVINGS_GOAL_USED = 79;
  private static final int METHODID_REOPEN_SAVINGS_GOAL = 80;
  private static final int METHODID_LIST_INSTALLMENT_PLANS = 81;
  private static final int METHODID_GET_INSTALLMENT_PLAN = 82;
  private static final int METHODID_LIST_LINKABLE_TRANSFERS = 83;
  private static final int METHODID_PREVIEW_INSTALLMENT_SETTLEMENT = 84;
  private static final int METHODID_CREATE_INSTALLMENT_PLAN = 85;
  private static final int METHODID_UPDATE_INSTALLMENT_PLAN = 86;
  private static final int METHODID_CANCEL_INSTALLMENT_PLAN = 87;
  private static final int METHODID_MARK_INSTALLMENT_CHARGED = 88;
  private static final int METHODID_RECORD_INSTALLMENT_CHARGE = 89;
  private static final int METHODID_UNDO_INSTALLMENT_CHARGE = 90;
  private static final int METHODID_RECORD_INSTALLMENT_PAYMENT = 91;
  private static final int METHODID_UNDO_INSTALLMENT_PAYMENT = 92;
  private static final int METHODID_WAIVE_INSTALLMENT = 93;
  private static final int METHODID_SETTLE_INSTALLMENT_PLAN = 94;
  private static final int METHODID_UNDO_INSTALLMENT_SETTLEMENT = 95;
  private static final int METHODID_UPDATE_SETTINGS = 96;
  private static final int METHODID_SET_INTEREST_TERMS = 97;
  private static final int METHODID_LIST_INTEREST_TERMS = 98;
  private static final int METHODID_CANCEL_SCHEDULED_INTEREST_TERMS = 99;
  private static final int METHODID_RECORD_INTEREST_PAYMENT = 100;
  private static final int METHODID_GET_INTEREST_PROJECTION = 101;
  private static final int METHODID_GET_INTEREST_PROJECTIONS = 102;
  private static final int METHODID_OPEN_TERM_DEPOSIT = 103;
  private static final int METHODID_GET_DEPOSIT_CONTRACT = 104;
  private static final int METHODID_LIST_DEPOSIT_CONTRACTS = 105;
  private static final int METHODID_CORRECT_DEPOSIT_TERMS = 106;
  private static final int METHODID_SET_DEPOSIT_AUTO_RENEW = 107;
  private static final int METHODID_SETTLE_DEPOSIT_MATURITY = 108;
  private static final int METHODID_EARLY_WITHDRAW_TERM_DEPOSIT = 109;
  private static final int METHODID_CANCEL_DEPOSIT_CONTRACT = 110;
  private static final int METHODID_LIST_RENEWAL_PROPOSALS = 111;
  private static final int METHODID_DISMISS_RENEWAL_PROPOSAL = 112;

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
        case METHODID_LIST_ACCOUNTS:
          serviceImpl.listAccounts((finance.v1.Finance.ListAccountsRequest) request,
              (io.grpc.stub.StreamObserver<finance.v1.Finance.ListAccountsResponse>) responseObserver);
          break;
        case METHODID_GET_ACCOUNT:
          serviceImpl.getAccount((finance.v1.Finance.GetAccountRequest) request,
              (io.grpc.stub.StreamObserver<finance.v1.Finance.GetAccountResponse>) responseObserver);
          break;
        case METHODID_GET_ACCOUNT_SUMMARY:
          serviceImpl.getAccountSummary((finance.v1.Finance.GetAccountSummaryRequest) request,
              (io.grpc.stub.StreamObserver<finance.v1.Finance.GetAccountSummaryResponse>) responseObserver);
          break;
        case METHODID_LIST_ACCOUNT_ENTRIES:
          serviceImpl.listAccountEntries((finance.v1.Finance.ListAccountEntriesRequest) request,
              (io.grpc.stub.StreamObserver<finance.v1.Finance.ListAccountEntriesResponse>) responseObserver);
          break;
        case METHODID_LIST_ACCOUNT_ACCESS:
          serviceImpl.listAccountAccess((finance.v1.Finance.ListAccountAccessRequest) request,
              (io.grpc.stub.StreamObserver<finance.v1.Finance.ListAccountAccessResponse>) responseObserver);
          break;
        case METHODID_LIST_CATEGORIES:
          serviceImpl.listCategories((finance.v1.Finance.ListCategoriesRequest) request,
              (io.grpc.stub.StreamObserver<finance.v1.Finance.ListCategoriesResponse>) responseObserver);
          break;
        case METHODID_LIST_SYSTEM_CATEGORIES:
          serviceImpl.listSystemCategories((finance.v1.Finance.ListSystemCategoriesRequest) request,
              (io.grpc.stub.StreamObserver<finance.v1.Finance.ListSystemCategoriesResponse>) responseObserver);
          break;
        case METHODID_PUT_SYSTEM_CATEGORY:
          serviceImpl.putSystemCategory((finance.v1.Finance.PutSystemCategoryRequest) request,
              (io.grpc.stub.StreamObserver<finance.v1.Finance.PutSystemCategoryResponse>) responseObserver);
          break;
        case METHODID_ARCHIVE_SYSTEM_CATEGORY:
          serviceImpl.archiveSystemCategory((finance.v1.Finance.ArchiveSystemCategoryRequest) request,
              (io.grpc.stub.StreamObserver<finance.v1.Finance.ArchiveSystemCategoryResponse>) responseObserver);
          break;
        case METHODID_RESTORE_SYSTEM_CATEGORY:
          serviceImpl.restoreSystemCategory((finance.v1.Finance.RestoreSystemCategoryRequest) request,
              (io.grpc.stub.StreamObserver<finance.v1.Finance.RestoreSystemCategoryResponse>) responseObserver);
          break;
        case METHODID_LIST_TRANSACTIONS:
          serviceImpl.listTransactions((finance.v1.Finance.ListTransactionsRequest) request,
              (io.grpc.stub.StreamObserver<finance.v1.Finance.ListTransactionsResponse>) responseObserver);
          break;
        case METHODID_GET_TRANSACTION:
          serviceImpl.getTransaction((finance.v1.Finance.GetTransactionRequest) request,
              (io.grpc.stub.StreamObserver<finance.v1.Finance.GetTransactionResponse>) responseObserver);
          break;
        case METHODID_LIST_REFUNDS:
          serviceImpl.listRefunds((finance.v1.Finance.ListRefundsRequest) request,
              (io.grpc.stub.StreamObserver<finance.v1.Finance.ListRefundsResponse>) responseObserver);
          break;
        case METHODID_LIST_BUDGETS:
          serviceImpl.listBudgets((finance.v1.Finance.ListBudgetsRequest) request,
              (io.grpc.stub.StreamObserver<finance.v1.Finance.ListBudgetsResponse>) responseObserver);
          break;
        case METHODID_LIST_BUDGET_HISTORY:
          serviceImpl.listBudgetHistory((finance.v1.Finance.ListBudgetHistoryRequest) request,
              (io.grpc.stub.StreamObserver<finance.v1.Finance.ListBudgetHistoryResponse>) responseObserver);
          break;
        case METHODID_LIST_DEBTS:
          serviceImpl.listDebts((finance.v1.Finance.ListDebtsRequest) request,
              (io.grpc.stub.StreamObserver<finance.v1.Finance.ListDebtsResponse>) responseObserver);
          break;
        case METHODID_GET_DEBT:
          serviceImpl.getDebt((finance.v1.Finance.GetDebtRequest) request,
              (io.grpc.stub.StreamObserver<finance.v1.Finance.GetDebtResponse>) responseObserver);
          break;
        case METHODID_LIST_DEBT_PAYMENTS:
          serviceImpl.listDebtPayments((finance.v1.Finance.ListDebtPaymentsRequest) request,
              (io.grpc.stub.StreamObserver<finance.v1.Finance.ListDebtPaymentsResponse>) responseObserver);
          break;
        case METHODID_GET_QUICK_ADD:
          serviceImpl.getQuickAdd((finance.v1.Finance.GetQuickAddRequest) request,
              (io.grpc.stub.StreamObserver<finance.v1.Finance.GetQuickAddResponse>) responseObserver);
          break;
        case METHODID_GET_DASHBOARD:
          serviceImpl.getDashboard((finance.v1.Finance.GetDashboardRequest) request,
              (io.grpc.stub.StreamObserver<finance.v1.Finance.GetDashboardResponse>) responseObserver);
          break;
        case METHODID_GET_REPORT:
          serviceImpl.getReport((finance.v1.Finance.GetReportRequest) request,
              (io.grpc.stub.StreamObserver<finance.v1.Finance.GetReportResponse>) responseObserver);
          break;
        case METHODID_LIST_SAVINGS_GOALS:
          serviceImpl.listSavingsGoals((finance.v1.Finance.ListSavingsGoalsRequest) request,
              (io.grpc.stub.StreamObserver<finance.v1.Finance.ListSavingsGoalsResponse>) responseObserver);
          break;
        case METHODID_GET_SAVINGS_GOAL:
          serviceImpl.getSavingsGoal((finance.v1.Finance.GetSavingsGoalRequest) request,
              (io.grpc.stub.StreamObserver<finance.v1.Finance.GetSavingsGoalResponse>) responseObserver);
          break;
        case METHODID_LIST_SAVINGS_ENTRIES:
          serviceImpl.listSavingsEntries((finance.v1.Finance.ListSavingsEntriesRequest) request,
              (io.grpc.stub.StreamObserver<finance.v1.Finance.ListSavingsEntriesResponse>) responseObserver);
          break;
        case METHODID_GET_SAVINGS_REPORT:
          serviceImpl.getSavingsReport((finance.v1.Finance.GetSavingsReportRequest) request,
              (io.grpc.stub.StreamObserver<finance.v1.Finance.GetSavingsReportResponse>) responseObserver);
          break;
        case METHODID_STREAM_EVENTS:
          serviceImpl.streamEvents((finance.v1.Finance.StreamEventsRequest) request,
              (io.grpc.stub.StreamObserver<finance.v1.Finance.StreamEventsResponse>) responseObserver);
          break;
        case METHODID_GET_SETTINGS:
          serviceImpl.getSettings((finance.v1.Finance.GetSettingsRequest) request,
              (io.grpc.stub.StreamObserver<finance.v1.Finance.GetSettingsResponse>) responseObserver);
          break;
        case METHODID_CREATE_ACCOUNT:
          serviceImpl.createAccount((finance.v1.Finance.CreateAccountRequest) request,
              (io.grpc.stub.StreamObserver<finance.v1.Finance.CreateAccountResponse>) responseObserver);
          break;
        case METHODID_UPDATE_ACCOUNT:
          serviceImpl.updateAccount((finance.v1.Finance.UpdateAccountRequest) request,
              (io.grpc.stub.StreamObserver<finance.v1.Finance.UpdateAccountResponse>) responseObserver);
          break;
        case METHODID_ADJUST_ACCOUNT_BALANCE:
          serviceImpl.adjustAccountBalance((finance.v1.Finance.AdjustAccountBalanceRequest) request,
              (io.grpc.stub.StreamObserver<finance.v1.Finance.AdjustAccountBalanceResponse>) responseObserver);
          break;
        case METHODID_SET_ACCOUNT_ACCESS:
          serviceImpl.setAccountAccess((finance.v1.Finance.SetAccountAccessRequest) request,
              (io.grpc.stub.StreamObserver<finance.v1.Finance.SetAccountAccessResponse>) responseObserver);
          break;
        case METHODID_ARCHIVE_ACCOUNT:
          serviceImpl.archiveAccount((finance.v1.Finance.ArchiveAccountRequest) request,
              (io.grpc.stub.StreamObserver<finance.v1.Finance.ArchiveAccountResponse>) responseObserver);
          break;
        case METHODID_RESTORE_ACCOUNT:
          serviceImpl.restoreAccount((finance.v1.Finance.RestoreAccountRequest) request,
              (io.grpc.stub.StreamObserver<finance.v1.Finance.RestoreAccountResponse>) responseObserver);
          break;
        case METHODID_DELETE_ACCOUNT:
          serviceImpl.deleteAccount((finance.v1.Finance.DeleteAccountRequest) request,
              (io.grpc.stub.StreamObserver<finance.v1.Finance.DeleteAccountResponse>) responseObserver);
          break;
        case METHODID_CREATE_CATEGORY:
          serviceImpl.createCategory((finance.v1.Finance.CreateCategoryRequest) request,
              (io.grpc.stub.StreamObserver<finance.v1.Finance.CreateCategoryResponse>) responseObserver);
          break;
        case METHODID_UPDATE_CATEGORY:
          serviceImpl.updateCategory((finance.v1.Finance.UpdateCategoryRequest) request,
              (io.grpc.stub.StreamObserver<finance.v1.Finance.UpdateCategoryResponse>) responseObserver);
          break;
        case METHODID_ARCHIVE_CATEGORY:
          serviceImpl.archiveCategory((finance.v1.Finance.ArchiveCategoryRequest) request,
              (io.grpc.stub.StreamObserver<finance.v1.Finance.ArchiveCategoryResponse>) responseObserver);
          break;
        case METHODID_RESTORE_CATEGORY:
          serviceImpl.restoreCategory((finance.v1.Finance.RestoreCategoryRequest) request,
              (io.grpc.stub.StreamObserver<finance.v1.Finance.RestoreCategoryResponse>) responseObserver);
          break;
        case METHODID_DELETE_CATEGORY:
          serviceImpl.deleteCategory((finance.v1.Finance.DeleteCategoryRequest) request,
              (io.grpc.stub.StreamObserver<finance.v1.Finance.DeleteCategoryResponse>) responseObserver);
          break;
        case METHODID_REASSIGN_CATEGORY:
          serviceImpl.reassignCategory((finance.v1.Finance.ReassignCategoryRequest) request,
              (io.grpc.stub.StreamObserver<finance.v1.Finance.ReassignCategoryResponse>) responseObserver);
          break;
        case METHODID_PREVIEW_ACCOUNT_MOVE:
          serviceImpl.previewAccountMove((finance.v1.Finance.PreviewAccountMoveRequest) request,
              (io.grpc.stub.StreamObserver<finance.v1.Finance.PreviewAccountMoveResponse>) responseObserver);
          break;
        case METHODID_MOVE_ACCOUNTS:
          serviceImpl.moveAccounts((finance.v1.Finance.MoveAccountsRequest) request,
              (io.grpc.stub.StreamObserver<finance.v1.Finance.MoveAccountsResponse>) responseObserver);
          break;
        case METHODID_CREATE_TRANSACTION:
          serviceImpl.createTransaction((finance.v1.Finance.CreateTransactionRequest) request,
              (io.grpc.stub.StreamObserver<finance.v1.Finance.CreateTransactionResponse>) responseObserver);
          break;
        case METHODID_UPDATE_TRANSACTION:
          serviceImpl.updateTransaction((finance.v1.Finance.UpdateTransactionRequest) request,
              (io.grpc.stub.StreamObserver<finance.v1.Finance.UpdateTransactionResponse>) responseObserver);
          break;
        case METHODID_LIST_TRANSACTION_EVENTS:
          serviceImpl.listTransactionEvents((finance.v1.Finance.ListTransactionEventsRequest) request,
              (io.grpc.stub.StreamObserver<finance.v1.Finance.ListTransactionEventsResponse>) responseObserver);
          break;
        case METHODID_LIST_TRANSACTIONS_BY_SOURCE:
          serviceImpl.listTransactionsBySource((finance.v1.Finance.ListTransactionsBySourceRequest) request,
              (io.grpc.stub.StreamObserver<finance.v1.Finance.ListTransactionsBySourceResponse>) responseObserver);
          break;
        case METHODID_RESET_WORKSPACE_DATA:
          serviceImpl.resetWorkspaceData((finance.v1.Finance.ResetWorkspaceDataRequest) request,
              (io.grpc.stub.StreamObserver<finance.v1.Finance.ResetWorkspaceDataResponse>) responseObserver);
          break;
        case METHODID_DELETE_TRANSACTION:
          serviceImpl.deleteTransaction((finance.v1.Finance.DeleteTransactionRequest) request,
              (io.grpc.stub.StreamObserver<finance.v1.Finance.DeleteTransactionResponse>) responseObserver);
          break;
        case METHODID_UNDO_DELETE_TRANSACTION:
          serviceImpl.undoDeleteTransaction((finance.v1.Finance.UndoDeleteTransactionRequest) request,
              (io.grpc.stub.StreamObserver<finance.v1.Finance.UndoDeleteTransactionResponse>) responseObserver);
          break;
        case METHODID_COMPLETE_TRANSACTION:
          serviceImpl.completeTransaction((finance.v1.Finance.CompleteTransactionRequest) request,
              (io.grpc.stub.StreamObserver<finance.v1.Finance.CompleteTransactionResponse>) responseObserver);
          break;
        case METHODID_CREATE_REFUND:
          serviceImpl.createRefund((finance.v1.Finance.CreateRefundRequest) request,
              (io.grpc.stub.StreamObserver<finance.v1.Finance.CreateRefundResponse>) responseObserver);
          break;
        case METHODID_CREATE_TRANSFER:
          serviceImpl.createTransfer((finance.v1.Finance.CreateTransferRequest) request,
              (io.grpc.stub.StreamObserver<finance.v1.Finance.CreateTransferResponse>) responseObserver);
          break;
        case METHODID_UPDATE_TRANSFER:
          serviceImpl.updateTransfer((finance.v1.Finance.UpdateTransferRequest) request,
              (io.grpc.stub.StreamObserver<finance.v1.Finance.UpdateTransferResponse>) responseObserver);
          break;
        case METHODID_DELETE_TRANSFER:
          serviceImpl.deleteTransfer((finance.v1.Finance.DeleteTransferRequest) request,
              (io.grpc.stub.StreamObserver<finance.v1.Finance.DeleteTransferResponse>) responseObserver);
          break;
        case METHODID_UNDO_DELETE_TRANSFER:
          serviceImpl.undoDeleteTransfer((finance.v1.Finance.UndoDeleteTransferRequest) request,
              (io.grpc.stub.StreamObserver<finance.v1.Finance.UndoDeleteTransferResponse>) responseObserver);
          break;
        case METHODID_SET_WORKSPACE_BUDGET:
          serviceImpl.setWorkspaceBudget((finance.v1.Finance.SetWorkspaceBudgetRequest) request,
              (io.grpc.stub.StreamObserver<finance.v1.Finance.SetWorkspaceBudgetResponse>) responseObserver);
          break;
        case METHODID_SET_CATEGORY_BUDGET:
          serviceImpl.setCategoryBudget((finance.v1.Finance.SetCategoryBudgetRequest) request,
              (io.grpc.stub.StreamObserver<finance.v1.Finance.SetCategoryBudgetResponse>) responseObserver);
          break;
        case METHODID_CLEAR_BUDGET:
          serviceImpl.clearBudget((finance.v1.Finance.ClearBudgetRequest) request,
              (io.grpc.stub.StreamObserver<finance.v1.Finance.ClearBudgetResponse>) responseObserver);
          break;
        case METHODID_CREATE_DEBT:
          serviceImpl.createDebt((finance.v1.Finance.CreateDebtRequest) request,
              (io.grpc.stub.StreamObserver<finance.v1.Finance.CreateDebtResponse>) responseObserver);
          break;
        case METHODID_UPDATE_DEBT:
          serviceImpl.updateDebt((finance.v1.Finance.UpdateDebtRequest) request,
              (io.grpc.stub.StreamObserver<finance.v1.Finance.UpdateDebtResponse>) responseObserver);
          break;
        case METHODID_VOID_DEBT:
          serviceImpl.voidDebt((finance.v1.Finance.VoidDebtRequest) request,
              (io.grpc.stub.StreamObserver<finance.v1.Finance.VoidDebtResponse>) responseObserver);
          break;
        case METHODID_UNDO_VOID_DEBT:
          serviceImpl.undoVoidDebt((finance.v1.Finance.UndoVoidDebtRequest) request,
              (io.grpc.stub.StreamObserver<finance.v1.Finance.UndoVoidDebtResponse>) responseObserver);
          break;
        case METHODID_RECORD_DEBT_PAYMENT:
          serviceImpl.recordDebtPayment((finance.v1.Finance.RecordDebtPaymentRequest) request,
              (io.grpc.stub.StreamObserver<finance.v1.Finance.RecordDebtPaymentResponse>) responseObserver);
          break;
        case METHODID_VOID_DEBT_PAYMENT:
          serviceImpl.voidDebtPayment((finance.v1.Finance.VoidDebtPaymentRequest) request,
              (io.grpc.stub.StreamObserver<finance.v1.Finance.VoidDebtPaymentResponse>) responseObserver);
          break;
        case METHODID_UNDO_VOID_DEBT_PAYMENT:
          serviceImpl.undoVoidDebtPayment((finance.v1.Finance.UndoVoidDebtPaymentRequest) request,
              (io.grpc.stub.StreamObserver<finance.v1.Finance.UndoVoidDebtPaymentResponse>) responseObserver);
          break;
        case METHODID_ADJUST_DEBT:
          serviceImpl.adjustDebt((finance.v1.Finance.AdjustDebtRequest) request,
              (io.grpc.stub.StreamObserver<finance.v1.Finance.AdjustDebtResponse>) responseObserver);
          break;
        case METHODID_CONVERT_DEBT_TO_LOAN:
          serviceImpl.convertDebtToLoan((finance.v1.Finance.ConvertDebtToLoanRequest) request,
              (io.grpc.stub.StreamObserver<finance.v1.Finance.ConvertDebtToLoanResponse>) responseObserver);
          break;
        case METHODID_REMOVE_DEBT_LOAN:
          serviceImpl.removeDebtLoan((finance.v1.Finance.RemoveDebtLoanRequest) request,
              (io.grpc.stub.StreamObserver<finance.v1.Finance.RemoveDebtLoanResponse>) responseObserver);
          break;
        case METHODID_SET_DEBT_RATE:
          serviceImpl.setDebtRate((finance.v1.Finance.SetDebtRateRequest) request,
              (io.grpc.stub.StreamObserver<finance.v1.Finance.SetDebtRateResponse>) responseObserver);
          break;
        case METHODID_DELETE_DEBT_RATE:
          serviceImpl.deleteDebtRate((finance.v1.Finance.DeleteDebtRateRequest) request,
              (io.grpc.stub.StreamObserver<finance.v1.Finance.DeleteDebtRateResponse>) responseObserver);
          break;
        case METHODID_PREVIEW_DEBT_SCHEDULE:
          serviceImpl.previewDebtSchedule((finance.v1.Finance.PreviewDebtScheduleRequest) request,
              (io.grpc.stub.StreamObserver<finance.v1.Finance.PreviewDebtScheduleResponse>) responseObserver);
          break;
        case METHODID_CREATE_SAVINGS_GOAL:
          serviceImpl.createSavingsGoal((finance.v1.Finance.CreateSavingsGoalRequest) request,
              (io.grpc.stub.StreamObserver<finance.v1.Finance.CreateSavingsGoalResponse>) responseObserver);
          break;
        case METHODID_UPDATE_SAVINGS_GOAL:
          serviceImpl.updateSavingsGoal((finance.v1.Finance.UpdateSavingsGoalRequest) request,
              (io.grpc.stub.StreamObserver<finance.v1.Finance.UpdateSavingsGoalResponse>) responseObserver);
          break;
        case METHODID_SET_SAVINGS_GOAL_ACCESS:
          serviceImpl.setSavingsGoalAccess((finance.v1.Finance.SetSavingsGoalAccessRequest) request,
              (io.grpc.stub.StreamObserver<finance.v1.Finance.SetSavingsGoalAccessResponse>) responseObserver);
          break;
        case METHODID_ARCHIVE_SAVINGS_GOAL:
          serviceImpl.archiveSavingsGoal((finance.v1.Finance.ArchiveSavingsGoalRequest) request,
              (io.grpc.stub.StreamObserver<finance.v1.Finance.ArchiveSavingsGoalResponse>) responseObserver);
          break;
        case METHODID_RESTORE_SAVINGS_GOAL:
          serviceImpl.restoreSavingsGoal((finance.v1.Finance.RestoreSavingsGoalRequest) request,
              (io.grpc.stub.StreamObserver<finance.v1.Finance.RestoreSavingsGoalResponse>) responseObserver);
          break;
        case METHODID_ADD_SAVINGS_CONTRIBUTION:
          serviceImpl.addSavingsContribution((finance.v1.Finance.AddSavingsContributionRequest) request,
              (io.grpc.stub.StreamObserver<finance.v1.Finance.AddSavingsContributionResponse>) responseObserver);
          break;
        case METHODID_WITHDRAW_SAVINGS:
          serviceImpl.withdrawSavings((finance.v1.Finance.WithdrawSavingsRequest) request,
              (io.grpc.stub.StreamObserver<finance.v1.Finance.WithdrawSavingsResponse>) responseObserver);
          break;
        case METHODID_USE_SAVINGS:
          serviceImpl.useSavings((finance.v1.Finance.UseSavingsRequest) request,
              (io.grpc.stub.StreamObserver<finance.v1.Finance.UseSavingsResponse>) responseObserver);
          break;
        case METHODID_MARK_SAVINGS_GOAL_USED:
          serviceImpl.markSavingsGoalUsed((finance.v1.Finance.MarkSavingsGoalUsedRequest) request,
              (io.grpc.stub.StreamObserver<finance.v1.Finance.MarkSavingsGoalUsedResponse>) responseObserver);
          break;
        case METHODID_REOPEN_SAVINGS_GOAL:
          serviceImpl.reopenSavingsGoal((finance.v1.Finance.ReopenSavingsGoalRequest) request,
              (io.grpc.stub.StreamObserver<finance.v1.Finance.ReopenSavingsGoalResponse>) responseObserver);
          break;
        case METHODID_LIST_INSTALLMENT_PLANS:
          serviceImpl.listInstallmentPlans((finance.v1.Finance.ListInstallmentPlansRequest) request,
              (io.grpc.stub.StreamObserver<finance.v1.Finance.ListInstallmentPlansResponse>) responseObserver);
          break;
        case METHODID_GET_INSTALLMENT_PLAN:
          serviceImpl.getInstallmentPlan((finance.v1.Finance.GetInstallmentPlanRequest) request,
              (io.grpc.stub.StreamObserver<finance.v1.Finance.GetInstallmentPlanResponse>) responseObserver);
          break;
        case METHODID_LIST_LINKABLE_TRANSFERS:
          serviceImpl.listLinkableTransfers((finance.v1.Finance.ListLinkableTransfersRequest) request,
              (io.grpc.stub.StreamObserver<finance.v1.Finance.ListLinkableTransfersResponse>) responseObserver);
          break;
        case METHODID_PREVIEW_INSTALLMENT_SETTLEMENT:
          serviceImpl.previewInstallmentSettlement((finance.v1.Finance.PreviewInstallmentSettlementRequest) request,
              (io.grpc.stub.StreamObserver<finance.v1.Finance.PreviewInstallmentSettlementResponse>) responseObserver);
          break;
        case METHODID_CREATE_INSTALLMENT_PLAN:
          serviceImpl.createInstallmentPlan((finance.v1.Finance.CreateInstallmentPlanRequest) request,
              (io.grpc.stub.StreamObserver<finance.v1.Finance.CreateInstallmentPlanResponse>) responseObserver);
          break;
        case METHODID_UPDATE_INSTALLMENT_PLAN:
          serviceImpl.updateInstallmentPlan((finance.v1.Finance.UpdateInstallmentPlanRequest) request,
              (io.grpc.stub.StreamObserver<finance.v1.Finance.UpdateInstallmentPlanResponse>) responseObserver);
          break;
        case METHODID_CANCEL_INSTALLMENT_PLAN:
          serviceImpl.cancelInstallmentPlan((finance.v1.Finance.CancelInstallmentPlanRequest) request,
              (io.grpc.stub.StreamObserver<finance.v1.Finance.CancelInstallmentPlanResponse>) responseObserver);
          break;
        case METHODID_MARK_INSTALLMENT_CHARGED:
          serviceImpl.markInstallmentCharged((finance.v1.Finance.MarkInstallmentChargedRequest) request,
              (io.grpc.stub.StreamObserver<finance.v1.Finance.MarkInstallmentChargedResponse>) responseObserver);
          break;
        case METHODID_RECORD_INSTALLMENT_CHARGE:
          serviceImpl.recordInstallmentCharge((finance.v1.Finance.RecordInstallmentChargeRequest) request,
              (io.grpc.stub.StreamObserver<finance.v1.Finance.RecordInstallmentChargeResponse>) responseObserver);
          break;
        case METHODID_UNDO_INSTALLMENT_CHARGE:
          serviceImpl.undoInstallmentCharge((finance.v1.Finance.UndoInstallmentChargeRequest) request,
              (io.grpc.stub.StreamObserver<finance.v1.Finance.UndoInstallmentChargeResponse>) responseObserver);
          break;
        case METHODID_RECORD_INSTALLMENT_PAYMENT:
          serviceImpl.recordInstallmentPayment((finance.v1.Finance.RecordInstallmentPaymentRequest) request,
              (io.grpc.stub.StreamObserver<finance.v1.Finance.RecordInstallmentPaymentResponse>) responseObserver);
          break;
        case METHODID_UNDO_INSTALLMENT_PAYMENT:
          serviceImpl.undoInstallmentPayment((finance.v1.Finance.UndoInstallmentPaymentRequest) request,
              (io.grpc.stub.StreamObserver<finance.v1.Finance.UndoInstallmentPaymentResponse>) responseObserver);
          break;
        case METHODID_WAIVE_INSTALLMENT:
          serviceImpl.waiveInstallment((finance.v1.Finance.WaiveInstallmentRequest) request,
              (io.grpc.stub.StreamObserver<finance.v1.Finance.WaiveInstallmentResponse>) responseObserver);
          break;
        case METHODID_SETTLE_INSTALLMENT_PLAN:
          serviceImpl.settleInstallmentPlan((finance.v1.Finance.SettleInstallmentPlanRequest) request,
              (io.grpc.stub.StreamObserver<finance.v1.Finance.SettleInstallmentPlanResponse>) responseObserver);
          break;
        case METHODID_UNDO_INSTALLMENT_SETTLEMENT:
          serviceImpl.undoInstallmentSettlement((finance.v1.Finance.UndoInstallmentSettlementRequest) request,
              (io.grpc.stub.StreamObserver<finance.v1.Finance.UndoInstallmentSettlementResponse>) responseObserver);
          break;
        case METHODID_UPDATE_SETTINGS:
          serviceImpl.updateSettings((finance.v1.Finance.UpdateSettingsRequest) request,
              (io.grpc.stub.StreamObserver<finance.v1.Finance.UpdateSettingsResponse>) responseObserver);
          break;
        case METHODID_SET_INTEREST_TERMS:
          serviceImpl.setInterestTerms((finance.v1.Finance.SetInterestTermsRequest) request,
              (io.grpc.stub.StreamObserver<finance.v1.Finance.SetInterestTermsResponse>) responseObserver);
          break;
        case METHODID_LIST_INTEREST_TERMS:
          serviceImpl.listInterestTerms((finance.v1.Finance.ListInterestTermsRequest) request,
              (io.grpc.stub.StreamObserver<finance.v1.Finance.ListInterestTermsResponse>) responseObserver);
          break;
        case METHODID_CANCEL_SCHEDULED_INTEREST_TERMS:
          serviceImpl.cancelScheduledInterestTerms((finance.v1.Finance.CancelScheduledInterestTermsRequest) request,
              (io.grpc.stub.StreamObserver<finance.v1.Finance.CancelScheduledInterestTermsResponse>) responseObserver);
          break;
        case METHODID_RECORD_INTEREST_PAYMENT:
          serviceImpl.recordInterestPayment((finance.v1.Finance.RecordInterestPaymentRequest) request,
              (io.grpc.stub.StreamObserver<finance.v1.Finance.RecordInterestPaymentResponse>) responseObserver);
          break;
        case METHODID_GET_INTEREST_PROJECTION:
          serviceImpl.getInterestProjection((finance.v1.Finance.GetInterestProjectionRequest) request,
              (io.grpc.stub.StreamObserver<finance.v1.Finance.GetInterestProjectionResponse>) responseObserver);
          break;
        case METHODID_GET_INTEREST_PROJECTIONS:
          serviceImpl.getInterestProjections((finance.v1.Finance.GetInterestProjectionsRequest) request,
              (io.grpc.stub.StreamObserver<finance.v1.Finance.GetInterestProjectionsResponse>) responseObserver);
          break;
        case METHODID_OPEN_TERM_DEPOSIT:
          serviceImpl.openTermDeposit((finance.v1.Finance.OpenTermDepositRequest) request,
              (io.grpc.stub.StreamObserver<finance.v1.Finance.OpenTermDepositResponse>) responseObserver);
          break;
        case METHODID_GET_DEPOSIT_CONTRACT:
          serviceImpl.getDepositContract((finance.v1.Finance.GetDepositContractRequest) request,
              (io.grpc.stub.StreamObserver<finance.v1.Finance.GetDepositContractResponse>) responseObserver);
          break;
        case METHODID_LIST_DEPOSIT_CONTRACTS:
          serviceImpl.listDepositContracts((finance.v1.Finance.ListDepositContractsRequest) request,
              (io.grpc.stub.StreamObserver<finance.v1.Finance.ListDepositContractsResponse>) responseObserver);
          break;
        case METHODID_CORRECT_DEPOSIT_TERMS:
          serviceImpl.correctDepositTerms((finance.v1.Finance.CorrectDepositTermsRequest) request,
              (io.grpc.stub.StreamObserver<finance.v1.Finance.CorrectDepositTermsResponse>) responseObserver);
          break;
        case METHODID_SET_DEPOSIT_AUTO_RENEW:
          serviceImpl.setDepositAutoRenew((finance.v1.Finance.SetDepositAutoRenewRequest) request,
              (io.grpc.stub.StreamObserver<finance.v1.Finance.SetDepositAutoRenewResponse>) responseObserver);
          break;
        case METHODID_SETTLE_DEPOSIT_MATURITY:
          serviceImpl.settleDepositMaturity((finance.v1.Finance.SettleDepositMaturityRequest) request,
              (io.grpc.stub.StreamObserver<finance.v1.Finance.SettleDepositMaturityResponse>) responseObserver);
          break;
        case METHODID_EARLY_WITHDRAW_TERM_DEPOSIT:
          serviceImpl.earlyWithdrawTermDeposit((finance.v1.Finance.EarlyWithdrawTermDepositRequest) request,
              (io.grpc.stub.StreamObserver<finance.v1.Finance.EarlyWithdrawTermDepositResponse>) responseObserver);
          break;
        case METHODID_CANCEL_DEPOSIT_CONTRACT:
          serviceImpl.cancelDepositContract((finance.v1.Finance.CancelDepositContractRequest) request,
              (io.grpc.stub.StreamObserver<finance.v1.Finance.CancelDepositContractResponse>) responseObserver);
          break;
        case METHODID_LIST_RENEWAL_PROPOSALS:
          serviceImpl.listRenewalProposals((finance.v1.Finance.ListRenewalProposalsRequest) request,
              (io.grpc.stub.StreamObserver<finance.v1.Finance.ListRenewalProposalsResponse>) responseObserver);
          break;
        case METHODID_DISMISS_RENEWAL_PROPOSAL:
          serviceImpl.dismissRenewalProposal((finance.v1.Finance.DismissRenewalProposalRequest) request,
              (io.grpc.stub.StreamObserver<finance.v1.Finance.DismissRenewalProposalResponse>) responseObserver);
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
          getListAccountsMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              finance.v1.Finance.ListAccountsRequest,
              finance.v1.Finance.ListAccountsResponse>(
                service, METHODID_LIST_ACCOUNTS)))
        .addMethod(
          getGetAccountMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              finance.v1.Finance.GetAccountRequest,
              finance.v1.Finance.GetAccountResponse>(
                service, METHODID_GET_ACCOUNT)))
        .addMethod(
          getGetAccountSummaryMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              finance.v1.Finance.GetAccountSummaryRequest,
              finance.v1.Finance.GetAccountSummaryResponse>(
                service, METHODID_GET_ACCOUNT_SUMMARY)))
        .addMethod(
          getListAccountEntriesMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              finance.v1.Finance.ListAccountEntriesRequest,
              finance.v1.Finance.ListAccountEntriesResponse>(
                service, METHODID_LIST_ACCOUNT_ENTRIES)))
        .addMethod(
          getListAccountAccessMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              finance.v1.Finance.ListAccountAccessRequest,
              finance.v1.Finance.ListAccountAccessResponse>(
                service, METHODID_LIST_ACCOUNT_ACCESS)))
        .addMethod(
          getListCategoriesMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              finance.v1.Finance.ListCategoriesRequest,
              finance.v1.Finance.ListCategoriesResponse>(
                service, METHODID_LIST_CATEGORIES)))
        .addMethod(
          getListSystemCategoriesMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              finance.v1.Finance.ListSystemCategoriesRequest,
              finance.v1.Finance.ListSystemCategoriesResponse>(
                service, METHODID_LIST_SYSTEM_CATEGORIES)))
        .addMethod(
          getPutSystemCategoryMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              finance.v1.Finance.PutSystemCategoryRequest,
              finance.v1.Finance.PutSystemCategoryResponse>(
                service, METHODID_PUT_SYSTEM_CATEGORY)))
        .addMethod(
          getArchiveSystemCategoryMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              finance.v1.Finance.ArchiveSystemCategoryRequest,
              finance.v1.Finance.ArchiveSystemCategoryResponse>(
                service, METHODID_ARCHIVE_SYSTEM_CATEGORY)))
        .addMethod(
          getRestoreSystemCategoryMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              finance.v1.Finance.RestoreSystemCategoryRequest,
              finance.v1.Finance.RestoreSystemCategoryResponse>(
                service, METHODID_RESTORE_SYSTEM_CATEGORY)))
        .addMethod(
          getListTransactionsMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              finance.v1.Finance.ListTransactionsRequest,
              finance.v1.Finance.ListTransactionsResponse>(
                service, METHODID_LIST_TRANSACTIONS)))
        .addMethod(
          getGetTransactionMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              finance.v1.Finance.GetTransactionRequest,
              finance.v1.Finance.GetTransactionResponse>(
                service, METHODID_GET_TRANSACTION)))
        .addMethod(
          getListRefundsMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              finance.v1.Finance.ListRefundsRequest,
              finance.v1.Finance.ListRefundsResponse>(
                service, METHODID_LIST_REFUNDS)))
        .addMethod(
          getListBudgetsMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              finance.v1.Finance.ListBudgetsRequest,
              finance.v1.Finance.ListBudgetsResponse>(
                service, METHODID_LIST_BUDGETS)))
        .addMethod(
          getListBudgetHistoryMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              finance.v1.Finance.ListBudgetHistoryRequest,
              finance.v1.Finance.ListBudgetHistoryResponse>(
                service, METHODID_LIST_BUDGET_HISTORY)))
        .addMethod(
          getListDebtsMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              finance.v1.Finance.ListDebtsRequest,
              finance.v1.Finance.ListDebtsResponse>(
                service, METHODID_LIST_DEBTS)))
        .addMethod(
          getGetDebtMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              finance.v1.Finance.GetDebtRequest,
              finance.v1.Finance.GetDebtResponse>(
                service, METHODID_GET_DEBT)))
        .addMethod(
          getListDebtPaymentsMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              finance.v1.Finance.ListDebtPaymentsRequest,
              finance.v1.Finance.ListDebtPaymentsResponse>(
                service, METHODID_LIST_DEBT_PAYMENTS)))
        .addMethod(
          getGetQuickAddMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              finance.v1.Finance.GetQuickAddRequest,
              finance.v1.Finance.GetQuickAddResponse>(
                service, METHODID_GET_QUICK_ADD)))
        .addMethod(
          getGetDashboardMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              finance.v1.Finance.GetDashboardRequest,
              finance.v1.Finance.GetDashboardResponse>(
                service, METHODID_GET_DASHBOARD)))
        .addMethod(
          getGetReportMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              finance.v1.Finance.GetReportRequest,
              finance.v1.Finance.GetReportResponse>(
                service, METHODID_GET_REPORT)))
        .addMethod(
          getListSavingsGoalsMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              finance.v1.Finance.ListSavingsGoalsRequest,
              finance.v1.Finance.ListSavingsGoalsResponse>(
                service, METHODID_LIST_SAVINGS_GOALS)))
        .addMethod(
          getGetSavingsGoalMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              finance.v1.Finance.GetSavingsGoalRequest,
              finance.v1.Finance.GetSavingsGoalResponse>(
                service, METHODID_GET_SAVINGS_GOAL)))
        .addMethod(
          getListSavingsEntriesMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              finance.v1.Finance.ListSavingsEntriesRequest,
              finance.v1.Finance.ListSavingsEntriesResponse>(
                service, METHODID_LIST_SAVINGS_ENTRIES)))
        .addMethod(
          getGetSavingsReportMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              finance.v1.Finance.GetSavingsReportRequest,
              finance.v1.Finance.GetSavingsReportResponse>(
                service, METHODID_GET_SAVINGS_REPORT)))
        .addMethod(
          getStreamEventsMethod(),
          io.grpc.stub.ServerCalls.asyncServerStreamingCall(
            new MethodHandlers<
              finance.v1.Finance.StreamEventsRequest,
              finance.v1.Finance.StreamEventsResponse>(
                service, METHODID_STREAM_EVENTS)))
        .addMethod(
          getGetSettingsMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              finance.v1.Finance.GetSettingsRequest,
              finance.v1.Finance.GetSettingsResponse>(
                service, METHODID_GET_SETTINGS)))
        .addMethod(
          getCreateAccountMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              finance.v1.Finance.CreateAccountRequest,
              finance.v1.Finance.CreateAccountResponse>(
                service, METHODID_CREATE_ACCOUNT)))
        .addMethod(
          getUpdateAccountMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              finance.v1.Finance.UpdateAccountRequest,
              finance.v1.Finance.UpdateAccountResponse>(
                service, METHODID_UPDATE_ACCOUNT)))
        .addMethod(
          getAdjustAccountBalanceMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              finance.v1.Finance.AdjustAccountBalanceRequest,
              finance.v1.Finance.AdjustAccountBalanceResponse>(
                service, METHODID_ADJUST_ACCOUNT_BALANCE)))
        .addMethod(
          getSetAccountAccessMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              finance.v1.Finance.SetAccountAccessRequest,
              finance.v1.Finance.SetAccountAccessResponse>(
                service, METHODID_SET_ACCOUNT_ACCESS)))
        .addMethod(
          getArchiveAccountMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              finance.v1.Finance.ArchiveAccountRequest,
              finance.v1.Finance.ArchiveAccountResponse>(
                service, METHODID_ARCHIVE_ACCOUNT)))
        .addMethod(
          getRestoreAccountMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              finance.v1.Finance.RestoreAccountRequest,
              finance.v1.Finance.RestoreAccountResponse>(
                service, METHODID_RESTORE_ACCOUNT)))
        .addMethod(
          getDeleteAccountMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              finance.v1.Finance.DeleteAccountRequest,
              finance.v1.Finance.DeleteAccountResponse>(
                service, METHODID_DELETE_ACCOUNT)))
        .addMethod(
          getCreateCategoryMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              finance.v1.Finance.CreateCategoryRequest,
              finance.v1.Finance.CreateCategoryResponse>(
                service, METHODID_CREATE_CATEGORY)))
        .addMethod(
          getUpdateCategoryMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              finance.v1.Finance.UpdateCategoryRequest,
              finance.v1.Finance.UpdateCategoryResponse>(
                service, METHODID_UPDATE_CATEGORY)))
        .addMethod(
          getArchiveCategoryMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              finance.v1.Finance.ArchiveCategoryRequest,
              finance.v1.Finance.ArchiveCategoryResponse>(
                service, METHODID_ARCHIVE_CATEGORY)))
        .addMethod(
          getRestoreCategoryMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              finance.v1.Finance.RestoreCategoryRequest,
              finance.v1.Finance.RestoreCategoryResponse>(
                service, METHODID_RESTORE_CATEGORY)))
        .addMethod(
          getDeleteCategoryMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              finance.v1.Finance.DeleteCategoryRequest,
              finance.v1.Finance.DeleteCategoryResponse>(
                service, METHODID_DELETE_CATEGORY)))
        .addMethod(
          getReassignCategoryMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              finance.v1.Finance.ReassignCategoryRequest,
              finance.v1.Finance.ReassignCategoryResponse>(
                service, METHODID_REASSIGN_CATEGORY)))
        .addMethod(
          getPreviewAccountMoveMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              finance.v1.Finance.PreviewAccountMoveRequest,
              finance.v1.Finance.PreviewAccountMoveResponse>(
                service, METHODID_PREVIEW_ACCOUNT_MOVE)))
        .addMethod(
          getMoveAccountsMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              finance.v1.Finance.MoveAccountsRequest,
              finance.v1.Finance.MoveAccountsResponse>(
                service, METHODID_MOVE_ACCOUNTS)))
        .addMethod(
          getCreateTransactionMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              finance.v1.Finance.CreateTransactionRequest,
              finance.v1.Finance.CreateTransactionResponse>(
                service, METHODID_CREATE_TRANSACTION)))
        .addMethod(
          getUpdateTransactionMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              finance.v1.Finance.UpdateTransactionRequest,
              finance.v1.Finance.UpdateTransactionResponse>(
                service, METHODID_UPDATE_TRANSACTION)))
        .addMethod(
          getListTransactionEventsMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              finance.v1.Finance.ListTransactionEventsRequest,
              finance.v1.Finance.ListTransactionEventsResponse>(
                service, METHODID_LIST_TRANSACTION_EVENTS)))
        .addMethod(
          getListTransactionsBySourceMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              finance.v1.Finance.ListTransactionsBySourceRequest,
              finance.v1.Finance.ListTransactionsBySourceResponse>(
                service, METHODID_LIST_TRANSACTIONS_BY_SOURCE)))
        .addMethod(
          getResetWorkspaceDataMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              finance.v1.Finance.ResetWorkspaceDataRequest,
              finance.v1.Finance.ResetWorkspaceDataResponse>(
                service, METHODID_RESET_WORKSPACE_DATA)))
        .addMethod(
          getDeleteTransactionMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              finance.v1.Finance.DeleteTransactionRequest,
              finance.v1.Finance.DeleteTransactionResponse>(
                service, METHODID_DELETE_TRANSACTION)))
        .addMethod(
          getUndoDeleteTransactionMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              finance.v1.Finance.UndoDeleteTransactionRequest,
              finance.v1.Finance.UndoDeleteTransactionResponse>(
                service, METHODID_UNDO_DELETE_TRANSACTION)))
        .addMethod(
          getCompleteTransactionMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              finance.v1.Finance.CompleteTransactionRequest,
              finance.v1.Finance.CompleteTransactionResponse>(
                service, METHODID_COMPLETE_TRANSACTION)))
        .addMethod(
          getCreateRefundMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              finance.v1.Finance.CreateRefundRequest,
              finance.v1.Finance.CreateRefundResponse>(
                service, METHODID_CREATE_REFUND)))
        .addMethod(
          getCreateTransferMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              finance.v1.Finance.CreateTransferRequest,
              finance.v1.Finance.CreateTransferResponse>(
                service, METHODID_CREATE_TRANSFER)))
        .addMethod(
          getUpdateTransferMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              finance.v1.Finance.UpdateTransferRequest,
              finance.v1.Finance.UpdateTransferResponse>(
                service, METHODID_UPDATE_TRANSFER)))
        .addMethod(
          getDeleteTransferMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              finance.v1.Finance.DeleteTransferRequest,
              finance.v1.Finance.DeleteTransferResponse>(
                service, METHODID_DELETE_TRANSFER)))
        .addMethod(
          getUndoDeleteTransferMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              finance.v1.Finance.UndoDeleteTransferRequest,
              finance.v1.Finance.UndoDeleteTransferResponse>(
                service, METHODID_UNDO_DELETE_TRANSFER)))
        .addMethod(
          getSetWorkspaceBudgetMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              finance.v1.Finance.SetWorkspaceBudgetRequest,
              finance.v1.Finance.SetWorkspaceBudgetResponse>(
                service, METHODID_SET_WORKSPACE_BUDGET)))
        .addMethod(
          getSetCategoryBudgetMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              finance.v1.Finance.SetCategoryBudgetRequest,
              finance.v1.Finance.SetCategoryBudgetResponse>(
                service, METHODID_SET_CATEGORY_BUDGET)))
        .addMethod(
          getClearBudgetMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              finance.v1.Finance.ClearBudgetRequest,
              finance.v1.Finance.ClearBudgetResponse>(
                service, METHODID_CLEAR_BUDGET)))
        .addMethod(
          getCreateDebtMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              finance.v1.Finance.CreateDebtRequest,
              finance.v1.Finance.CreateDebtResponse>(
                service, METHODID_CREATE_DEBT)))
        .addMethod(
          getUpdateDebtMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              finance.v1.Finance.UpdateDebtRequest,
              finance.v1.Finance.UpdateDebtResponse>(
                service, METHODID_UPDATE_DEBT)))
        .addMethod(
          getVoidDebtMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              finance.v1.Finance.VoidDebtRequest,
              finance.v1.Finance.VoidDebtResponse>(
                service, METHODID_VOID_DEBT)))
        .addMethod(
          getUndoVoidDebtMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              finance.v1.Finance.UndoVoidDebtRequest,
              finance.v1.Finance.UndoVoidDebtResponse>(
                service, METHODID_UNDO_VOID_DEBT)))
        .addMethod(
          getRecordDebtPaymentMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              finance.v1.Finance.RecordDebtPaymentRequest,
              finance.v1.Finance.RecordDebtPaymentResponse>(
                service, METHODID_RECORD_DEBT_PAYMENT)))
        .addMethod(
          getVoidDebtPaymentMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              finance.v1.Finance.VoidDebtPaymentRequest,
              finance.v1.Finance.VoidDebtPaymentResponse>(
                service, METHODID_VOID_DEBT_PAYMENT)))
        .addMethod(
          getUndoVoidDebtPaymentMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              finance.v1.Finance.UndoVoidDebtPaymentRequest,
              finance.v1.Finance.UndoVoidDebtPaymentResponse>(
                service, METHODID_UNDO_VOID_DEBT_PAYMENT)))
        .addMethod(
          getAdjustDebtMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              finance.v1.Finance.AdjustDebtRequest,
              finance.v1.Finance.AdjustDebtResponse>(
                service, METHODID_ADJUST_DEBT)))
        .addMethod(
          getConvertDebtToLoanMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              finance.v1.Finance.ConvertDebtToLoanRequest,
              finance.v1.Finance.ConvertDebtToLoanResponse>(
                service, METHODID_CONVERT_DEBT_TO_LOAN)))
        .addMethod(
          getRemoveDebtLoanMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              finance.v1.Finance.RemoveDebtLoanRequest,
              finance.v1.Finance.RemoveDebtLoanResponse>(
                service, METHODID_REMOVE_DEBT_LOAN)))
        .addMethod(
          getSetDebtRateMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              finance.v1.Finance.SetDebtRateRequest,
              finance.v1.Finance.SetDebtRateResponse>(
                service, METHODID_SET_DEBT_RATE)))
        .addMethod(
          getDeleteDebtRateMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              finance.v1.Finance.DeleteDebtRateRequest,
              finance.v1.Finance.DeleteDebtRateResponse>(
                service, METHODID_DELETE_DEBT_RATE)))
        .addMethod(
          getPreviewDebtScheduleMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              finance.v1.Finance.PreviewDebtScheduleRequest,
              finance.v1.Finance.PreviewDebtScheduleResponse>(
                service, METHODID_PREVIEW_DEBT_SCHEDULE)))
        .addMethod(
          getCreateSavingsGoalMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              finance.v1.Finance.CreateSavingsGoalRequest,
              finance.v1.Finance.CreateSavingsGoalResponse>(
                service, METHODID_CREATE_SAVINGS_GOAL)))
        .addMethod(
          getUpdateSavingsGoalMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              finance.v1.Finance.UpdateSavingsGoalRequest,
              finance.v1.Finance.UpdateSavingsGoalResponse>(
                service, METHODID_UPDATE_SAVINGS_GOAL)))
        .addMethod(
          getSetSavingsGoalAccessMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              finance.v1.Finance.SetSavingsGoalAccessRequest,
              finance.v1.Finance.SetSavingsGoalAccessResponse>(
                service, METHODID_SET_SAVINGS_GOAL_ACCESS)))
        .addMethod(
          getArchiveSavingsGoalMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              finance.v1.Finance.ArchiveSavingsGoalRequest,
              finance.v1.Finance.ArchiveSavingsGoalResponse>(
                service, METHODID_ARCHIVE_SAVINGS_GOAL)))
        .addMethod(
          getRestoreSavingsGoalMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              finance.v1.Finance.RestoreSavingsGoalRequest,
              finance.v1.Finance.RestoreSavingsGoalResponse>(
                service, METHODID_RESTORE_SAVINGS_GOAL)))
        .addMethod(
          getAddSavingsContributionMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              finance.v1.Finance.AddSavingsContributionRequest,
              finance.v1.Finance.AddSavingsContributionResponse>(
                service, METHODID_ADD_SAVINGS_CONTRIBUTION)))
        .addMethod(
          getWithdrawSavingsMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              finance.v1.Finance.WithdrawSavingsRequest,
              finance.v1.Finance.WithdrawSavingsResponse>(
                service, METHODID_WITHDRAW_SAVINGS)))
        .addMethod(
          getUseSavingsMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              finance.v1.Finance.UseSavingsRequest,
              finance.v1.Finance.UseSavingsResponse>(
                service, METHODID_USE_SAVINGS)))
        .addMethod(
          getMarkSavingsGoalUsedMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              finance.v1.Finance.MarkSavingsGoalUsedRequest,
              finance.v1.Finance.MarkSavingsGoalUsedResponse>(
                service, METHODID_MARK_SAVINGS_GOAL_USED)))
        .addMethod(
          getReopenSavingsGoalMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              finance.v1.Finance.ReopenSavingsGoalRequest,
              finance.v1.Finance.ReopenSavingsGoalResponse>(
                service, METHODID_REOPEN_SAVINGS_GOAL)))
        .addMethod(
          getListInstallmentPlansMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              finance.v1.Finance.ListInstallmentPlansRequest,
              finance.v1.Finance.ListInstallmentPlansResponse>(
                service, METHODID_LIST_INSTALLMENT_PLANS)))
        .addMethod(
          getGetInstallmentPlanMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              finance.v1.Finance.GetInstallmentPlanRequest,
              finance.v1.Finance.GetInstallmentPlanResponse>(
                service, METHODID_GET_INSTALLMENT_PLAN)))
        .addMethod(
          getListLinkableTransfersMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              finance.v1.Finance.ListLinkableTransfersRequest,
              finance.v1.Finance.ListLinkableTransfersResponse>(
                service, METHODID_LIST_LINKABLE_TRANSFERS)))
        .addMethod(
          getPreviewInstallmentSettlementMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              finance.v1.Finance.PreviewInstallmentSettlementRequest,
              finance.v1.Finance.PreviewInstallmentSettlementResponse>(
                service, METHODID_PREVIEW_INSTALLMENT_SETTLEMENT)))
        .addMethod(
          getCreateInstallmentPlanMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              finance.v1.Finance.CreateInstallmentPlanRequest,
              finance.v1.Finance.CreateInstallmentPlanResponse>(
                service, METHODID_CREATE_INSTALLMENT_PLAN)))
        .addMethod(
          getUpdateInstallmentPlanMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              finance.v1.Finance.UpdateInstallmentPlanRequest,
              finance.v1.Finance.UpdateInstallmentPlanResponse>(
                service, METHODID_UPDATE_INSTALLMENT_PLAN)))
        .addMethod(
          getCancelInstallmentPlanMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              finance.v1.Finance.CancelInstallmentPlanRequest,
              finance.v1.Finance.CancelInstallmentPlanResponse>(
                service, METHODID_CANCEL_INSTALLMENT_PLAN)))
        .addMethod(
          getMarkInstallmentChargedMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              finance.v1.Finance.MarkInstallmentChargedRequest,
              finance.v1.Finance.MarkInstallmentChargedResponse>(
                service, METHODID_MARK_INSTALLMENT_CHARGED)))
        .addMethod(
          getRecordInstallmentChargeMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              finance.v1.Finance.RecordInstallmentChargeRequest,
              finance.v1.Finance.RecordInstallmentChargeResponse>(
                service, METHODID_RECORD_INSTALLMENT_CHARGE)))
        .addMethod(
          getUndoInstallmentChargeMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              finance.v1.Finance.UndoInstallmentChargeRequest,
              finance.v1.Finance.UndoInstallmentChargeResponse>(
                service, METHODID_UNDO_INSTALLMENT_CHARGE)))
        .addMethod(
          getRecordInstallmentPaymentMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              finance.v1.Finance.RecordInstallmentPaymentRequest,
              finance.v1.Finance.RecordInstallmentPaymentResponse>(
                service, METHODID_RECORD_INSTALLMENT_PAYMENT)))
        .addMethod(
          getUndoInstallmentPaymentMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              finance.v1.Finance.UndoInstallmentPaymentRequest,
              finance.v1.Finance.UndoInstallmentPaymentResponse>(
                service, METHODID_UNDO_INSTALLMENT_PAYMENT)))
        .addMethod(
          getWaiveInstallmentMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              finance.v1.Finance.WaiveInstallmentRequest,
              finance.v1.Finance.WaiveInstallmentResponse>(
                service, METHODID_WAIVE_INSTALLMENT)))
        .addMethod(
          getSettleInstallmentPlanMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              finance.v1.Finance.SettleInstallmentPlanRequest,
              finance.v1.Finance.SettleInstallmentPlanResponse>(
                service, METHODID_SETTLE_INSTALLMENT_PLAN)))
        .addMethod(
          getUndoInstallmentSettlementMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              finance.v1.Finance.UndoInstallmentSettlementRequest,
              finance.v1.Finance.UndoInstallmentSettlementResponse>(
                service, METHODID_UNDO_INSTALLMENT_SETTLEMENT)))
        .addMethod(
          getUpdateSettingsMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              finance.v1.Finance.UpdateSettingsRequest,
              finance.v1.Finance.UpdateSettingsResponse>(
                service, METHODID_UPDATE_SETTINGS)))
        .addMethod(
          getSetInterestTermsMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              finance.v1.Finance.SetInterestTermsRequest,
              finance.v1.Finance.SetInterestTermsResponse>(
                service, METHODID_SET_INTEREST_TERMS)))
        .addMethod(
          getListInterestTermsMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              finance.v1.Finance.ListInterestTermsRequest,
              finance.v1.Finance.ListInterestTermsResponse>(
                service, METHODID_LIST_INTEREST_TERMS)))
        .addMethod(
          getCancelScheduledInterestTermsMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              finance.v1.Finance.CancelScheduledInterestTermsRequest,
              finance.v1.Finance.CancelScheduledInterestTermsResponse>(
                service, METHODID_CANCEL_SCHEDULED_INTEREST_TERMS)))
        .addMethod(
          getRecordInterestPaymentMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              finance.v1.Finance.RecordInterestPaymentRequest,
              finance.v1.Finance.RecordInterestPaymentResponse>(
                service, METHODID_RECORD_INTEREST_PAYMENT)))
        .addMethod(
          getGetInterestProjectionMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              finance.v1.Finance.GetInterestProjectionRequest,
              finance.v1.Finance.GetInterestProjectionResponse>(
                service, METHODID_GET_INTEREST_PROJECTION)))
        .addMethod(
          getGetInterestProjectionsMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              finance.v1.Finance.GetInterestProjectionsRequest,
              finance.v1.Finance.GetInterestProjectionsResponse>(
                service, METHODID_GET_INTEREST_PROJECTIONS)))
        .addMethod(
          getOpenTermDepositMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              finance.v1.Finance.OpenTermDepositRequest,
              finance.v1.Finance.OpenTermDepositResponse>(
                service, METHODID_OPEN_TERM_DEPOSIT)))
        .addMethod(
          getGetDepositContractMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              finance.v1.Finance.GetDepositContractRequest,
              finance.v1.Finance.GetDepositContractResponse>(
                service, METHODID_GET_DEPOSIT_CONTRACT)))
        .addMethod(
          getListDepositContractsMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              finance.v1.Finance.ListDepositContractsRequest,
              finance.v1.Finance.ListDepositContractsResponse>(
                service, METHODID_LIST_DEPOSIT_CONTRACTS)))
        .addMethod(
          getCorrectDepositTermsMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              finance.v1.Finance.CorrectDepositTermsRequest,
              finance.v1.Finance.CorrectDepositTermsResponse>(
                service, METHODID_CORRECT_DEPOSIT_TERMS)))
        .addMethod(
          getSetDepositAutoRenewMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              finance.v1.Finance.SetDepositAutoRenewRequest,
              finance.v1.Finance.SetDepositAutoRenewResponse>(
                service, METHODID_SET_DEPOSIT_AUTO_RENEW)))
        .addMethod(
          getSettleDepositMaturityMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              finance.v1.Finance.SettleDepositMaturityRequest,
              finance.v1.Finance.SettleDepositMaturityResponse>(
                service, METHODID_SETTLE_DEPOSIT_MATURITY)))
        .addMethod(
          getEarlyWithdrawTermDepositMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              finance.v1.Finance.EarlyWithdrawTermDepositRequest,
              finance.v1.Finance.EarlyWithdrawTermDepositResponse>(
                service, METHODID_EARLY_WITHDRAW_TERM_DEPOSIT)))
        .addMethod(
          getCancelDepositContractMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              finance.v1.Finance.CancelDepositContractRequest,
              finance.v1.Finance.CancelDepositContractResponse>(
                service, METHODID_CANCEL_DEPOSIT_CONTRACT)))
        .addMethod(
          getListRenewalProposalsMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              finance.v1.Finance.ListRenewalProposalsRequest,
              finance.v1.Finance.ListRenewalProposalsResponse>(
                service, METHODID_LIST_RENEWAL_PROPOSALS)))
        .addMethod(
          getDismissRenewalProposalMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              finance.v1.Finance.DismissRenewalProposalRequest,
              finance.v1.Finance.DismissRenewalProposalResponse>(
                service, METHODID_DISMISS_RENEWAL_PROPOSAL)))
        .build();
  }

  private static abstract class FinanceServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    FinanceServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return finance.v1.Finance.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("FinanceService");
    }
  }

  private static final class FinanceServiceFileDescriptorSupplier
      extends FinanceServiceBaseDescriptorSupplier {
    FinanceServiceFileDescriptorSupplier() {}
  }

  private static final class FinanceServiceMethodDescriptorSupplier
      extends FinanceServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final java.lang.String methodName;

    FinanceServiceMethodDescriptorSupplier(java.lang.String methodName) {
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
      synchronized (FinanceServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new FinanceServiceFileDescriptorSupplier())
              .addMethod(getListAccountsMethod())
              .addMethod(getGetAccountMethod())
              .addMethod(getGetAccountSummaryMethod())
              .addMethod(getListAccountEntriesMethod())
              .addMethod(getListAccountAccessMethod())
              .addMethod(getListCategoriesMethod())
              .addMethod(getListSystemCategoriesMethod())
              .addMethod(getPutSystemCategoryMethod())
              .addMethod(getArchiveSystemCategoryMethod())
              .addMethod(getRestoreSystemCategoryMethod())
              .addMethod(getListTransactionsMethod())
              .addMethod(getGetTransactionMethod())
              .addMethod(getListRefundsMethod())
              .addMethod(getListBudgetsMethod())
              .addMethod(getListBudgetHistoryMethod())
              .addMethod(getListDebtsMethod())
              .addMethod(getGetDebtMethod())
              .addMethod(getListDebtPaymentsMethod())
              .addMethod(getGetQuickAddMethod())
              .addMethod(getGetDashboardMethod())
              .addMethod(getGetReportMethod())
              .addMethod(getListSavingsGoalsMethod())
              .addMethod(getGetSavingsGoalMethod())
              .addMethod(getListSavingsEntriesMethod())
              .addMethod(getGetSavingsReportMethod())
              .addMethod(getStreamEventsMethod())
              .addMethod(getGetSettingsMethod())
              .addMethod(getCreateAccountMethod())
              .addMethod(getUpdateAccountMethod())
              .addMethod(getAdjustAccountBalanceMethod())
              .addMethod(getSetAccountAccessMethod())
              .addMethod(getArchiveAccountMethod())
              .addMethod(getRestoreAccountMethod())
              .addMethod(getDeleteAccountMethod())
              .addMethod(getCreateCategoryMethod())
              .addMethod(getUpdateCategoryMethod())
              .addMethod(getArchiveCategoryMethod())
              .addMethod(getRestoreCategoryMethod())
              .addMethod(getDeleteCategoryMethod())
              .addMethod(getReassignCategoryMethod())
              .addMethod(getPreviewAccountMoveMethod())
              .addMethod(getMoveAccountsMethod())
              .addMethod(getCreateTransactionMethod())
              .addMethod(getUpdateTransactionMethod())
              .addMethod(getListTransactionEventsMethod())
              .addMethod(getListTransactionsBySourceMethod())
              .addMethod(getResetWorkspaceDataMethod())
              .addMethod(getDeleteTransactionMethod())
              .addMethod(getUndoDeleteTransactionMethod())
              .addMethod(getCompleteTransactionMethod())
              .addMethod(getCreateRefundMethod())
              .addMethod(getCreateTransferMethod())
              .addMethod(getUpdateTransferMethod())
              .addMethod(getDeleteTransferMethod())
              .addMethod(getUndoDeleteTransferMethod())
              .addMethod(getSetWorkspaceBudgetMethod())
              .addMethod(getSetCategoryBudgetMethod())
              .addMethod(getClearBudgetMethod())
              .addMethod(getCreateDebtMethod())
              .addMethod(getUpdateDebtMethod())
              .addMethod(getVoidDebtMethod())
              .addMethod(getUndoVoidDebtMethod())
              .addMethod(getRecordDebtPaymentMethod())
              .addMethod(getVoidDebtPaymentMethod())
              .addMethod(getUndoVoidDebtPaymentMethod())
              .addMethod(getAdjustDebtMethod())
              .addMethod(getConvertDebtToLoanMethod())
              .addMethod(getRemoveDebtLoanMethod())
              .addMethod(getSetDebtRateMethod())
              .addMethod(getDeleteDebtRateMethod())
              .addMethod(getPreviewDebtScheduleMethod())
              .addMethod(getCreateSavingsGoalMethod())
              .addMethod(getUpdateSavingsGoalMethod())
              .addMethod(getSetSavingsGoalAccessMethod())
              .addMethod(getArchiveSavingsGoalMethod())
              .addMethod(getRestoreSavingsGoalMethod())
              .addMethod(getAddSavingsContributionMethod())
              .addMethod(getWithdrawSavingsMethod())
              .addMethod(getUseSavingsMethod())
              .addMethod(getMarkSavingsGoalUsedMethod())
              .addMethod(getReopenSavingsGoalMethod())
              .addMethod(getListInstallmentPlansMethod())
              .addMethod(getGetInstallmentPlanMethod())
              .addMethod(getListLinkableTransfersMethod())
              .addMethod(getPreviewInstallmentSettlementMethod())
              .addMethod(getCreateInstallmentPlanMethod())
              .addMethod(getUpdateInstallmentPlanMethod())
              .addMethod(getCancelInstallmentPlanMethod())
              .addMethod(getMarkInstallmentChargedMethod())
              .addMethod(getRecordInstallmentChargeMethod())
              .addMethod(getUndoInstallmentChargeMethod())
              .addMethod(getRecordInstallmentPaymentMethod())
              .addMethod(getUndoInstallmentPaymentMethod())
              .addMethod(getWaiveInstallmentMethod())
              .addMethod(getSettleInstallmentPlanMethod())
              .addMethod(getUndoInstallmentSettlementMethod())
              .addMethod(getUpdateSettingsMethod())
              .addMethod(getSetInterestTermsMethod())
              .addMethod(getListInterestTermsMethod())
              .addMethod(getCancelScheduledInterestTermsMethod())
              .addMethod(getRecordInterestPaymentMethod())
              .addMethod(getGetInterestProjectionMethod())
              .addMethod(getGetInterestProjectionsMethod())
              .addMethod(getOpenTermDepositMethod())
              .addMethod(getGetDepositContractMethod())
              .addMethod(getListDepositContractsMethod())
              .addMethod(getCorrectDepositTermsMethod())
              .addMethod(getSetDepositAutoRenewMethod())
              .addMethod(getSettleDepositMaturityMethod())
              .addMethod(getEarlyWithdrawTermDepositMethod())
              .addMethod(getCancelDepositContractMethod())
              .addMethod(getListRenewalProposalsMethod())
              .addMethod(getDismissRenewalProposalMethod())
              .build();
        }
      }
    }
    return result;
  }
}
