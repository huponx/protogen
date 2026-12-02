package calendar.v1;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 * <pre>
 * CalendarService keeps the days off of each country (public holidays, bridge days and the Saturdays worked to make
 * up for them) and answers which days are working days. It is shared: any app asks it, none owns it. Dates are
 * YYYY-MM-DD strings, a calendar date without a zone.
 * </pre>
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.69.1)",
    comments = "Source: calendar/v1/calendar.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class CalendarServiceGrpc {

  private CalendarServiceGrpc() {}

  public static final java.lang.String SERVICE_NAME = "calendar.v1.CalendarService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<calendar.v1.Calendar.ListCountriesRequest,
      calendar.v1.Calendar.ListCountriesResponse> getListCountriesMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListCountries",
      requestType = calendar.v1.Calendar.ListCountriesRequest.class,
      responseType = calendar.v1.Calendar.ListCountriesResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<calendar.v1.Calendar.ListCountriesRequest,
      calendar.v1.Calendar.ListCountriesResponse> getListCountriesMethod() {
    io.grpc.MethodDescriptor<calendar.v1.Calendar.ListCountriesRequest, calendar.v1.Calendar.ListCountriesResponse> getListCountriesMethod;
    if ((getListCountriesMethod = CalendarServiceGrpc.getListCountriesMethod) == null) {
      synchronized (CalendarServiceGrpc.class) {
        if ((getListCountriesMethod = CalendarServiceGrpc.getListCountriesMethod) == null) {
          CalendarServiceGrpc.getListCountriesMethod = getListCountriesMethod =
              io.grpc.MethodDescriptor.<calendar.v1.Calendar.ListCountriesRequest, calendar.v1.Calendar.ListCountriesResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListCountries"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  calendar.v1.Calendar.ListCountriesRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  calendar.v1.Calendar.ListCountriesResponse.getDefaultInstance()))
              .setSchemaDescriptor(new CalendarServiceMethodDescriptorSupplier("ListCountries"))
              .build();
        }
      }
    }
    return getListCountriesMethod;
  }

  private static volatile io.grpc.MethodDescriptor<calendar.v1.Calendar.PutCountryRequest,
      calendar.v1.Calendar.PutCountryResponse> getPutCountryMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "PutCountry",
      requestType = calendar.v1.Calendar.PutCountryRequest.class,
      responseType = calendar.v1.Calendar.PutCountryResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<calendar.v1.Calendar.PutCountryRequest,
      calendar.v1.Calendar.PutCountryResponse> getPutCountryMethod() {
    io.grpc.MethodDescriptor<calendar.v1.Calendar.PutCountryRequest, calendar.v1.Calendar.PutCountryResponse> getPutCountryMethod;
    if ((getPutCountryMethod = CalendarServiceGrpc.getPutCountryMethod) == null) {
      synchronized (CalendarServiceGrpc.class) {
        if ((getPutCountryMethod = CalendarServiceGrpc.getPutCountryMethod) == null) {
          CalendarServiceGrpc.getPutCountryMethod = getPutCountryMethod =
              io.grpc.MethodDescriptor.<calendar.v1.Calendar.PutCountryRequest, calendar.v1.Calendar.PutCountryResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "PutCountry"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  calendar.v1.Calendar.PutCountryRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  calendar.v1.Calendar.PutCountryResponse.getDefaultInstance()))
              .setSchemaDescriptor(new CalendarServiceMethodDescriptorSupplier("PutCountry"))
              .build();
        }
      }
    }
    return getPutCountryMethod;
  }

  private static volatile io.grpc.MethodDescriptor<calendar.v1.Calendar.ListDaysRequest,
      calendar.v1.Calendar.ListDaysResponse> getListDaysMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListDays",
      requestType = calendar.v1.Calendar.ListDaysRequest.class,
      responseType = calendar.v1.Calendar.ListDaysResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<calendar.v1.Calendar.ListDaysRequest,
      calendar.v1.Calendar.ListDaysResponse> getListDaysMethod() {
    io.grpc.MethodDescriptor<calendar.v1.Calendar.ListDaysRequest, calendar.v1.Calendar.ListDaysResponse> getListDaysMethod;
    if ((getListDaysMethod = CalendarServiceGrpc.getListDaysMethod) == null) {
      synchronized (CalendarServiceGrpc.class) {
        if ((getListDaysMethod = CalendarServiceGrpc.getListDaysMethod) == null) {
          CalendarServiceGrpc.getListDaysMethod = getListDaysMethod =
              io.grpc.MethodDescriptor.<calendar.v1.Calendar.ListDaysRequest, calendar.v1.Calendar.ListDaysResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListDays"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  calendar.v1.Calendar.ListDaysRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  calendar.v1.Calendar.ListDaysResponse.getDefaultInstance()))
              .setSchemaDescriptor(new CalendarServiceMethodDescriptorSupplier("ListDays"))
              .build();
        }
      }
    }
    return getListDaysMethod;
  }

  private static volatile io.grpc.MethodDescriptor<calendar.v1.Calendar.PutDayRequest,
      calendar.v1.Calendar.PutDayResponse> getPutDayMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "PutDay",
      requestType = calendar.v1.Calendar.PutDayRequest.class,
      responseType = calendar.v1.Calendar.PutDayResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<calendar.v1.Calendar.PutDayRequest,
      calendar.v1.Calendar.PutDayResponse> getPutDayMethod() {
    io.grpc.MethodDescriptor<calendar.v1.Calendar.PutDayRequest, calendar.v1.Calendar.PutDayResponse> getPutDayMethod;
    if ((getPutDayMethod = CalendarServiceGrpc.getPutDayMethod) == null) {
      synchronized (CalendarServiceGrpc.class) {
        if ((getPutDayMethod = CalendarServiceGrpc.getPutDayMethod) == null) {
          CalendarServiceGrpc.getPutDayMethod = getPutDayMethod =
              io.grpc.MethodDescriptor.<calendar.v1.Calendar.PutDayRequest, calendar.v1.Calendar.PutDayResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "PutDay"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  calendar.v1.Calendar.PutDayRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  calendar.v1.Calendar.PutDayResponse.getDefaultInstance()))
              .setSchemaDescriptor(new CalendarServiceMethodDescriptorSupplier("PutDay"))
              .build();
        }
      }
    }
    return getPutDayMethod;
  }

  private static volatile io.grpc.MethodDescriptor<calendar.v1.Calendar.DeleteDayRequest,
      calendar.v1.Calendar.DeleteDayResponse> getDeleteDayMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "DeleteDay",
      requestType = calendar.v1.Calendar.DeleteDayRequest.class,
      responseType = calendar.v1.Calendar.DeleteDayResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<calendar.v1.Calendar.DeleteDayRequest,
      calendar.v1.Calendar.DeleteDayResponse> getDeleteDayMethod() {
    io.grpc.MethodDescriptor<calendar.v1.Calendar.DeleteDayRequest, calendar.v1.Calendar.DeleteDayResponse> getDeleteDayMethod;
    if ((getDeleteDayMethod = CalendarServiceGrpc.getDeleteDayMethod) == null) {
      synchronized (CalendarServiceGrpc.class) {
        if ((getDeleteDayMethod = CalendarServiceGrpc.getDeleteDayMethod) == null) {
          CalendarServiceGrpc.getDeleteDayMethod = getDeleteDayMethod =
              io.grpc.MethodDescriptor.<calendar.v1.Calendar.DeleteDayRequest, calendar.v1.Calendar.DeleteDayResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "DeleteDay"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  calendar.v1.Calendar.DeleteDayRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  calendar.v1.Calendar.DeleteDayResponse.getDefaultInstance()))
              .setSchemaDescriptor(new CalendarServiceMethodDescriptorSupplier("DeleteDay"))
              .build();
        }
      }
    }
    return getDeleteDayMethod;
  }

  private static volatile io.grpc.MethodDescriptor<calendar.v1.Calendar.ImportDaysRequest,
      calendar.v1.Calendar.ImportDaysResponse> getImportDaysMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ImportDays",
      requestType = calendar.v1.Calendar.ImportDaysRequest.class,
      responseType = calendar.v1.Calendar.ImportDaysResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<calendar.v1.Calendar.ImportDaysRequest,
      calendar.v1.Calendar.ImportDaysResponse> getImportDaysMethod() {
    io.grpc.MethodDescriptor<calendar.v1.Calendar.ImportDaysRequest, calendar.v1.Calendar.ImportDaysResponse> getImportDaysMethod;
    if ((getImportDaysMethod = CalendarServiceGrpc.getImportDaysMethod) == null) {
      synchronized (CalendarServiceGrpc.class) {
        if ((getImportDaysMethod = CalendarServiceGrpc.getImportDaysMethod) == null) {
          CalendarServiceGrpc.getImportDaysMethod = getImportDaysMethod =
              io.grpc.MethodDescriptor.<calendar.v1.Calendar.ImportDaysRequest, calendar.v1.Calendar.ImportDaysResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ImportDays"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  calendar.v1.Calendar.ImportDaysRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  calendar.v1.Calendar.ImportDaysResponse.getDefaultInstance()))
              .setSchemaDescriptor(new CalendarServiceMethodDescriptorSupplier("ImportDays"))
              .build();
        }
      }
    }
    return getImportDaysMethod;
  }

  private static volatile io.grpc.MethodDescriptor<calendar.v1.Calendar.CopyYearRequest,
      calendar.v1.Calendar.CopyYearResponse> getCopyYearMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CopyYear",
      requestType = calendar.v1.Calendar.CopyYearRequest.class,
      responseType = calendar.v1.Calendar.CopyYearResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<calendar.v1.Calendar.CopyYearRequest,
      calendar.v1.Calendar.CopyYearResponse> getCopyYearMethod() {
    io.grpc.MethodDescriptor<calendar.v1.Calendar.CopyYearRequest, calendar.v1.Calendar.CopyYearResponse> getCopyYearMethod;
    if ((getCopyYearMethod = CalendarServiceGrpc.getCopyYearMethod) == null) {
      synchronized (CalendarServiceGrpc.class) {
        if ((getCopyYearMethod = CalendarServiceGrpc.getCopyYearMethod) == null) {
          CalendarServiceGrpc.getCopyYearMethod = getCopyYearMethod =
              io.grpc.MethodDescriptor.<calendar.v1.Calendar.CopyYearRequest, calendar.v1.Calendar.CopyYearResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CopyYear"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  calendar.v1.Calendar.CopyYearRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  calendar.v1.Calendar.CopyYearResponse.getDefaultInstance()))
              .setSchemaDescriptor(new CalendarServiceMethodDescriptorSupplier("CopyYear"))
              .build();
        }
      }
    }
    return getCopyYearMethod;
  }

  private static volatile io.grpc.MethodDescriptor<calendar.v1.Calendar.ListNonWorkingDaysRequest,
      calendar.v1.Calendar.ListNonWorkingDaysResponse> getListNonWorkingDaysMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListNonWorkingDays",
      requestType = calendar.v1.Calendar.ListNonWorkingDaysRequest.class,
      responseType = calendar.v1.Calendar.ListNonWorkingDaysResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<calendar.v1.Calendar.ListNonWorkingDaysRequest,
      calendar.v1.Calendar.ListNonWorkingDaysResponse> getListNonWorkingDaysMethod() {
    io.grpc.MethodDescriptor<calendar.v1.Calendar.ListNonWorkingDaysRequest, calendar.v1.Calendar.ListNonWorkingDaysResponse> getListNonWorkingDaysMethod;
    if ((getListNonWorkingDaysMethod = CalendarServiceGrpc.getListNonWorkingDaysMethod) == null) {
      synchronized (CalendarServiceGrpc.class) {
        if ((getListNonWorkingDaysMethod = CalendarServiceGrpc.getListNonWorkingDaysMethod) == null) {
          CalendarServiceGrpc.getListNonWorkingDaysMethod = getListNonWorkingDaysMethod =
              io.grpc.MethodDescriptor.<calendar.v1.Calendar.ListNonWorkingDaysRequest, calendar.v1.Calendar.ListNonWorkingDaysResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListNonWorkingDays"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  calendar.v1.Calendar.ListNonWorkingDaysRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  calendar.v1.Calendar.ListNonWorkingDaysResponse.getDefaultInstance()))
              .setSchemaDescriptor(new CalendarServiceMethodDescriptorSupplier("ListNonWorkingDays"))
              .build();
        }
      }
    }
    return getListNonWorkingDaysMethod;
  }

  private static volatile io.grpc.MethodDescriptor<calendar.v1.Calendar.NextBusinessDayRequest,
      calendar.v1.Calendar.NextBusinessDayResponse> getNextBusinessDayMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "NextBusinessDay",
      requestType = calendar.v1.Calendar.NextBusinessDayRequest.class,
      responseType = calendar.v1.Calendar.NextBusinessDayResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<calendar.v1.Calendar.NextBusinessDayRequest,
      calendar.v1.Calendar.NextBusinessDayResponse> getNextBusinessDayMethod() {
    io.grpc.MethodDescriptor<calendar.v1.Calendar.NextBusinessDayRequest, calendar.v1.Calendar.NextBusinessDayResponse> getNextBusinessDayMethod;
    if ((getNextBusinessDayMethod = CalendarServiceGrpc.getNextBusinessDayMethod) == null) {
      synchronized (CalendarServiceGrpc.class) {
        if ((getNextBusinessDayMethod = CalendarServiceGrpc.getNextBusinessDayMethod) == null) {
          CalendarServiceGrpc.getNextBusinessDayMethod = getNextBusinessDayMethod =
              io.grpc.MethodDescriptor.<calendar.v1.Calendar.NextBusinessDayRequest, calendar.v1.Calendar.NextBusinessDayResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "NextBusinessDay"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  calendar.v1.Calendar.NextBusinessDayRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  calendar.v1.Calendar.NextBusinessDayResponse.getDefaultInstance()))
              .setSchemaDescriptor(new CalendarServiceMethodDescriptorSupplier("NextBusinessDay"))
              .build();
        }
      }
    }
    return getNextBusinessDayMethod;
  }

  private static volatile io.grpc.MethodDescriptor<calendar.v1.Calendar.GetCoverageRequest,
      calendar.v1.Calendar.GetCoverageResponse> getGetCoverageMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetCoverage",
      requestType = calendar.v1.Calendar.GetCoverageRequest.class,
      responseType = calendar.v1.Calendar.GetCoverageResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<calendar.v1.Calendar.GetCoverageRequest,
      calendar.v1.Calendar.GetCoverageResponse> getGetCoverageMethod() {
    io.grpc.MethodDescriptor<calendar.v1.Calendar.GetCoverageRequest, calendar.v1.Calendar.GetCoverageResponse> getGetCoverageMethod;
    if ((getGetCoverageMethod = CalendarServiceGrpc.getGetCoverageMethod) == null) {
      synchronized (CalendarServiceGrpc.class) {
        if ((getGetCoverageMethod = CalendarServiceGrpc.getGetCoverageMethod) == null) {
          CalendarServiceGrpc.getGetCoverageMethod = getGetCoverageMethod =
              io.grpc.MethodDescriptor.<calendar.v1.Calendar.GetCoverageRequest, calendar.v1.Calendar.GetCoverageResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetCoverage"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  calendar.v1.Calendar.GetCoverageRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  calendar.v1.Calendar.GetCoverageResponse.getDefaultInstance()))
              .setSchemaDescriptor(new CalendarServiceMethodDescriptorSupplier("GetCoverage"))
              .build();
        }
      }
    }
    return getGetCoverageMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static CalendarServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<CalendarServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<CalendarServiceStub>() {
        @java.lang.Override
        public CalendarServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new CalendarServiceStub(channel, callOptions);
        }
      };
    return CalendarServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static CalendarServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<CalendarServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<CalendarServiceBlockingStub>() {
        @java.lang.Override
        public CalendarServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new CalendarServiceBlockingStub(channel, callOptions);
        }
      };
    return CalendarServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static CalendarServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<CalendarServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<CalendarServiceFutureStub>() {
        @java.lang.Override
        public CalendarServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new CalendarServiceFutureStub(channel, callOptions);
        }
      };
    return CalendarServiceFutureStub.newStub(factory, channel);
  }

  /**
   * <pre>
   * CalendarService keeps the days off of each country (public holidays, bridge days and the Saturdays worked to make
   * up for them) and answers which days are working days. It is shared: any app asks it, none owns it. Dates are
   * YYYY-MM-DD strings, a calendar date without a zone.
   * </pre>
   */
  public interface AsyncService {

    /**
     * <pre>
     * ListCountries lists the countries that have a calendar. Permission: calendar:day:read.
     * </pre>
     */
    default void listCountries(calendar.v1.Calendar.ListCountriesRequest request,
        io.grpc.stub.StreamObserver<calendar.v1.Calendar.ListCountriesResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListCountriesMethod(), responseObserver);
    }

    /**
     * <pre>
     * PutCountry adds a country or changes its name and weekly days off. Permission: calendar:country:write.
     * </pre>
     */
    default void putCountry(calendar.v1.Calendar.PutCountryRequest request,
        io.grpc.stub.StreamObserver<calendar.v1.Calendar.PutCountryResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getPutCountryMethod(), responseObserver);
    }

    /**
     * <pre>
     * ListDays lists the holidays and make-up days of a country from from to to (inclusive). Permission:
     * calendar:day:read.
     * </pre>
     */
    default void listDays(calendar.v1.Calendar.ListDaysRequest request,
        io.grpc.stub.StreamObserver<calendar.v1.Calendar.ListDaysResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListDaysMethod(), responseObserver);
    }

    /**
     * <pre>
     * PutDay creates or replaces the entry of one date (one entry per country and date). Permission: calendar:day:write.
     * </pre>
     */
    default void putDay(calendar.v1.Calendar.PutDayRequest request,
        io.grpc.stub.StreamObserver<calendar.v1.Calendar.PutDayResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getPutDayMethod(), responseObserver);
    }

    /**
     * <pre>
     * DeleteDay removes the entry of one date; the date goes back to the weekly rule. Permission: calendar:day:write.
     * </pre>
     */
    default void deleteDay(calendar.v1.Calendar.DeleteDayRequest request,
        io.grpc.stub.StreamObserver<calendar.v1.Calendar.DeleteDayResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDeleteDayMethod(), responseObserver);
    }

    /**
     * <pre>
     * ImportDays replaces the entries of the dates it lists (all or nothing). Permission: calendar:day:write.
     * </pre>
     */
    default void importDays(calendar.v1.Calendar.ImportDaysRequest request,
        io.grpc.stub.StreamObserver<calendar.v1.Calendar.ImportDaysResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getImportDaysMethod(), responseObserver);
    }

    /**
     * <pre>
     * CopyYear copies the holidays of one year to another as a starting point; the dates that already have an entry in
     * the target year are kept. Permission: calendar:day:write.
     * </pre>
     */
    default void copyYear(calendar.v1.Calendar.CopyYearRequest request,
        io.grpc.stub.StreamObserver<calendar.v1.Calendar.CopyYearResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCopyYearMethod(), responseObserver);
    }

    /**
     * <pre>
     * ListNonWorkingDays lists every day off from from to to (weekly days off and holidays, minus make-up working
     * days): the form an app uses to decide a date locally. Permission: calendar:day:read.
     * </pre>
     */
    default void listNonWorkingDays(calendar.v1.Calendar.ListNonWorkingDaysRequest request,
        io.grpc.stub.StreamObserver<calendar.v1.Calendar.ListNonWorkingDaysResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListNonWorkingDaysMethod(), responseObserver);
    }

    /**
     * <pre>
     * NextBusinessDay returns the first working day on or after a date. Permission: calendar:day:read.
     * </pre>
     */
    default void nextBusinessDay(calendar.v1.Calendar.NextBusinessDayRequest request,
        io.grpc.stub.StreamObserver<calendar.v1.Calendar.NextBusinessDayResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getNextBusinessDayMethod(), responseObserver);
    }

    /**
     * <pre>
     * GetCoverage tells which years have at least one entry, so an admin sees what is still to be entered.
     * Permission: calendar:day:read.
     * </pre>
     */
    default void getCoverage(calendar.v1.Calendar.GetCoverageRequest request,
        io.grpc.stub.StreamObserver<calendar.v1.Calendar.GetCoverageResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetCoverageMethod(), responseObserver);
    }
  }

  /**
   * Base class for the server implementation of the service CalendarService.
   * <pre>
   * CalendarService keeps the days off of each country (public holidays, bridge days and the Saturdays worked to make
   * up for them) and answers which days are working days. It is shared: any app asks it, none owns it. Dates are
   * YYYY-MM-DD strings, a calendar date without a zone.
   * </pre>
   */
  public static abstract class CalendarServiceImplBase
      implements io.grpc.BindableService, AsyncService {

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return CalendarServiceGrpc.bindService(this);
    }
  }

  /**
   * A stub to allow clients to do asynchronous rpc calls to service CalendarService.
   * <pre>
   * CalendarService keeps the days off of each country (public holidays, bridge days and the Saturdays worked to make
   * up for them) and answers which days are working days. It is shared: any app asks it, none owns it. Dates are
   * YYYY-MM-DD strings, a calendar date without a zone.
   * </pre>
   */
  public static final class CalendarServiceStub
      extends io.grpc.stub.AbstractAsyncStub<CalendarServiceStub> {
    private CalendarServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected CalendarServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new CalendarServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * ListCountries lists the countries that have a calendar. Permission: calendar:day:read.
     * </pre>
     */
    public void listCountries(calendar.v1.Calendar.ListCountriesRequest request,
        io.grpc.stub.StreamObserver<calendar.v1.Calendar.ListCountriesResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListCountriesMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * PutCountry adds a country or changes its name and weekly days off. Permission: calendar:country:write.
     * </pre>
     */
    public void putCountry(calendar.v1.Calendar.PutCountryRequest request,
        io.grpc.stub.StreamObserver<calendar.v1.Calendar.PutCountryResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getPutCountryMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * ListDays lists the holidays and make-up days of a country from from to to (inclusive). Permission:
     * calendar:day:read.
     * </pre>
     */
    public void listDays(calendar.v1.Calendar.ListDaysRequest request,
        io.grpc.stub.StreamObserver<calendar.v1.Calendar.ListDaysResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListDaysMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * PutDay creates or replaces the entry of one date (one entry per country and date). Permission: calendar:day:write.
     * </pre>
     */
    public void putDay(calendar.v1.Calendar.PutDayRequest request,
        io.grpc.stub.StreamObserver<calendar.v1.Calendar.PutDayResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getPutDayMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * DeleteDay removes the entry of one date; the date goes back to the weekly rule. Permission: calendar:day:write.
     * </pre>
     */
    public void deleteDay(calendar.v1.Calendar.DeleteDayRequest request,
        io.grpc.stub.StreamObserver<calendar.v1.Calendar.DeleteDayResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDeleteDayMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * ImportDays replaces the entries of the dates it lists (all or nothing). Permission: calendar:day:write.
     * </pre>
     */
    public void importDays(calendar.v1.Calendar.ImportDaysRequest request,
        io.grpc.stub.StreamObserver<calendar.v1.Calendar.ImportDaysResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getImportDaysMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * CopyYear copies the holidays of one year to another as a starting point; the dates that already have an entry in
     * the target year are kept. Permission: calendar:day:write.
     * </pre>
     */
    public void copyYear(calendar.v1.Calendar.CopyYearRequest request,
        io.grpc.stub.StreamObserver<calendar.v1.Calendar.CopyYearResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCopyYearMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * ListNonWorkingDays lists every day off from from to to (weekly days off and holidays, minus make-up working
     * days): the form an app uses to decide a date locally. Permission: calendar:day:read.
     * </pre>
     */
    public void listNonWorkingDays(calendar.v1.Calendar.ListNonWorkingDaysRequest request,
        io.grpc.stub.StreamObserver<calendar.v1.Calendar.ListNonWorkingDaysResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListNonWorkingDaysMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * NextBusinessDay returns the first working day on or after a date. Permission: calendar:day:read.
     * </pre>
     */
    public void nextBusinessDay(calendar.v1.Calendar.NextBusinessDayRequest request,
        io.grpc.stub.StreamObserver<calendar.v1.Calendar.NextBusinessDayResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getNextBusinessDayMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * GetCoverage tells which years have at least one entry, so an admin sees what is still to be entered.
     * Permission: calendar:day:read.
     * </pre>
     */
    public void getCoverage(calendar.v1.Calendar.GetCoverageRequest request,
        io.grpc.stub.StreamObserver<calendar.v1.Calendar.GetCoverageResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetCoverageMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   * A stub to allow clients to do synchronous rpc calls to service CalendarService.
   * <pre>
   * CalendarService keeps the days off of each country (public holidays, bridge days and the Saturdays worked to make
   * up for them) and answers which days are working days. It is shared: any app asks it, none owns it. Dates are
   * YYYY-MM-DD strings, a calendar date without a zone.
   * </pre>
   */
  public static final class CalendarServiceBlockingStub
      extends io.grpc.stub.AbstractBlockingStub<CalendarServiceBlockingStub> {
    private CalendarServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected CalendarServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new CalendarServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * ListCountries lists the countries that have a calendar. Permission: calendar:day:read.
     * </pre>
     */
    public calendar.v1.Calendar.ListCountriesResponse listCountries(calendar.v1.Calendar.ListCountriesRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListCountriesMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * PutCountry adds a country or changes its name and weekly days off. Permission: calendar:country:write.
     * </pre>
     */
    public calendar.v1.Calendar.PutCountryResponse putCountry(calendar.v1.Calendar.PutCountryRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getPutCountryMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * ListDays lists the holidays and make-up days of a country from from to to (inclusive). Permission:
     * calendar:day:read.
     * </pre>
     */
    public calendar.v1.Calendar.ListDaysResponse listDays(calendar.v1.Calendar.ListDaysRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListDaysMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * PutDay creates or replaces the entry of one date (one entry per country and date). Permission: calendar:day:write.
     * </pre>
     */
    public calendar.v1.Calendar.PutDayResponse putDay(calendar.v1.Calendar.PutDayRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getPutDayMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * DeleteDay removes the entry of one date; the date goes back to the weekly rule. Permission: calendar:day:write.
     * </pre>
     */
    public calendar.v1.Calendar.DeleteDayResponse deleteDay(calendar.v1.Calendar.DeleteDayRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDeleteDayMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * ImportDays replaces the entries of the dates it lists (all or nothing). Permission: calendar:day:write.
     * </pre>
     */
    public calendar.v1.Calendar.ImportDaysResponse importDays(calendar.v1.Calendar.ImportDaysRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getImportDaysMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * CopyYear copies the holidays of one year to another as a starting point; the dates that already have an entry in
     * the target year are kept. Permission: calendar:day:write.
     * </pre>
     */
    public calendar.v1.Calendar.CopyYearResponse copyYear(calendar.v1.Calendar.CopyYearRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCopyYearMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * ListNonWorkingDays lists every day off from from to to (weekly days off and holidays, minus make-up working
     * days): the form an app uses to decide a date locally. Permission: calendar:day:read.
     * </pre>
     */
    public calendar.v1.Calendar.ListNonWorkingDaysResponse listNonWorkingDays(calendar.v1.Calendar.ListNonWorkingDaysRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListNonWorkingDaysMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * NextBusinessDay returns the first working day on or after a date. Permission: calendar:day:read.
     * </pre>
     */
    public calendar.v1.Calendar.NextBusinessDayResponse nextBusinessDay(calendar.v1.Calendar.NextBusinessDayRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getNextBusinessDayMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * GetCoverage tells which years have at least one entry, so an admin sees what is still to be entered.
     * Permission: calendar:day:read.
     * </pre>
     */
    public calendar.v1.Calendar.GetCoverageResponse getCoverage(calendar.v1.Calendar.GetCoverageRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetCoverageMethod(), getCallOptions(), request);
    }
  }

  /**
   * A stub to allow clients to do ListenableFuture-style rpc calls to service CalendarService.
   * <pre>
   * CalendarService keeps the days off of each country (public holidays, bridge days and the Saturdays worked to make
   * up for them) and answers which days are working days. It is shared: any app asks it, none owns it. Dates are
   * YYYY-MM-DD strings, a calendar date without a zone.
   * </pre>
   */
  public static final class CalendarServiceFutureStub
      extends io.grpc.stub.AbstractFutureStub<CalendarServiceFutureStub> {
    private CalendarServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected CalendarServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new CalendarServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * ListCountries lists the countries that have a calendar. Permission: calendar:day:read.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<calendar.v1.Calendar.ListCountriesResponse> listCountries(
        calendar.v1.Calendar.ListCountriesRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListCountriesMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * PutCountry adds a country or changes its name and weekly days off. Permission: calendar:country:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<calendar.v1.Calendar.PutCountryResponse> putCountry(
        calendar.v1.Calendar.PutCountryRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getPutCountryMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * ListDays lists the holidays and make-up days of a country from from to to (inclusive). Permission:
     * calendar:day:read.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<calendar.v1.Calendar.ListDaysResponse> listDays(
        calendar.v1.Calendar.ListDaysRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListDaysMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * PutDay creates or replaces the entry of one date (one entry per country and date). Permission: calendar:day:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<calendar.v1.Calendar.PutDayResponse> putDay(
        calendar.v1.Calendar.PutDayRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getPutDayMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * DeleteDay removes the entry of one date; the date goes back to the weekly rule. Permission: calendar:day:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<calendar.v1.Calendar.DeleteDayResponse> deleteDay(
        calendar.v1.Calendar.DeleteDayRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getDeleteDayMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * ImportDays replaces the entries of the dates it lists (all or nothing). Permission: calendar:day:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<calendar.v1.Calendar.ImportDaysResponse> importDays(
        calendar.v1.Calendar.ImportDaysRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getImportDaysMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * CopyYear copies the holidays of one year to another as a starting point; the dates that already have an entry in
     * the target year are kept. Permission: calendar:day:write.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<calendar.v1.Calendar.CopyYearResponse> copyYear(
        calendar.v1.Calendar.CopyYearRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCopyYearMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * ListNonWorkingDays lists every day off from from to to (weekly days off and holidays, minus make-up working
     * days): the form an app uses to decide a date locally. Permission: calendar:day:read.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<calendar.v1.Calendar.ListNonWorkingDaysResponse> listNonWorkingDays(
        calendar.v1.Calendar.ListNonWorkingDaysRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListNonWorkingDaysMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * NextBusinessDay returns the first working day on or after a date. Permission: calendar:day:read.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<calendar.v1.Calendar.NextBusinessDayResponse> nextBusinessDay(
        calendar.v1.Calendar.NextBusinessDayRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getNextBusinessDayMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * GetCoverage tells which years have at least one entry, so an admin sees what is still to be entered.
     * Permission: calendar:day:read.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<calendar.v1.Calendar.GetCoverageResponse> getCoverage(
        calendar.v1.Calendar.GetCoverageRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetCoverageMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_LIST_COUNTRIES = 0;
  private static final int METHODID_PUT_COUNTRY = 1;
  private static final int METHODID_LIST_DAYS = 2;
  private static final int METHODID_PUT_DAY = 3;
  private static final int METHODID_DELETE_DAY = 4;
  private static final int METHODID_IMPORT_DAYS = 5;
  private static final int METHODID_COPY_YEAR = 6;
  private static final int METHODID_LIST_NON_WORKING_DAYS = 7;
  private static final int METHODID_NEXT_BUSINESS_DAY = 8;
  private static final int METHODID_GET_COVERAGE = 9;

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
        case METHODID_LIST_COUNTRIES:
          serviceImpl.listCountries((calendar.v1.Calendar.ListCountriesRequest) request,
              (io.grpc.stub.StreamObserver<calendar.v1.Calendar.ListCountriesResponse>) responseObserver);
          break;
        case METHODID_PUT_COUNTRY:
          serviceImpl.putCountry((calendar.v1.Calendar.PutCountryRequest) request,
              (io.grpc.stub.StreamObserver<calendar.v1.Calendar.PutCountryResponse>) responseObserver);
          break;
        case METHODID_LIST_DAYS:
          serviceImpl.listDays((calendar.v1.Calendar.ListDaysRequest) request,
              (io.grpc.stub.StreamObserver<calendar.v1.Calendar.ListDaysResponse>) responseObserver);
          break;
        case METHODID_PUT_DAY:
          serviceImpl.putDay((calendar.v1.Calendar.PutDayRequest) request,
              (io.grpc.stub.StreamObserver<calendar.v1.Calendar.PutDayResponse>) responseObserver);
          break;
        case METHODID_DELETE_DAY:
          serviceImpl.deleteDay((calendar.v1.Calendar.DeleteDayRequest) request,
              (io.grpc.stub.StreamObserver<calendar.v1.Calendar.DeleteDayResponse>) responseObserver);
          break;
        case METHODID_IMPORT_DAYS:
          serviceImpl.importDays((calendar.v1.Calendar.ImportDaysRequest) request,
              (io.grpc.stub.StreamObserver<calendar.v1.Calendar.ImportDaysResponse>) responseObserver);
          break;
        case METHODID_COPY_YEAR:
          serviceImpl.copyYear((calendar.v1.Calendar.CopyYearRequest) request,
              (io.grpc.stub.StreamObserver<calendar.v1.Calendar.CopyYearResponse>) responseObserver);
          break;
        case METHODID_LIST_NON_WORKING_DAYS:
          serviceImpl.listNonWorkingDays((calendar.v1.Calendar.ListNonWorkingDaysRequest) request,
              (io.grpc.stub.StreamObserver<calendar.v1.Calendar.ListNonWorkingDaysResponse>) responseObserver);
          break;
        case METHODID_NEXT_BUSINESS_DAY:
          serviceImpl.nextBusinessDay((calendar.v1.Calendar.NextBusinessDayRequest) request,
              (io.grpc.stub.StreamObserver<calendar.v1.Calendar.NextBusinessDayResponse>) responseObserver);
          break;
        case METHODID_GET_COVERAGE:
          serviceImpl.getCoverage((calendar.v1.Calendar.GetCoverageRequest) request,
              (io.grpc.stub.StreamObserver<calendar.v1.Calendar.GetCoverageResponse>) responseObserver);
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
          getListCountriesMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              calendar.v1.Calendar.ListCountriesRequest,
              calendar.v1.Calendar.ListCountriesResponse>(
                service, METHODID_LIST_COUNTRIES)))
        .addMethod(
          getPutCountryMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              calendar.v1.Calendar.PutCountryRequest,
              calendar.v1.Calendar.PutCountryResponse>(
                service, METHODID_PUT_COUNTRY)))
        .addMethod(
          getListDaysMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              calendar.v1.Calendar.ListDaysRequest,
              calendar.v1.Calendar.ListDaysResponse>(
                service, METHODID_LIST_DAYS)))
        .addMethod(
          getPutDayMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              calendar.v1.Calendar.PutDayRequest,
              calendar.v1.Calendar.PutDayResponse>(
                service, METHODID_PUT_DAY)))
        .addMethod(
          getDeleteDayMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              calendar.v1.Calendar.DeleteDayRequest,
              calendar.v1.Calendar.DeleteDayResponse>(
                service, METHODID_DELETE_DAY)))
        .addMethod(
          getImportDaysMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              calendar.v1.Calendar.ImportDaysRequest,
              calendar.v1.Calendar.ImportDaysResponse>(
                service, METHODID_IMPORT_DAYS)))
        .addMethod(
          getCopyYearMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              calendar.v1.Calendar.CopyYearRequest,
              calendar.v1.Calendar.CopyYearResponse>(
                service, METHODID_COPY_YEAR)))
        .addMethod(
          getListNonWorkingDaysMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              calendar.v1.Calendar.ListNonWorkingDaysRequest,
              calendar.v1.Calendar.ListNonWorkingDaysResponse>(
                service, METHODID_LIST_NON_WORKING_DAYS)))
        .addMethod(
          getNextBusinessDayMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              calendar.v1.Calendar.NextBusinessDayRequest,
              calendar.v1.Calendar.NextBusinessDayResponse>(
                service, METHODID_NEXT_BUSINESS_DAY)))
        .addMethod(
          getGetCoverageMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              calendar.v1.Calendar.GetCoverageRequest,
              calendar.v1.Calendar.GetCoverageResponse>(
                service, METHODID_GET_COVERAGE)))
        .build();
  }

  private static abstract class CalendarServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    CalendarServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return calendar.v1.Calendar.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("CalendarService");
    }
  }

  private static final class CalendarServiceFileDescriptorSupplier
      extends CalendarServiceBaseDescriptorSupplier {
    CalendarServiceFileDescriptorSupplier() {}
  }

  private static final class CalendarServiceMethodDescriptorSupplier
      extends CalendarServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final java.lang.String methodName;

    CalendarServiceMethodDescriptorSupplier(java.lang.String methodName) {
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
      synchronized (CalendarServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new CalendarServiceFileDescriptorSupplier())
              .addMethod(getListCountriesMethod())
              .addMethod(getPutCountryMethod())
              .addMethod(getListDaysMethod())
              .addMethod(getPutDayMethod())
              .addMethod(getDeleteDayMethod())
              .addMethod(getImportDaysMethod())
              .addMethod(getCopyYearMethod())
              .addMethod(getListNonWorkingDaysMethod())
              .addMethod(getNextBusinessDayMethod())
              .addMethod(getGetCoverageMethod())
              .build();
        }
      }
    }
    return result;
  }
}
