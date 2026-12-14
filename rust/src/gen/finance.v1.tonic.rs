// @generated
/// Generated client implementations.
pub mod finance_service_client {
    #![allow(unused_variables, dead_code, missing_docs, clippy::let_unit_value)]
    use tonic::codegen::*;
    use tonic::codegen::http::Uri;
    #[derive(Debug, Clone)]
    pub struct FinanceServiceClient<T> {
        inner: tonic::client::Grpc<T>,
    }
    impl FinanceServiceClient<tonic::transport::Channel> {
        /// Attempt to create a new client by connecting to a given endpoint.
        pub async fn connect<D>(dst: D) -> Result<Self, tonic::transport::Error>
        where
            D: TryInto<tonic::transport::Endpoint>,
            D::Error: Into<StdError>,
        {
            let conn = tonic::transport::Endpoint::new(dst)?.connect().await?;
            Ok(Self::new(conn))
        }
    }
    impl<T> FinanceServiceClient<T>
    where
        T: tonic::client::GrpcService<tonic::body::BoxBody>,
        T::Error: Into<StdError>,
        T::ResponseBody: Body<Data = Bytes> + Send + 'static,
        <T::ResponseBody as Body>::Error: Into<StdError> + Send,
    {
        pub fn new(inner: T) -> Self {
            let inner = tonic::client::Grpc::new(inner);
            Self { inner }
        }
        pub fn with_origin(inner: T, origin: Uri) -> Self {
            let inner = tonic::client::Grpc::with_origin(inner, origin);
            Self { inner }
        }
        pub fn with_interceptor<F>(
            inner: T,
            interceptor: F,
        ) -> FinanceServiceClient<InterceptedService<T, F>>
        where
            F: tonic::service::Interceptor,
            T::ResponseBody: Default,
            T: tonic::codegen::Service<
                http::Request<tonic::body::BoxBody>,
                Response = http::Response<
                    <T as tonic::client::GrpcService<tonic::body::BoxBody>>::ResponseBody,
                >,
            >,
            <T as tonic::codegen::Service<
                http::Request<tonic::body::BoxBody>,
            >>::Error: Into<StdError> + Send + Sync,
        {
            FinanceServiceClient::new(InterceptedService::new(inner, interceptor))
        }
        /// Compress requests with the given encoding.
        ///
        /// This requires the server to support it otherwise it might respond with an
        /// error.
        #[must_use]
        pub fn send_compressed(mut self, encoding: CompressionEncoding) -> Self {
            self.inner = self.inner.send_compressed(encoding);
            self
        }
        /// Enable decompressing responses.
        #[must_use]
        pub fn accept_compressed(mut self, encoding: CompressionEncoding) -> Self {
            self.inner = self.inner.accept_compressed(encoding);
            self
        }
        /// Limits the maximum size of a decoded message.
        ///
        /// Default: `4MB`
        #[must_use]
        pub fn max_decoding_message_size(mut self, limit: usize) -> Self {
            self.inner = self.inner.max_decoding_message_size(limit);
            self
        }
        /// Limits the maximum size of an encoded message.
        ///
        /// Default: `usize::MAX`
        #[must_use]
        pub fn max_encoding_message_size(mut self, limit: usize) -> Self {
            self.inner = self.inner.max_encoding_message_size(limit);
            self
        }
        pub async fn list_accounts(
            &mut self,
            request: impl tonic::IntoRequest<super::ListAccountsRequest>,
        ) -> std::result::Result<
            tonic::Response<super::ListAccountsResponse>,
            tonic::Status,
        > {
            self.inner
                .ready()
                .await
                .map_err(|e| {
                    tonic::Status::new(
                        tonic::Code::Unknown,
                        format!("Service was not ready: {}", e.into()),
                    )
                })?;
            let codec = tonic::codec::ProstCodec::default();
            let path = http::uri::PathAndQuery::from_static(
                "/finance.v1.FinanceService/ListAccounts",
            );
            let mut req = request.into_request();
            req.extensions_mut()
                .insert(GrpcMethod::new("finance.v1.FinanceService", "ListAccounts"));
            self.inner.unary(req, path, codec).await
        }
        pub async fn get_account(
            &mut self,
            request: impl tonic::IntoRequest<super::GetAccountRequest>,
        ) -> std::result::Result<
            tonic::Response<super::GetAccountResponse>,
            tonic::Status,
        > {
            self.inner
                .ready()
                .await
                .map_err(|e| {
                    tonic::Status::new(
                        tonic::Code::Unknown,
                        format!("Service was not ready: {}", e.into()),
                    )
                })?;
            let codec = tonic::codec::ProstCodec::default();
            let path = http::uri::PathAndQuery::from_static(
                "/finance.v1.FinanceService/GetAccount",
            );
            let mut req = request.into_request();
            req.extensions_mut()
                .insert(GrpcMethod::new("finance.v1.FinanceService", "GetAccount"));
            self.inner.unary(req, path, codec).await
        }
        pub async fn get_account_summary(
            &mut self,
            request: impl tonic::IntoRequest<super::GetAccountSummaryRequest>,
        ) -> std::result::Result<
            tonic::Response<super::GetAccountSummaryResponse>,
            tonic::Status,
        > {
            self.inner
                .ready()
                .await
                .map_err(|e| {
                    tonic::Status::new(
                        tonic::Code::Unknown,
                        format!("Service was not ready: {}", e.into()),
                    )
                })?;
            let codec = tonic::codec::ProstCodec::default();
            let path = http::uri::PathAndQuery::from_static(
                "/finance.v1.FinanceService/GetAccountSummary",
            );
            let mut req = request.into_request();
            req.extensions_mut()
                .insert(
                    GrpcMethod::new("finance.v1.FinanceService", "GetAccountSummary"),
                );
            self.inner.unary(req, path, codec).await
        }
        pub async fn list_account_entries(
            &mut self,
            request: impl tonic::IntoRequest<super::ListAccountEntriesRequest>,
        ) -> std::result::Result<
            tonic::Response<super::ListAccountEntriesResponse>,
            tonic::Status,
        > {
            self.inner
                .ready()
                .await
                .map_err(|e| {
                    tonic::Status::new(
                        tonic::Code::Unknown,
                        format!("Service was not ready: {}", e.into()),
                    )
                })?;
            let codec = tonic::codec::ProstCodec::default();
            let path = http::uri::PathAndQuery::from_static(
                "/finance.v1.FinanceService/ListAccountEntries",
            );
            let mut req = request.into_request();
            req.extensions_mut()
                .insert(
                    GrpcMethod::new("finance.v1.FinanceService", "ListAccountEntries"),
                );
            self.inner.unary(req, path, codec).await
        }
        pub async fn list_account_access(
            &mut self,
            request: impl tonic::IntoRequest<super::ListAccountAccessRequest>,
        ) -> std::result::Result<
            tonic::Response<super::ListAccountAccessResponse>,
            tonic::Status,
        > {
            self.inner
                .ready()
                .await
                .map_err(|e| {
                    tonic::Status::new(
                        tonic::Code::Unknown,
                        format!("Service was not ready: {}", e.into()),
                    )
                })?;
            let codec = tonic::codec::ProstCodec::default();
            let path = http::uri::PathAndQuery::from_static(
                "/finance.v1.FinanceService/ListAccountAccess",
            );
            let mut req = request.into_request();
            req.extensions_mut()
                .insert(
                    GrpcMethod::new("finance.v1.FinanceService", "ListAccountAccess"),
                );
            self.inner.unary(req, path, codec).await
        }
        pub async fn list_categories(
            &mut self,
            request: impl tonic::IntoRequest<super::ListCategoriesRequest>,
        ) -> std::result::Result<
            tonic::Response<super::ListCategoriesResponse>,
            tonic::Status,
        > {
            self.inner
                .ready()
                .await
                .map_err(|e| {
                    tonic::Status::new(
                        tonic::Code::Unknown,
                        format!("Service was not ready: {}", e.into()),
                    )
                })?;
            let codec = tonic::codec::ProstCodec::default();
            let path = http::uri::PathAndQuery::from_static(
                "/finance.v1.FinanceService/ListCategories",
            );
            let mut req = request.into_request();
            req.extensions_mut()
                .insert(GrpcMethod::new("finance.v1.FinanceService", "ListCategories"));
            self.inner.unary(req, path, codec).await
        }
        pub async fn list_system_categories(
            &mut self,
            request: impl tonic::IntoRequest<super::ListSystemCategoriesRequest>,
        ) -> std::result::Result<
            tonic::Response<super::ListSystemCategoriesResponse>,
            tonic::Status,
        > {
            self.inner
                .ready()
                .await
                .map_err(|e| {
                    tonic::Status::new(
                        tonic::Code::Unknown,
                        format!("Service was not ready: {}", e.into()),
                    )
                })?;
            let codec = tonic::codec::ProstCodec::default();
            let path = http::uri::PathAndQuery::from_static(
                "/finance.v1.FinanceService/ListSystemCategories",
            );
            let mut req = request.into_request();
            req.extensions_mut()
                .insert(
                    GrpcMethod::new("finance.v1.FinanceService", "ListSystemCategories"),
                );
            self.inner.unary(req, path, codec).await
        }
        pub async fn put_system_category(
            &mut self,
            request: impl tonic::IntoRequest<super::PutSystemCategoryRequest>,
        ) -> std::result::Result<
            tonic::Response<super::PutSystemCategoryResponse>,
            tonic::Status,
        > {
            self.inner
                .ready()
                .await
                .map_err(|e| {
                    tonic::Status::new(
                        tonic::Code::Unknown,
                        format!("Service was not ready: {}", e.into()),
                    )
                })?;
            let codec = tonic::codec::ProstCodec::default();
            let path = http::uri::PathAndQuery::from_static(
                "/finance.v1.FinanceService/PutSystemCategory",
            );
            let mut req = request.into_request();
            req.extensions_mut()
                .insert(
                    GrpcMethod::new("finance.v1.FinanceService", "PutSystemCategory"),
                );
            self.inner.unary(req, path, codec).await
        }
        pub async fn archive_system_category(
            &mut self,
            request: impl tonic::IntoRequest<super::ArchiveSystemCategoryRequest>,
        ) -> std::result::Result<
            tonic::Response<super::ArchiveSystemCategoryResponse>,
            tonic::Status,
        > {
            self.inner
                .ready()
                .await
                .map_err(|e| {
                    tonic::Status::new(
                        tonic::Code::Unknown,
                        format!("Service was not ready: {}", e.into()),
                    )
                })?;
            let codec = tonic::codec::ProstCodec::default();
            let path = http::uri::PathAndQuery::from_static(
                "/finance.v1.FinanceService/ArchiveSystemCategory",
            );
            let mut req = request.into_request();
            req.extensions_mut()
                .insert(
                    GrpcMethod::new("finance.v1.FinanceService", "ArchiveSystemCategory"),
                );
            self.inner.unary(req, path, codec).await
        }
        pub async fn restore_system_category(
            &mut self,
            request: impl tonic::IntoRequest<super::RestoreSystemCategoryRequest>,
        ) -> std::result::Result<
            tonic::Response<super::RestoreSystemCategoryResponse>,
            tonic::Status,
        > {
            self.inner
                .ready()
                .await
                .map_err(|e| {
                    tonic::Status::new(
                        tonic::Code::Unknown,
                        format!("Service was not ready: {}", e.into()),
                    )
                })?;
            let codec = tonic::codec::ProstCodec::default();
            let path = http::uri::PathAndQuery::from_static(
                "/finance.v1.FinanceService/RestoreSystemCategory",
            );
            let mut req = request.into_request();
            req.extensions_mut()
                .insert(
                    GrpcMethod::new("finance.v1.FinanceService", "RestoreSystemCategory"),
                );
            self.inner.unary(req, path, codec).await
        }
        pub async fn list_transactions(
            &mut self,
            request: impl tonic::IntoRequest<super::ListTransactionsRequest>,
        ) -> std::result::Result<
            tonic::Response<super::ListTransactionsResponse>,
            tonic::Status,
        > {
            self.inner
                .ready()
                .await
                .map_err(|e| {
                    tonic::Status::new(
                        tonic::Code::Unknown,
                        format!("Service was not ready: {}", e.into()),
                    )
                })?;
            let codec = tonic::codec::ProstCodec::default();
            let path = http::uri::PathAndQuery::from_static(
                "/finance.v1.FinanceService/ListTransactions",
            );
            let mut req = request.into_request();
            req.extensions_mut()
                .insert(
                    GrpcMethod::new("finance.v1.FinanceService", "ListTransactions"),
                );
            self.inner.unary(req, path, codec).await
        }
        pub async fn get_transaction(
            &mut self,
            request: impl tonic::IntoRequest<super::GetTransactionRequest>,
        ) -> std::result::Result<
            tonic::Response<super::GetTransactionResponse>,
            tonic::Status,
        > {
            self.inner
                .ready()
                .await
                .map_err(|e| {
                    tonic::Status::new(
                        tonic::Code::Unknown,
                        format!("Service was not ready: {}", e.into()),
                    )
                })?;
            let codec = tonic::codec::ProstCodec::default();
            let path = http::uri::PathAndQuery::from_static(
                "/finance.v1.FinanceService/GetTransaction",
            );
            let mut req = request.into_request();
            req.extensions_mut()
                .insert(GrpcMethod::new("finance.v1.FinanceService", "GetTransaction"));
            self.inner.unary(req, path, codec).await
        }
        pub async fn list_refunds(
            &mut self,
            request: impl tonic::IntoRequest<super::ListRefundsRequest>,
        ) -> std::result::Result<
            tonic::Response<super::ListRefundsResponse>,
            tonic::Status,
        > {
            self.inner
                .ready()
                .await
                .map_err(|e| {
                    tonic::Status::new(
                        tonic::Code::Unknown,
                        format!("Service was not ready: {}", e.into()),
                    )
                })?;
            let codec = tonic::codec::ProstCodec::default();
            let path = http::uri::PathAndQuery::from_static(
                "/finance.v1.FinanceService/ListRefunds",
            );
            let mut req = request.into_request();
            req.extensions_mut()
                .insert(GrpcMethod::new("finance.v1.FinanceService", "ListRefunds"));
            self.inner.unary(req, path, codec).await
        }
        pub async fn list_budgets(
            &mut self,
            request: impl tonic::IntoRequest<super::ListBudgetsRequest>,
        ) -> std::result::Result<
            tonic::Response<super::ListBudgetsResponse>,
            tonic::Status,
        > {
            self.inner
                .ready()
                .await
                .map_err(|e| {
                    tonic::Status::new(
                        tonic::Code::Unknown,
                        format!("Service was not ready: {}", e.into()),
                    )
                })?;
            let codec = tonic::codec::ProstCodec::default();
            let path = http::uri::PathAndQuery::from_static(
                "/finance.v1.FinanceService/ListBudgets",
            );
            let mut req = request.into_request();
            req.extensions_mut()
                .insert(GrpcMethod::new("finance.v1.FinanceService", "ListBudgets"));
            self.inner.unary(req, path, codec).await
        }
        pub async fn list_budget_history(
            &mut self,
            request: impl tonic::IntoRequest<super::ListBudgetHistoryRequest>,
        ) -> std::result::Result<
            tonic::Response<super::ListBudgetHistoryResponse>,
            tonic::Status,
        > {
            self.inner
                .ready()
                .await
                .map_err(|e| {
                    tonic::Status::new(
                        tonic::Code::Unknown,
                        format!("Service was not ready: {}", e.into()),
                    )
                })?;
            let codec = tonic::codec::ProstCodec::default();
            let path = http::uri::PathAndQuery::from_static(
                "/finance.v1.FinanceService/ListBudgetHistory",
            );
            let mut req = request.into_request();
            req.extensions_mut()
                .insert(
                    GrpcMethod::new("finance.v1.FinanceService", "ListBudgetHistory"),
                );
            self.inner.unary(req, path, codec).await
        }
        pub async fn list_debts(
            &mut self,
            request: impl tonic::IntoRequest<super::ListDebtsRequest>,
        ) -> std::result::Result<
            tonic::Response<super::ListDebtsResponse>,
            tonic::Status,
        > {
            self.inner
                .ready()
                .await
                .map_err(|e| {
                    tonic::Status::new(
                        tonic::Code::Unknown,
                        format!("Service was not ready: {}", e.into()),
                    )
                })?;
            let codec = tonic::codec::ProstCodec::default();
            let path = http::uri::PathAndQuery::from_static(
                "/finance.v1.FinanceService/ListDebts",
            );
            let mut req = request.into_request();
            req.extensions_mut()
                .insert(GrpcMethod::new("finance.v1.FinanceService", "ListDebts"));
            self.inner.unary(req, path, codec).await
        }
        pub async fn get_debt(
            &mut self,
            request: impl tonic::IntoRequest<super::GetDebtRequest>,
        ) -> std::result::Result<
            tonic::Response<super::GetDebtResponse>,
            tonic::Status,
        > {
            self.inner
                .ready()
                .await
                .map_err(|e| {
                    tonic::Status::new(
                        tonic::Code::Unknown,
                        format!("Service was not ready: {}", e.into()),
                    )
                })?;
            let codec = tonic::codec::ProstCodec::default();
            let path = http::uri::PathAndQuery::from_static(
                "/finance.v1.FinanceService/GetDebt",
            );
            let mut req = request.into_request();
            req.extensions_mut()
                .insert(GrpcMethod::new("finance.v1.FinanceService", "GetDebt"));
            self.inner.unary(req, path, codec).await
        }
        pub async fn list_debt_payments(
            &mut self,
            request: impl tonic::IntoRequest<super::ListDebtPaymentsRequest>,
        ) -> std::result::Result<
            tonic::Response<super::ListDebtPaymentsResponse>,
            tonic::Status,
        > {
            self.inner
                .ready()
                .await
                .map_err(|e| {
                    tonic::Status::new(
                        tonic::Code::Unknown,
                        format!("Service was not ready: {}", e.into()),
                    )
                })?;
            let codec = tonic::codec::ProstCodec::default();
            let path = http::uri::PathAndQuery::from_static(
                "/finance.v1.FinanceService/ListDebtPayments",
            );
            let mut req = request.into_request();
            req.extensions_mut()
                .insert(
                    GrpcMethod::new("finance.v1.FinanceService", "ListDebtPayments"),
                );
            self.inner.unary(req, path, codec).await
        }
        pub async fn get_quick_add(
            &mut self,
            request: impl tonic::IntoRequest<super::GetQuickAddRequest>,
        ) -> std::result::Result<
            tonic::Response<super::GetQuickAddResponse>,
            tonic::Status,
        > {
            self.inner
                .ready()
                .await
                .map_err(|e| {
                    tonic::Status::new(
                        tonic::Code::Unknown,
                        format!("Service was not ready: {}", e.into()),
                    )
                })?;
            let codec = tonic::codec::ProstCodec::default();
            let path = http::uri::PathAndQuery::from_static(
                "/finance.v1.FinanceService/GetQuickAdd",
            );
            let mut req = request.into_request();
            req.extensions_mut()
                .insert(GrpcMethod::new("finance.v1.FinanceService", "GetQuickAdd"));
            self.inner.unary(req, path, codec).await
        }
        pub async fn get_dashboard(
            &mut self,
            request: impl tonic::IntoRequest<super::GetDashboardRequest>,
        ) -> std::result::Result<
            tonic::Response<super::GetDashboardResponse>,
            tonic::Status,
        > {
            self.inner
                .ready()
                .await
                .map_err(|e| {
                    tonic::Status::new(
                        tonic::Code::Unknown,
                        format!("Service was not ready: {}", e.into()),
                    )
                })?;
            let codec = tonic::codec::ProstCodec::default();
            let path = http::uri::PathAndQuery::from_static(
                "/finance.v1.FinanceService/GetDashboard",
            );
            let mut req = request.into_request();
            req.extensions_mut()
                .insert(GrpcMethod::new("finance.v1.FinanceService", "GetDashboard"));
            self.inner.unary(req, path, codec).await
        }
        pub async fn get_report(
            &mut self,
            request: impl tonic::IntoRequest<super::GetReportRequest>,
        ) -> std::result::Result<
            tonic::Response<super::GetReportResponse>,
            tonic::Status,
        > {
            self.inner
                .ready()
                .await
                .map_err(|e| {
                    tonic::Status::new(
                        tonic::Code::Unknown,
                        format!("Service was not ready: {}", e.into()),
                    )
                })?;
            let codec = tonic::codec::ProstCodec::default();
            let path = http::uri::PathAndQuery::from_static(
                "/finance.v1.FinanceService/GetReport",
            );
            let mut req = request.into_request();
            req.extensions_mut()
                .insert(GrpcMethod::new("finance.v1.FinanceService", "GetReport"));
            self.inner.unary(req, path, codec).await
        }
        pub async fn list_savings_goals(
            &mut self,
            request: impl tonic::IntoRequest<super::ListSavingsGoalsRequest>,
        ) -> std::result::Result<
            tonic::Response<super::ListSavingsGoalsResponse>,
            tonic::Status,
        > {
            self.inner
                .ready()
                .await
                .map_err(|e| {
                    tonic::Status::new(
                        tonic::Code::Unknown,
                        format!("Service was not ready: {}", e.into()),
                    )
                })?;
            let codec = tonic::codec::ProstCodec::default();
            let path = http::uri::PathAndQuery::from_static(
                "/finance.v1.FinanceService/ListSavingsGoals",
            );
            let mut req = request.into_request();
            req.extensions_mut()
                .insert(
                    GrpcMethod::new("finance.v1.FinanceService", "ListSavingsGoals"),
                );
            self.inner.unary(req, path, codec).await
        }
        pub async fn get_savings_goal(
            &mut self,
            request: impl tonic::IntoRequest<super::GetSavingsGoalRequest>,
        ) -> std::result::Result<
            tonic::Response<super::GetSavingsGoalResponse>,
            tonic::Status,
        > {
            self.inner
                .ready()
                .await
                .map_err(|e| {
                    tonic::Status::new(
                        tonic::Code::Unknown,
                        format!("Service was not ready: {}", e.into()),
                    )
                })?;
            let codec = tonic::codec::ProstCodec::default();
            let path = http::uri::PathAndQuery::from_static(
                "/finance.v1.FinanceService/GetSavingsGoal",
            );
            let mut req = request.into_request();
            req.extensions_mut()
                .insert(GrpcMethod::new("finance.v1.FinanceService", "GetSavingsGoal"));
            self.inner.unary(req, path, codec).await
        }
        pub async fn list_savings_entries(
            &mut self,
            request: impl tonic::IntoRequest<super::ListSavingsEntriesRequest>,
        ) -> std::result::Result<
            tonic::Response<super::ListSavingsEntriesResponse>,
            tonic::Status,
        > {
            self.inner
                .ready()
                .await
                .map_err(|e| {
                    tonic::Status::new(
                        tonic::Code::Unknown,
                        format!("Service was not ready: {}", e.into()),
                    )
                })?;
            let codec = tonic::codec::ProstCodec::default();
            let path = http::uri::PathAndQuery::from_static(
                "/finance.v1.FinanceService/ListSavingsEntries",
            );
            let mut req = request.into_request();
            req.extensions_mut()
                .insert(
                    GrpcMethod::new("finance.v1.FinanceService", "ListSavingsEntries"),
                );
            self.inner.unary(req, path, codec).await
        }
        pub async fn get_savings_report(
            &mut self,
            request: impl tonic::IntoRequest<super::GetSavingsReportRequest>,
        ) -> std::result::Result<
            tonic::Response<super::GetSavingsReportResponse>,
            tonic::Status,
        > {
            self.inner
                .ready()
                .await
                .map_err(|e| {
                    tonic::Status::new(
                        tonic::Code::Unknown,
                        format!("Service was not ready: {}", e.into()),
                    )
                })?;
            let codec = tonic::codec::ProstCodec::default();
            let path = http::uri::PathAndQuery::from_static(
                "/finance.v1.FinanceService/GetSavingsReport",
            );
            let mut req = request.into_request();
            req.extensions_mut()
                .insert(
                    GrpcMethod::new("finance.v1.FinanceService", "GetSavingsReport"),
                );
            self.inner.unary(req, path, codec).await
        }
        pub async fn stream_events(
            &mut self,
            request: impl tonic::IntoRequest<super::StreamEventsRequest>,
        ) -> std::result::Result<
            tonic::Response<tonic::codec::Streaming<super::StreamEventsResponse>>,
            tonic::Status,
        > {
            self.inner
                .ready()
                .await
                .map_err(|e| {
                    tonic::Status::new(
                        tonic::Code::Unknown,
                        format!("Service was not ready: {}", e.into()),
                    )
                })?;
            let codec = tonic::codec::ProstCodec::default();
            let path = http::uri::PathAndQuery::from_static(
                "/finance.v1.FinanceService/StreamEvents",
            );
            let mut req = request.into_request();
            req.extensions_mut()
                .insert(GrpcMethod::new("finance.v1.FinanceService", "StreamEvents"));
            self.inner.server_streaming(req, path, codec).await
        }
        pub async fn get_settings(
            &mut self,
            request: impl tonic::IntoRequest<super::GetSettingsRequest>,
        ) -> std::result::Result<
            tonic::Response<super::GetSettingsResponse>,
            tonic::Status,
        > {
            self.inner
                .ready()
                .await
                .map_err(|e| {
                    tonic::Status::new(
                        tonic::Code::Unknown,
                        format!("Service was not ready: {}", e.into()),
                    )
                })?;
            let codec = tonic::codec::ProstCodec::default();
            let path = http::uri::PathAndQuery::from_static(
                "/finance.v1.FinanceService/GetSettings",
            );
            let mut req = request.into_request();
            req.extensions_mut()
                .insert(GrpcMethod::new("finance.v1.FinanceService", "GetSettings"));
            self.inner.unary(req, path, codec).await
        }
        pub async fn create_account(
            &mut self,
            request: impl tonic::IntoRequest<super::CreateAccountRequest>,
        ) -> std::result::Result<
            tonic::Response<super::CreateAccountResponse>,
            tonic::Status,
        > {
            self.inner
                .ready()
                .await
                .map_err(|e| {
                    tonic::Status::new(
                        tonic::Code::Unknown,
                        format!("Service was not ready: {}", e.into()),
                    )
                })?;
            let codec = tonic::codec::ProstCodec::default();
            let path = http::uri::PathAndQuery::from_static(
                "/finance.v1.FinanceService/CreateAccount",
            );
            let mut req = request.into_request();
            req.extensions_mut()
                .insert(GrpcMethod::new("finance.v1.FinanceService", "CreateAccount"));
            self.inner.unary(req, path, codec).await
        }
        pub async fn update_account(
            &mut self,
            request: impl tonic::IntoRequest<super::UpdateAccountRequest>,
        ) -> std::result::Result<
            tonic::Response<super::UpdateAccountResponse>,
            tonic::Status,
        > {
            self.inner
                .ready()
                .await
                .map_err(|e| {
                    tonic::Status::new(
                        tonic::Code::Unknown,
                        format!("Service was not ready: {}", e.into()),
                    )
                })?;
            let codec = tonic::codec::ProstCodec::default();
            let path = http::uri::PathAndQuery::from_static(
                "/finance.v1.FinanceService/UpdateAccount",
            );
            let mut req = request.into_request();
            req.extensions_mut()
                .insert(GrpcMethod::new("finance.v1.FinanceService", "UpdateAccount"));
            self.inner.unary(req, path, codec).await
        }
        pub async fn adjust_account_balance(
            &mut self,
            request: impl tonic::IntoRequest<super::AdjustAccountBalanceRequest>,
        ) -> std::result::Result<
            tonic::Response<super::AdjustAccountBalanceResponse>,
            tonic::Status,
        > {
            self.inner
                .ready()
                .await
                .map_err(|e| {
                    tonic::Status::new(
                        tonic::Code::Unknown,
                        format!("Service was not ready: {}", e.into()),
                    )
                })?;
            let codec = tonic::codec::ProstCodec::default();
            let path = http::uri::PathAndQuery::from_static(
                "/finance.v1.FinanceService/AdjustAccountBalance",
            );
            let mut req = request.into_request();
            req.extensions_mut()
                .insert(
                    GrpcMethod::new("finance.v1.FinanceService", "AdjustAccountBalance"),
                );
            self.inner.unary(req, path, codec).await
        }
        pub async fn set_account_access(
            &mut self,
            request: impl tonic::IntoRequest<super::SetAccountAccessRequest>,
        ) -> std::result::Result<
            tonic::Response<super::SetAccountAccessResponse>,
            tonic::Status,
        > {
            self.inner
                .ready()
                .await
                .map_err(|e| {
                    tonic::Status::new(
                        tonic::Code::Unknown,
                        format!("Service was not ready: {}", e.into()),
                    )
                })?;
            let codec = tonic::codec::ProstCodec::default();
            let path = http::uri::PathAndQuery::from_static(
                "/finance.v1.FinanceService/SetAccountAccess",
            );
            let mut req = request.into_request();
            req.extensions_mut()
                .insert(
                    GrpcMethod::new("finance.v1.FinanceService", "SetAccountAccess"),
                );
            self.inner.unary(req, path, codec).await
        }
        pub async fn archive_account(
            &mut self,
            request: impl tonic::IntoRequest<super::ArchiveAccountRequest>,
        ) -> std::result::Result<
            tonic::Response<super::ArchiveAccountResponse>,
            tonic::Status,
        > {
            self.inner
                .ready()
                .await
                .map_err(|e| {
                    tonic::Status::new(
                        tonic::Code::Unknown,
                        format!("Service was not ready: {}", e.into()),
                    )
                })?;
            let codec = tonic::codec::ProstCodec::default();
            let path = http::uri::PathAndQuery::from_static(
                "/finance.v1.FinanceService/ArchiveAccount",
            );
            let mut req = request.into_request();
            req.extensions_mut()
                .insert(GrpcMethod::new("finance.v1.FinanceService", "ArchiveAccount"));
            self.inner.unary(req, path, codec).await
        }
        pub async fn restore_account(
            &mut self,
            request: impl tonic::IntoRequest<super::RestoreAccountRequest>,
        ) -> std::result::Result<
            tonic::Response<super::RestoreAccountResponse>,
            tonic::Status,
        > {
            self.inner
                .ready()
                .await
                .map_err(|e| {
                    tonic::Status::new(
                        tonic::Code::Unknown,
                        format!("Service was not ready: {}", e.into()),
                    )
                })?;
            let codec = tonic::codec::ProstCodec::default();
            let path = http::uri::PathAndQuery::from_static(
                "/finance.v1.FinanceService/RestoreAccount",
            );
            let mut req = request.into_request();
            req.extensions_mut()
                .insert(GrpcMethod::new("finance.v1.FinanceService", "RestoreAccount"));
            self.inner.unary(req, path, codec).await
        }
        pub async fn delete_account(
            &mut self,
            request: impl tonic::IntoRequest<super::DeleteAccountRequest>,
        ) -> std::result::Result<
            tonic::Response<super::DeleteAccountResponse>,
            tonic::Status,
        > {
            self.inner
                .ready()
                .await
                .map_err(|e| {
                    tonic::Status::new(
                        tonic::Code::Unknown,
                        format!("Service was not ready: {}", e.into()),
                    )
                })?;
            let codec = tonic::codec::ProstCodec::default();
            let path = http::uri::PathAndQuery::from_static(
                "/finance.v1.FinanceService/DeleteAccount",
            );
            let mut req = request.into_request();
            req.extensions_mut()
                .insert(GrpcMethod::new("finance.v1.FinanceService", "DeleteAccount"));
            self.inner.unary(req, path, codec).await
        }
        pub async fn create_category(
            &mut self,
            request: impl tonic::IntoRequest<super::CreateCategoryRequest>,
        ) -> std::result::Result<
            tonic::Response<super::CreateCategoryResponse>,
            tonic::Status,
        > {
            self.inner
                .ready()
                .await
                .map_err(|e| {
                    tonic::Status::new(
                        tonic::Code::Unknown,
                        format!("Service was not ready: {}", e.into()),
                    )
                })?;
            let codec = tonic::codec::ProstCodec::default();
            let path = http::uri::PathAndQuery::from_static(
                "/finance.v1.FinanceService/CreateCategory",
            );
            let mut req = request.into_request();
            req.extensions_mut()
                .insert(GrpcMethod::new("finance.v1.FinanceService", "CreateCategory"));
            self.inner.unary(req, path, codec).await
        }
        pub async fn update_category(
            &mut self,
            request: impl tonic::IntoRequest<super::UpdateCategoryRequest>,
        ) -> std::result::Result<
            tonic::Response<super::UpdateCategoryResponse>,
            tonic::Status,
        > {
            self.inner
                .ready()
                .await
                .map_err(|e| {
                    tonic::Status::new(
                        tonic::Code::Unknown,
                        format!("Service was not ready: {}", e.into()),
                    )
                })?;
            let codec = tonic::codec::ProstCodec::default();
            let path = http::uri::PathAndQuery::from_static(
                "/finance.v1.FinanceService/UpdateCategory",
            );
            let mut req = request.into_request();
            req.extensions_mut()
                .insert(GrpcMethod::new("finance.v1.FinanceService", "UpdateCategory"));
            self.inner.unary(req, path, codec).await
        }
        pub async fn archive_category(
            &mut self,
            request: impl tonic::IntoRequest<super::ArchiveCategoryRequest>,
        ) -> std::result::Result<
            tonic::Response<super::ArchiveCategoryResponse>,
            tonic::Status,
        > {
            self.inner
                .ready()
                .await
                .map_err(|e| {
                    tonic::Status::new(
                        tonic::Code::Unknown,
                        format!("Service was not ready: {}", e.into()),
                    )
                })?;
            let codec = tonic::codec::ProstCodec::default();
            let path = http::uri::PathAndQuery::from_static(
                "/finance.v1.FinanceService/ArchiveCategory",
            );
            let mut req = request.into_request();
            req.extensions_mut()
                .insert(GrpcMethod::new("finance.v1.FinanceService", "ArchiveCategory"));
            self.inner.unary(req, path, codec).await
        }
        pub async fn restore_category(
            &mut self,
            request: impl tonic::IntoRequest<super::RestoreCategoryRequest>,
        ) -> std::result::Result<
            tonic::Response<super::RestoreCategoryResponse>,
            tonic::Status,
        > {
            self.inner
                .ready()
                .await
                .map_err(|e| {
                    tonic::Status::new(
                        tonic::Code::Unknown,
                        format!("Service was not ready: {}", e.into()),
                    )
                })?;
            let codec = tonic::codec::ProstCodec::default();
            let path = http::uri::PathAndQuery::from_static(
                "/finance.v1.FinanceService/RestoreCategory",
            );
            let mut req = request.into_request();
            req.extensions_mut()
                .insert(GrpcMethod::new("finance.v1.FinanceService", "RestoreCategory"));
            self.inner.unary(req, path, codec).await
        }
        pub async fn delete_category(
            &mut self,
            request: impl tonic::IntoRequest<super::DeleteCategoryRequest>,
        ) -> std::result::Result<
            tonic::Response<super::DeleteCategoryResponse>,
            tonic::Status,
        > {
            self.inner
                .ready()
                .await
                .map_err(|e| {
                    tonic::Status::new(
                        tonic::Code::Unknown,
                        format!("Service was not ready: {}", e.into()),
                    )
                })?;
            let codec = tonic::codec::ProstCodec::default();
            let path = http::uri::PathAndQuery::from_static(
                "/finance.v1.FinanceService/DeleteCategory",
            );
            let mut req = request.into_request();
            req.extensions_mut()
                .insert(GrpcMethod::new("finance.v1.FinanceService", "DeleteCategory"));
            self.inner.unary(req, path, codec).await
        }
        pub async fn reassign_category(
            &mut self,
            request: impl tonic::IntoRequest<super::ReassignCategoryRequest>,
        ) -> std::result::Result<
            tonic::Response<super::ReassignCategoryResponse>,
            tonic::Status,
        > {
            self.inner
                .ready()
                .await
                .map_err(|e| {
                    tonic::Status::new(
                        tonic::Code::Unknown,
                        format!("Service was not ready: {}", e.into()),
                    )
                })?;
            let codec = tonic::codec::ProstCodec::default();
            let path = http::uri::PathAndQuery::from_static(
                "/finance.v1.FinanceService/ReassignCategory",
            );
            let mut req = request.into_request();
            req.extensions_mut()
                .insert(
                    GrpcMethod::new("finance.v1.FinanceService", "ReassignCategory"),
                );
            self.inner.unary(req, path, codec).await
        }
        pub async fn preview_account_move(
            &mut self,
            request: impl tonic::IntoRequest<super::PreviewAccountMoveRequest>,
        ) -> std::result::Result<
            tonic::Response<super::PreviewAccountMoveResponse>,
            tonic::Status,
        > {
            self.inner
                .ready()
                .await
                .map_err(|e| {
                    tonic::Status::new(
                        tonic::Code::Unknown,
                        format!("Service was not ready: {}", e.into()),
                    )
                })?;
            let codec = tonic::codec::ProstCodec::default();
            let path = http::uri::PathAndQuery::from_static(
                "/finance.v1.FinanceService/PreviewAccountMove",
            );
            let mut req = request.into_request();
            req.extensions_mut()
                .insert(
                    GrpcMethod::new("finance.v1.FinanceService", "PreviewAccountMove"),
                );
            self.inner.unary(req, path, codec).await
        }
        pub async fn move_accounts(
            &mut self,
            request: impl tonic::IntoRequest<super::MoveAccountsRequest>,
        ) -> std::result::Result<
            tonic::Response<super::MoveAccountsResponse>,
            tonic::Status,
        > {
            self.inner
                .ready()
                .await
                .map_err(|e| {
                    tonic::Status::new(
                        tonic::Code::Unknown,
                        format!("Service was not ready: {}", e.into()),
                    )
                })?;
            let codec = tonic::codec::ProstCodec::default();
            let path = http::uri::PathAndQuery::from_static(
                "/finance.v1.FinanceService/MoveAccounts",
            );
            let mut req = request.into_request();
            req.extensions_mut()
                .insert(GrpcMethod::new("finance.v1.FinanceService", "MoveAccounts"));
            self.inner.unary(req, path, codec).await
        }
        pub async fn create_transaction(
            &mut self,
            request: impl tonic::IntoRequest<super::CreateTransactionRequest>,
        ) -> std::result::Result<
            tonic::Response<super::CreateTransactionResponse>,
            tonic::Status,
        > {
            self.inner
                .ready()
                .await
                .map_err(|e| {
                    tonic::Status::new(
                        tonic::Code::Unknown,
                        format!("Service was not ready: {}", e.into()),
                    )
                })?;
            let codec = tonic::codec::ProstCodec::default();
            let path = http::uri::PathAndQuery::from_static(
                "/finance.v1.FinanceService/CreateTransaction",
            );
            let mut req = request.into_request();
            req.extensions_mut()
                .insert(
                    GrpcMethod::new("finance.v1.FinanceService", "CreateTransaction"),
                );
            self.inner.unary(req, path, codec).await
        }
        pub async fn update_transaction(
            &mut self,
            request: impl tonic::IntoRequest<super::UpdateTransactionRequest>,
        ) -> std::result::Result<
            tonic::Response<super::UpdateTransactionResponse>,
            tonic::Status,
        > {
            self.inner
                .ready()
                .await
                .map_err(|e| {
                    tonic::Status::new(
                        tonic::Code::Unknown,
                        format!("Service was not ready: {}", e.into()),
                    )
                })?;
            let codec = tonic::codec::ProstCodec::default();
            let path = http::uri::PathAndQuery::from_static(
                "/finance.v1.FinanceService/UpdateTransaction",
            );
            let mut req = request.into_request();
            req.extensions_mut()
                .insert(
                    GrpcMethod::new("finance.v1.FinanceService", "UpdateTransaction"),
                );
            self.inner.unary(req, path, codec).await
        }
        pub async fn list_transaction_events(
            &mut self,
            request: impl tonic::IntoRequest<super::ListTransactionEventsRequest>,
        ) -> std::result::Result<
            tonic::Response<super::ListTransactionEventsResponse>,
            tonic::Status,
        > {
            self.inner
                .ready()
                .await
                .map_err(|e| {
                    tonic::Status::new(
                        tonic::Code::Unknown,
                        format!("Service was not ready: {}", e.into()),
                    )
                })?;
            let codec = tonic::codec::ProstCodec::default();
            let path = http::uri::PathAndQuery::from_static(
                "/finance.v1.FinanceService/ListTransactionEvents",
            );
            let mut req = request.into_request();
            req.extensions_mut()
                .insert(
                    GrpcMethod::new("finance.v1.FinanceService", "ListTransactionEvents"),
                );
            self.inner.unary(req, path, codec).await
        }
        pub async fn list_transactions_by_source(
            &mut self,
            request: impl tonic::IntoRequest<super::ListTransactionsBySourceRequest>,
        ) -> std::result::Result<
            tonic::Response<super::ListTransactionsBySourceResponse>,
            tonic::Status,
        > {
            self.inner
                .ready()
                .await
                .map_err(|e| {
                    tonic::Status::new(
                        tonic::Code::Unknown,
                        format!("Service was not ready: {}", e.into()),
                    )
                })?;
            let codec = tonic::codec::ProstCodec::default();
            let path = http::uri::PathAndQuery::from_static(
                "/finance.v1.FinanceService/ListTransactionsBySource",
            );
            let mut req = request.into_request();
            req.extensions_mut()
                .insert(
                    GrpcMethod::new(
                        "finance.v1.FinanceService",
                        "ListTransactionsBySource",
                    ),
                );
            self.inner.unary(req, path, codec).await
        }
        pub async fn reset_workspace_data(
            &mut self,
            request: impl tonic::IntoRequest<super::ResetWorkspaceDataRequest>,
        ) -> std::result::Result<
            tonic::Response<super::ResetWorkspaceDataResponse>,
            tonic::Status,
        > {
            self.inner
                .ready()
                .await
                .map_err(|e| {
                    tonic::Status::new(
                        tonic::Code::Unknown,
                        format!("Service was not ready: {}", e.into()),
                    )
                })?;
            let codec = tonic::codec::ProstCodec::default();
            let path = http::uri::PathAndQuery::from_static(
                "/finance.v1.FinanceService/ResetWorkspaceData",
            );
            let mut req = request.into_request();
            req.extensions_mut()
                .insert(
                    GrpcMethod::new("finance.v1.FinanceService", "ResetWorkspaceData"),
                );
            self.inner.unary(req, path, codec).await
        }
        pub async fn delete_transaction(
            &mut self,
            request: impl tonic::IntoRequest<super::DeleteTransactionRequest>,
        ) -> std::result::Result<
            tonic::Response<super::DeleteTransactionResponse>,
            tonic::Status,
        > {
            self.inner
                .ready()
                .await
                .map_err(|e| {
                    tonic::Status::new(
                        tonic::Code::Unknown,
                        format!("Service was not ready: {}", e.into()),
                    )
                })?;
            let codec = tonic::codec::ProstCodec::default();
            let path = http::uri::PathAndQuery::from_static(
                "/finance.v1.FinanceService/DeleteTransaction",
            );
            let mut req = request.into_request();
            req.extensions_mut()
                .insert(
                    GrpcMethod::new("finance.v1.FinanceService", "DeleteTransaction"),
                );
            self.inner.unary(req, path, codec).await
        }
        pub async fn undo_delete_transaction(
            &mut self,
            request: impl tonic::IntoRequest<super::UndoDeleteTransactionRequest>,
        ) -> std::result::Result<
            tonic::Response<super::UndoDeleteTransactionResponse>,
            tonic::Status,
        > {
            self.inner
                .ready()
                .await
                .map_err(|e| {
                    tonic::Status::new(
                        tonic::Code::Unknown,
                        format!("Service was not ready: {}", e.into()),
                    )
                })?;
            let codec = tonic::codec::ProstCodec::default();
            let path = http::uri::PathAndQuery::from_static(
                "/finance.v1.FinanceService/UndoDeleteTransaction",
            );
            let mut req = request.into_request();
            req.extensions_mut()
                .insert(
                    GrpcMethod::new("finance.v1.FinanceService", "UndoDeleteTransaction"),
                );
            self.inner.unary(req, path, codec).await
        }
        pub async fn complete_transaction(
            &mut self,
            request: impl tonic::IntoRequest<super::CompleteTransactionRequest>,
        ) -> std::result::Result<
            tonic::Response<super::CompleteTransactionResponse>,
            tonic::Status,
        > {
            self.inner
                .ready()
                .await
                .map_err(|e| {
                    tonic::Status::new(
                        tonic::Code::Unknown,
                        format!("Service was not ready: {}", e.into()),
                    )
                })?;
            let codec = tonic::codec::ProstCodec::default();
            let path = http::uri::PathAndQuery::from_static(
                "/finance.v1.FinanceService/CompleteTransaction",
            );
            let mut req = request.into_request();
            req.extensions_mut()
                .insert(
                    GrpcMethod::new("finance.v1.FinanceService", "CompleteTransaction"),
                );
            self.inner.unary(req, path, codec).await
        }
        pub async fn create_refund(
            &mut self,
            request: impl tonic::IntoRequest<super::CreateRefundRequest>,
        ) -> std::result::Result<
            tonic::Response<super::CreateRefundResponse>,
            tonic::Status,
        > {
            self.inner
                .ready()
                .await
                .map_err(|e| {
                    tonic::Status::new(
                        tonic::Code::Unknown,
                        format!("Service was not ready: {}", e.into()),
                    )
                })?;
            let codec = tonic::codec::ProstCodec::default();
            let path = http::uri::PathAndQuery::from_static(
                "/finance.v1.FinanceService/CreateRefund",
            );
            let mut req = request.into_request();
            req.extensions_mut()
                .insert(GrpcMethod::new("finance.v1.FinanceService", "CreateRefund"));
            self.inner.unary(req, path, codec).await
        }
        pub async fn create_transfer(
            &mut self,
            request: impl tonic::IntoRequest<super::CreateTransferRequest>,
        ) -> std::result::Result<
            tonic::Response<super::CreateTransferResponse>,
            tonic::Status,
        > {
            self.inner
                .ready()
                .await
                .map_err(|e| {
                    tonic::Status::new(
                        tonic::Code::Unknown,
                        format!("Service was not ready: {}", e.into()),
                    )
                })?;
            let codec = tonic::codec::ProstCodec::default();
            let path = http::uri::PathAndQuery::from_static(
                "/finance.v1.FinanceService/CreateTransfer",
            );
            let mut req = request.into_request();
            req.extensions_mut()
                .insert(GrpcMethod::new("finance.v1.FinanceService", "CreateTransfer"));
            self.inner.unary(req, path, codec).await
        }
        pub async fn update_transfer(
            &mut self,
            request: impl tonic::IntoRequest<super::UpdateTransferRequest>,
        ) -> std::result::Result<
            tonic::Response<super::UpdateTransferResponse>,
            tonic::Status,
        > {
            self.inner
                .ready()
                .await
                .map_err(|e| {
                    tonic::Status::new(
                        tonic::Code::Unknown,
                        format!("Service was not ready: {}", e.into()),
                    )
                })?;
            let codec = tonic::codec::ProstCodec::default();
            let path = http::uri::PathAndQuery::from_static(
                "/finance.v1.FinanceService/UpdateTransfer",
            );
            let mut req = request.into_request();
            req.extensions_mut()
                .insert(GrpcMethod::new("finance.v1.FinanceService", "UpdateTransfer"));
            self.inner.unary(req, path, codec).await
        }
        pub async fn delete_transfer(
            &mut self,
            request: impl tonic::IntoRequest<super::DeleteTransferRequest>,
        ) -> std::result::Result<
            tonic::Response<super::DeleteTransferResponse>,
            tonic::Status,
        > {
            self.inner
                .ready()
                .await
                .map_err(|e| {
                    tonic::Status::new(
                        tonic::Code::Unknown,
                        format!("Service was not ready: {}", e.into()),
                    )
                })?;
            let codec = tonic::codec::ProstCodec::default();
            let path = http::uri::PathAndQuery::from_static(
                "/finance.v1.FinanceService/DeleteTransfer",
            );
            let mut req = request.into_request();
            req.extensions_mut()
                .insert(GrpcMethod::new("finance.v1.FinanceService", "DeleteTransfer"));
            self.inner.unary(req, path, codec).await
        }
        pub async fn undo_delete_transfer(
            &mut self,
            request: impl tonic::IntoRequest<super::UndoDeleteTransferRequest>,
        ) -> std::result::Result<
            tonic::Response<super::UndoDeleteTransferResponse>,
            tonic::Status,
        > {
            self.inner
                .ready()
                .await
                .map_err(|e| {
                    tonic::Status::new(
                        tonic::Code::Unknown,
                        format!("Service was not ready: {}", e.into()),
                    )
                })?;
            let codec = tonic::codec::ProstCodec::default();
            let path = http::uri::PathAndQuery::from_static(
                "/finance.v1.FinanceService/UndoDeleteTransfer",
            );
            let mut req = request.into_request();
            req.extensions_mut()
                .insert(
                    GrpcMethod::new("finance.v1.FinanceService", "UndoDeleteTransfer"),
                );
            self.inner.unary(req, path, codec).await
        }
        pub async fn set_workspace_budget(
            &mut self,
            request: impl tonic::IntoRequest<super::SetWorkspaceBudgetRequest>,
        ) -> std::result::Result<
            tonic::Response<super::SetWorkspaceBudgetResponse>,
            tonic::Status,
        > {
            self.inner
                .ready()
                .await
                .map_err(|e| {
                    tonic::Status::new(
                        tonic::Code::Unknown,
                        format!("Service was not ready: {}", e.into()),
                    )
                })?;
            let codec = tonic::codec::ProstCodec::default();
            let path = http::uri::PathAndQuery::from_static(
                "/finance.v1.FinanceService/SetWorkspaceBudget",
            );
            let mut req = request.into_request();
            req.extensions_mut()
                .insert(
                    GrpcMethod::new("finance.v1.FinanceService", "SetWorkspaceBudget"),
                );
            self.inner.unary(req, path, codec).await
        }
        pub async fn set_category_budget(
            &mut self,
            request: impl tonic::IntoRequest<super::SetCategoryBudgetRequest>,
        ) -> std::result::Result<
            tonic::Response<super::SetCategoryBudgetResponse>,
            tonic::Status,
        > {
            self.inner
                .ready()
                .await
                .map_err(|e| {
                    tonic::Status::new(
                        tonic::Code::Unknown,
                        format!("Service was not ready: {}", e.into()),
                    )
                })?;
            let codec = tonic::codec::ProstCodec::default();
            let path = http::uri::PathAndQuery::from_static(
                "/finance.v1.FinanceService/SetCategoryBudget",
            );
            let mut req = request.into_request();
            req.extensions_mut()
                .insert(
                    GrpcMethod::new("finance.v1.FinanceService", "SetCategoryBudget"),
                );
            self.inner.unary(req, path, codec).await
        }
        pub async fn clear_budget(
            &mut self,
            request: impl tonic::IntoRequest<super::ClearBudgetRequest>,
        ) -> std::result::Result<
            tonic::Response<super::ClearBudgetResponse>,
            tonic::Status,
        > {
            self.inner
                .ready()
                .await
                .map_err(|e| {
                    tonic::Status::new(
                        tonic::Code::Unknown,
                        format!("Service was not ready: {}", e.into()),
                    )
                })?;
            let codec = tonic::codec::ProstCodec::default();
            let path = http::uri::PathAndQuery::from_static(
                "/finance.v1.FinanceService/ClearBudget",
            );
            let mut req = request.into_request();
            req.extensions_mut()
                .insert(GrpcMethod::new("finance.v1.FinanceService", "ClearBudget"));
            self.inner.unary(req, path, codec).await
        }
        pub async fn create_debt(
            &mut self,
            request: impl tonic::IntoRequest<super::CreateDebtRequest>,
        ) -> std::result::Result<
            tonic::Response<super::CreateDebtResponse>,
            tonic::Status,
        > {
            self.inner
                .ready()
                .await
                .map_err(|e| {
                    tonic::Status::new(
                        tonic::Code::Unknown,
                        format!("Service was not ready: {}", e.into()),
                    )
                })?;
            let codec = tonic::codec::ProstCodec::default();
            let path = http::uri::PathAndQuery::from_static(
                "/finance.v1.FinanceService/CreateDebt",
            );
            let mut req = request.into_request();
            req.extensions_mut()
                .insert(GrpcMethod::new("finance.v1.FinanceService", "CreateDebt"));
            self.inner.unary(req, path, codec).await
        }
        pub async fn update_debt(
            &mut self,
            request: impl tonic::IntoRequest<super::UpdateDebtRequest>,
        ) -> std::result::Result<
            tonic::Response<super::UpdateDebtResponse>,
            tonic::Status,
        > {
            self.inner
                .ready()
                .await
                .map_err(|e| {
                    tonic::Status::new(
                        tonic::Code::Unknown,
                        format!("Service was not ready: {}", e.into()),
                    )
                })?;
            let codec = tonic::codec::ProstCodec::default();
            let path = http::uri::PathAndQuery::from_static(
                "/finance.v1.FinanceService/UpdateDebt",
            );
            let mut req = request.into_request();
            req.extensions_mut()
                .insert(GrpcMethod::new("finance.v1.FinanceService", "UpdateDebt"));
            self.inner.unary(req, path, codec).await
        }
        pub async fn void_debt(
            &mut self,
            request: impl tonic::IntoRequest<super::VoidDebtRequest>,
        ) -> std::result::Result<
            tonic::Response<super::VoidDebtResponse>,
            tonic::Status,
        > {
            self.inner
                .ready()
                .await
                .map_err(|e| {
                    tonic::Status::new(
                        tonic::Code::Unknown,
                        format!("Service was not ready: {}", e.into()),
                    )
                })?;
            let codec = tonic::codec::ProstCodec::default();
            let path = http::uri::PathAndQuery::from_static(
                "/finance.v1.FinanceService/VoidDebt",
            );
            let mut req = request.into_request();
            req.extensions_mut()
                .insert(GrpcMethod::new("finance.v1.FinanceService", "VoidDebt"));
            self.inner.unary(req, path, codec).await
        }
        pub async fn undo_void_debt(
            &mut self,
            request: impl tonic::IntoRequest<super::UndoVoidDebtRequest>,
        ) -> std::result::Result<
            tonic::Response<super::UndoVoidDebtResponse>,
            tonic::Status,
        > {
            self.inner
                .ready()
                .await
                .map_err(|e| {
                    tonic::Status::new(
                        tonic::Code::Unknown,
                        format!("Service was not ready: {}", e.into()),
                    )
                })?;
            let codec = tonic::codec::ProstCodec::default();
            let path = http::uri::PathAndQuery::from_static(
                "/finance.v1.FinanceService/UndoVoidDebt",
            );
            let mut req = request.into_request();
            req.extensions_mut()
                .insert(GrpcMethod::new("finance.v1.FinanceService", "UndoVoidDebt"));
            self.inner.unary(req, path, codec).await
        }
        pub async fn record_debt_payment(
            &mut self,
            request: impl tonic::IntoRequest<super::RecordDebtPaymentRequest>,
        ) -> std::result::Result<
            tonic::Response<super::RecordDebtPaymentResponse>,
            tonic::Status,
        > {
            self.inner
                .ready()
                .await
                .map_err(|e| {
                    tonic::Status::new(
                        tonic::Code::Unknown,
                        format!("Service was not ready: {}", e.into()),
                    )
                })?;
            let codec = tonic::codec::ProstCodec::default();
            let path = http::uri::PathAndQuery::from_static(
                "/finance.v1.FinanceService/RecordDebtPayment",
            );
            let mut req = request.into_request();
            req.extensions_mut()
                .insert(
                    GrpcMethod::new("finance.v1.FinanceService", "RecordDebtPayment"),
                );
            self.inner.unary(req, path, codec).await
        }
        pub async fn void_debt_payment(
            &mut self,
            request: impl tonic::IntoRequest<super::VoidDebtPaymentRequest>,
        ) -> std::result::Result<
            tonic::Response<super::VoidDebtPaymentResponse>,
            tonic::Status,
        > {
            self.inner
                .ready()
                .await
                .map_err(|e| {
                    tonic::Status::new(
                        tonic::Code::Unknown,
                        format!("Service was not ready: {}", e.into()),
                    )
                })?;
            let codec = tonic::codec::ProstCodec::default();
            let path = http::uri::PathAndQuery::from_static(
                "/finance.v1.FinanceService/VoidDebtPayment",
            );
            let mut req = request.into_request();
            req.extensions_mut()
                .insert(GrpcMethod::new("finance.v1.FinanceService", "VoidDebtPayment"));
            self.inner.unary(req, path, codec).await
        }
        pub async fn undo_void_debt_payment(
            &mut self,
            request: impl tonic::IntoRequest<super::UndoVoidDebtPaymentRequest>,
        ) -> std::result::Result<
            tonic::Response<super::UndoVoidDebtPaymentResponse>,
            tonic::Status,
        > {
            self.inner
                .ready()
                .await
                .map_err(|e| {
                    tonic::Status::new(
                        tonic::Code::Unknown,
                        format!("Service was not ready: {}", e.into()),
                    )
                })?;
            let codec = tonic::codec::ProstCodec::default();
            let path = http::uri::PathAndQuery::from_static(
                "/finance.v1.FinanceService/UndoVoidDebtPayment",
            );
            let mut req = request.into_request();
            req.extensions_mut()
                .insert(
                    GrpcMethod::new("finance.v1.FinanceService", "UndoVoidDebtPayment"),
                );
            self.inner.unary(req, path, codec).await
        }
        pub async fn adjust_debt(
            &mut self,
            request: impl tonic::IntoRequest<super::AdjustDebtRequest>,
        ) -> std::result::Result<
            tonic::Response<super::AdjustDebtResponse>,
            tonic::Status,
        > {
            self.inner
                .ready()
                .await
                .map_err(|e| {
                    tonic::Status::new(
                        tonic::Code::Unknown,
                        format!("Service was not ready: {}", e.into()),
                    )
                })?;
            let codec = tonic::codec::ProstCodec::default();
            let path = http::uri::PathAndQuery::from_static(
                "/finance.v1.FinanceService/AdjustDebt",
            );
            let mut req = request.into_request();
            req.extensions_mut()
                .insert(GrpcMethod::new("finance.v1.FinanceService", "AdjustDebt"));
            self.inner.unary(req, path, codec).await
        }
        pub async fn convert_debt_to_loan(
            &mut self,
            request: impl tonic::IntoRequest<super::ConvertDebtToLoanRequest>,
        ) -> std::result::Result<
            tonic::Response<super::ConvertDebtToLoanResponse>,
            tonic::Status,
        > {
            self.inner
                .ready()
                .await
                .map_err(|e| {
                    tonic::Status::new(
                        tonic::Code::Unknown,
                        format!("Service was not ready: {}", e.into()),
                    )
                })?;
            let codec = tonic::codec::ProstCodec::default();
            let path = http::uri::PathAndQuery::from_static(
                "/finance.v1.FinanceService/ConvertDebtToLoan",
            );
            let mut req = request.into_request();
            req.extensions_mut()
                .insert(
                    GrpcMethod::new("finance.v1.FinanceService", "ConvertDebtToLoan"),
                );
            self.inner.unary(req, path, codec).await
        }
        pub async fn remove_debt_loan(
            &mut self,
            request: impl tonic::IntoRequest<super::RemoveDebtLoanRequest>,
        ) -> std::result::Result<
            tonic::Response<super::RemoveDebtLoanResponse>,
            tonic::Status,
        > {
            self.inner
                .ready()
                .await
                .map_err(|e| {
                    tonic::Status::new(
                        tonic::Code::Unknown,
                        format!("Service was not ready: {}", e.into()),
                    )
                })?;
            let codec = tonic::codec::ProstCodec::default();
            let path = http::uri::PathAndQuery::from_static(
                "/finance.v1.FinanceService/RemoveDebtLoan",
            );
            let mut req = request.into_request();
            req.extensions_mut()
                .insert(GrpcMethod::new("finance.v1.FinanceService", "RemoveDebtLoan"));
            self.inner.unary(req, path, codec).await
        }
        pub async fn set_debt_rate(
            &mut self,
            request: impl tonic::IntoRequest<super::SetDebtRateRequest>,
        ) -> std::result::Result<
            tonic::Response<super::SetDebtRateResponse>,
            tonic::Status,
        > {
            self.inner
                .ready()
                .await
                .map_err(|e| {
                    tonic::Status::new(
                        tonic::Code::Unknown,
                        format!("Service was not ready: {}", e.into()),
                    )
                })?;
            let codec = tonic::codec::ProstCodec::default();
            let path = http::uri::PathAndQuery::from_static(
                "/finance.v1.FinanceService/SetDebtRate",
            );
            let mut req = request.into_request();
            req.extensions_mut()
                .insert(GrpcMethod::new("finance.v1.FinanceService", "SetDebtRate"));
            self.inner.unary(req, path, codec).await
        }
        pub async fn delete_debt_rate(
            &mut self,
            request: impl tonic::IntoRequest<super::DeleteDebtRateRequest>,
        ) -> std::result::Result<
            tonic::Response<super::DeleteDebtRateResponse>,
            tonic::Status,
        > {
            self.inner
                .ready()
                .await
                .map_err(|e| {
                    tonic::Status::new(
                        tonic::Code::Unknown,
                        format!("Service was not ready: {}", e.into()),
                    )
                })?;
            let codec = tonic::codec::ProstCodec::default();
            let path = http::uri::PathAndQuery::from_static(
                "/finance.v1.FinanceService/DeleteDebtRate",
            );
            let mut req = request.into_request();
            req.extensions_mut()
                .insert(GrpcMethod::new("finance.v1.FinanceService", "DeleteDebtRate"));
            self.inner.unary(req, path, codec).await
        }
        pub async fn preview_debt_schedule(
            &mut self,
            request: impl tonic::IntoRequest<super::PreviewDebtScheduleRequest>,
        ) -> std::result::Result<
            tonic::Response<super::PreviewDebtScheduleResponse>,
            tonic::Status,
        > {
            self.inner
                .ready()
                .await
                .map_err(|e| {
                    tonic::Status::new(
                        tonic::Code::Unknown,
                        format!("Service was not ready: {}", e.into()),
                    )
                })?;
            let codec = tonic::codec::ProstCodec::default();
            let path = http::uri::PathAndQuery::from_static(
                "/finance.v1.FinanceService/PreviewDebtSchedule",
            );
            let mut req = request.into_request();
            req.extensions_mut()
                .insert(
                    GrpcMethod::new("finance.v1.FinanceService", "PreviewDebtSchedule"),
                );
            self.inner.unary(req, path, codec).await
        }
        pub async fn create_savings_goal(
            &mut self,
            request: impl tonic::IntoRequest<super::CreateSavingsGoalRequest>,
        ) -> std::result::Result<
            tonic::Response<super::CreateSavingsGoalResponse>,
            tonic::Status,
        > {
            self.inner
                .ready()
                .await
                .map_err(|e| {
                    tonic::Status::new(
                        tonic::Code::Unknown,
                        format!("Service was not ready: {}", e.into()),
                    )
                })?;
            let codec = tonic::codec::ProstCodec::default();
            let path = http::uri::PathAndQuery::from_static(
                "/finance.v1.FinanceService/CreateSavingsGoal",
            );
            let mut req = request.into_request();
            req.extensions_mut()
                .insert(
                    GrpcMethod::new("finance.v1.FinanceService", "CreateSavingsGoal"),
                );
            self.inner.unary(req, path, codec).await
        }
        pub async fn update_savings_goal(
            &mut self,
            request: impl tonic::IntoRequest<super::UpdateSavingsGoalRequest>,
        ) -> std::result::Result<
            tonic::Response<super::UpdateSavingsGoalResponse>,
            tonic::Status,
        > {
            self.inner
                .ready()
                .await
                .map_err(|e| {
                    tonic::Status::new(
                        tonic::Code::Unknown,
                        format!("Service was not ready: {}", e.into()),
                    )
                })?;
            let codec = tonic::codec::ProstCodec::default();
            let path = http::uri::PathAndQuery::from_static(
                "/finance.v1.FinanceService/UpdateSavingsGoal",
            );
            let mut req = request.into_request();
            req.extensions_mut()
                .insert(
                    GrpcMethod::new("finance.v1.FinanceService", "UpdateSavingsGoal"),
                );
            self.inner.unary(req, path, codec).await
        }
        pub async fn set_savings_goal_access(
            &mut self,
            request: impl tonic::IntoRequest<super::SetSavingsGoalAccessRequest>,
        ) -> std::result::Result<
            tonic::Response<super::SetSavingsGoalAccessResponse>,
            tonic::Status,
        > {
            self.inner
                .ready()
                .await
                .map_err(|e| {
                    tonic::Status::new(
                        tonic::Code::Unknown,
                        format!("Service was not ready: {}", e.into()),
                    )
                })?;
            let codec = tonic::codec::ProstCodec::default();
            let path = http::uri::PathAndQuery::from_static(
                "/finance.v1.FinanceService/SetSavingsGoalAccess",
            );
            let mut req = request.into_request();
            req.extensions_mut()
                .insert(
                    GrpcMethod::new("finance.v1.FinanceService", "SetSavingsGoalAccess"),
                );
            self.inner.unary(req, path, codec).await
        }
        pub async fn archive_savings_goal(
            &mut self,
            request: impl tonic::IntoRequest<super::ArchiveSavingsGoalRequest>,
        ) -> std::result::Result<
            tonic::Response<super::ArchiveSavingsGoalResponse>,
            tonic::Status,
        > {
            self.inner
                .ready()
                .await
                .map_err(|e| {
                    tonic::Status::new(
                        tonic::Code::Unknown,
                        format!("Service was not ready: {}", e.into()),
                    )
                })?;
            let codec = tonic::codec::ProstCodec::default();
            let path = http::uri::PathAndQuery::from_static(
                "/finance.v1.FinanceService/ArchiveSavingsGoal",
            );
            let mut req = request.into_request();
            req.extensions_mut()
                .insert(
                    GrpcMethod::new("finance.v1.FinanceService", "ArchiveSavingsGoal"),
                );
            self.inner.unary(req, path, codec).await
        }
        pub async fn restore_savings_goal(
            &mut self,
            request: impl tonic::IntoRequest<super::RestoreSavingsGoalRequest>,
        ) -> std::result::Result<
            tonic::Response<super::RestoreSavingsGoalResponse>,
            tonic::Status,
        > {
            self.inner
                .ready()
                .await
                .map_err(|e| {
                    tonic::Status::new(
                        tonic::Code::Unknown,
                        format!("Service was not ready: {}", e.into()),
                    )
                })?;
            let codec = tonic::codec::ProstCodec::default();
            let path = http::uri::PathAndQuery::from_static(
                "/finance.v1.FinanceService/RestoreSavingsGoal",
            );
            let mut req = request.into_request();
            req.extensions_mut()
                .insert(
                    GrpcMethod::new("finance.v1.FinanceService", "RestoreSavingsGoal"),
                );
            self.inner.unary(req, path, codec).await
        }
        pub async fn add_savings_contribution(
            &mut self,
            request: impl tonic::IntoRequest<super::AddSavingsContributionRequest>,
        ) -> std::result::Result<
            tonic::Response<super::AddSavingsContributionResponse>,
            tonic::Status,
        > {
            self.inner
                .ready()
                .await
                .map_err(|e| {
                    tonic::Status::new(
                        tonic::Code::Unknown,
                        format!("Service was not ready: {}", e.into()),
                    )
                })?;
            let codec = tonic::codec::ProstCodec::default();
            let path = http::uri::PathAndQuery::from_static(
                "/finance.v1.FinanceService/AddSavingsContribution",
            );
            let mut req = request.into_request();
            req.extensions_mut()
                .insert(
                    GrpcMethod::new(
                        "finance.v1.FinanceService",
                        "AddSavingsContribution",
                    ),
                );
            self.inner.unary(req, path, codec).await
        }
        pub async fn withdraw_savings(
            &mut self,
            request: impl tonic::IntoRequest<super::WithdrawSavingsRequest>,
        ) -> std::result::Result<
            tonic::Response<super::WithdrawSavingsResponse>,
            tonic::Status,
        > {
            self.inner
                .ready()
                .await
                .map_err(|e| {
                    tonic::Status::new(
                        tonic::Code::Unknown,
                        format!("Service was not ready: {}", e.into()),
                    )
                })?;
            let codec = tonic::codec::ProstCodec::default();
            let path = http::uri::PathAndQuery::from_static(
                "/finance.v1.FinanceService/WithdrawSavings",
            );
            let mut req = request.into_request();
            req.extensions_mut()
                .insert(GrpcMethod::new("finance.v1.FinanceService", "WithdrawSavings"));
            self.inner.unary(req, path, codec).await
        }
        pub async fn use_savings(
            &mut self,
            request: impl tonic::IntoRequest<super::UseSavingsRequest>,
        ) -> std::result::Result<
            tonic::Response<super::UseSavingsResponse>,
            tonic::Status,
        > {
            self.inner
                .ready()
                .await
                .map_err(|e| {
                    tonic::Status::new(
                        tonic::Code::Unknown,
                        format!("Service was not ready: {}", e.into()),
                    )
                })?;
            let codec = tonic::codec::ProstCodec::default();
            let path = http::uri::PathAndQuery::from_static(
                "/finance.v1.FinanceService/UseSavings",
            );
            let mut req = request.into_request();
            req.extensions_mut()
                .insert(GrpcMethod::new("finance.v1.FinanceService", "UseSavings"));
            self.inner.unary(req, path, codec).await
        }
        pub async fn mark_savings_goal_used(
            &mut self,
            request: impl tonic::IntoRequest<super::MarkSavingsGoalUsedRequest>,
        ) -> std::result::Result<
            tonic::Response<super::MarkSavingsGoalUsedResponse>,
            tonic::Status,
        > {
            self.inner
                .ready()
                .await
                .map_err(|e| {
                    tonic::Status::new(
                        tonic::Code::Unknown,
                        format!("Service was not ready: {}", e.into()),
                    )
                })?;
            let codec = tonic::codec::ProstCodec::default();
            let path = http::uri::PathAndQuery::from_static(
                "/finance.v1.FinanceService/MarkSavingsGoalUsed",
            );
            let mut req = request.into_request();
            req.extensions_mut()
                .insert(
                    GrpcMethod::new("finance.v1.FinanceService", "MarkSavingsGoalUsed"),
                );
            self.inner.unary(req, path, codec).await
        }
        pub async fn reopen_savings_goal(
            &mut self,
            request: impl tonic::IntoRequest<super::ReopenSavingsGoalRequest>,
        ) -> std::result::Result<
            tonic::Response<super::ReopenSavingsGoalResponse>,
            tonic::Status,
        > {
            self.inner
                .ready()
                .await
                .map_err(|e| {
                    tonic::Status::new(
                        tonic::Code::Unknown,
                        format!("Service was not ready: {}", e.into()),
                    )
                })?;
            let codec = tonic::codec::ProstCodec::default();
            let path = http::uri::PathAndQuery::from_static(
                "/finance.v1.FinanceService/ReopenSavingsGoal",
            );
            let mut req = request.into_request();
            req.extensions_mut()
                .insert(
                    GrpcMethod::new("finance.v1.FinanceService", "ReopenSavingsGoal"),
                );
            self.inner.unary(req, path, codec).await
        }
        pub async fn list_installment_plans(
            &mut self,
            request: impl tonic::IntoRequest<super::ListInstallmentPlansRequest>,
        ) -> std::result::Result<
            tonic::Response<super::ListInstallmentPlansResponse>,
            tonic::Status,
        > {
            self.inner
                .ready()
                .await
                .map_err(|e| {
                    tonic::Status::new(
                        tonic::Code::Unknown,
                        format!("Service was not ready: {}", e.into()),
                    )
                })?;
            let codec = tonic::codec::ProstCodec::default();
            let path = http::uri::PathAndQuery::from_static(
                "/finance.v1.FinanceService/ListInstallmentPlans",
            );
            let mut req = request.into_request();
            req.extensions_mut()
                .insert(
                    GrpcMethod::new("finance.v1.FinanceService", "ListInstallmentPlans"),
                );
            self.inner.unary(req, path, codec).await
        }
        pub async fn get_installment_plan(
            &mut self,
            request: impl tonic::IntoRequest<super::GetInstallmentPlanRequest>,
        ) -> std::result::Result<
            tonic::Response<super::GetInstallmentPlanResponse>,
            tonic::Status,
        > {
            self.inner
                .ready()
                .await
                .map_err(|e| {
                    tonic::Status::new(
                        tonic::Code::Unknown,
                        format!("Service was not ready: {}", e.into()),
                    )
                })?;
            let codec = tonic::codec::ProstCodec::default();
            let path = http::uri::PathAndQuery::from_static(
                "/finance.v1.FinanceService/GetInstallmentPlan",
            );
            let mut req = request.into_request();
            req.extensions_mut()
                .insert(
                    GrpcMethod::new("finance.v1.FinanceService", "GetInstallmentPlan"),
                );
            self.inner.unary(req, path, codec).await
        }
        pub async fn list_linkable_transfers(
            &mut self,
            request: impl tonic::IntoRequest<super::ListLinkableTransfersRequest>,
        ) -> std::result::Result<
            tonic::Response<super::ListLinkableTransfersResponse>,
            tonic::Status,
        > {
            self.inner
                .ready()
                .await
                .map_err(|e| {
                    tonic::Status::new(
                        tonic::Code::Unknown,
                        format!("Service was not ready: {}", e.into()),
                    )
                })?;
            let codec = tonic::codec::ProstCodec::default();
            let path = http::uri::PathAndQuery::from_static(
                "/finance.v1.FinanceService/ListLinkableTransfers",
            );
            let mut req = request.into_request();
            req.extensions_mut()
                .insert(
                    GrpcMethod::new("finance.v1.FinanceService", "ListLinkableTransfers"),
                );
            self.inner.unary(req, path, codec).await
        }
        pub async fn preview_installment_settlement(
            &mut self,
            request: impl tonic::IntoRequest<super::PreviewInstallmentSettlementRequest>,
        ) -> std::result::Result<
            tonic::Response<super::PreviewInstallmentSettlementResponse>,
            tonic::Status,
        > {
            self.inner
                .ready()
                .await
                .map_err(|e| {
                    tonic::Status::new(
                        tonic::Code::Unknown,
                        format!("Service was not ready: {}", e.into()),
                    )
                })?;
            let codec = tonic::codec::ProstCodec::default();
            let path = http::uri::PathAndQuery::from_static(
                "/finance.v1.FinanceService/PreviewInstallmentSettlement",
            );
            let mut req = request.into_request();
            req.extensions_mut()
                .insert(
                    GrpcMethod::new(
                        "finance.v1.FinanceService",
                        "PreviewInstallmentSettlement",
                    ),
                );
            self.inner.unary(req, path, codec).await
        }
        pub async fn create_installment_plan(
            &mut self,
            request: impl tonic::IntoRequest<super::CreateInstallmentPlanRequest>,
        ) -> std::result::Result<
            tonic::Response<super::CreateInstallmentPlanResponse>,
            tonic::Status,
        > {
            self.inner
                .ready()
                .await
                .map_err(|e| {
                    tonic::Status::new(
                        tonic::Code::Unknown,
                        format!("Service was not ready: {}", e.into()),
                    )
                })?;
            let codec = tonic::codec::ProstCodec::default();
            let path = http::uri::PathAndQuery::from_static(
                "/finance.v1.FinanceService/CreateInstallmentPlan",
            );
            let mut req = request.into_request();
            req.extensions_mut()
                .insert(
                    GrpcMethod::new("finance.v1.FinanceService", "CreateInstallmentPlan"),
                );
            self.inner.unary(req, path, codec).await
        }
        pub async fn update_installment_plan(
            &mut self,
            request: impl tonic::IntoRequest<super::UpdateInstallmentPlanRequest>,
        ) -> std::result::Result<
            tonic::Response<super::UpdateInstallmentPlanResponse>,
            tonic::Status,
        > {
            self.inner
                .ready()
                .await
                .map_err(|e| {
                    tonic::Status::new(
                        tonic::Code::Unknown,
                        format!("Service was not ready: {}", e.into()),
                    )
                })?;
            let codec = tonic::codec::ProstCodec::default();
            let path = http::uri::PathAndQuery::from_static(
                "/finance.v1.FinanceService/UpdateInstallmentPlan",
            );
            let mut req = request.into_request();
            req.extensions_mut()
                .insert(
                    GrpcMethod::new("finance.v1.FinanceService", "UpdateInstallmentPlan"),
                );
            self.inner.unary(req, path, codec).await
        }
        pub async fn cancel_installment_plan(
            &mut self,
            request: impl tonic::IntoRequest<super::CancelInstallmentPlanRequest>,
        ) -> std::result::Result<
            tonic::Response<super::CancelInstallmentPlanResponse>,
            tonic::Status,
        > {
            self.inner
                .ready()
                .await
                .map_err(|e| {
                    tonic::Status::new(
                        tonic::Code::Unknown,
                        format!("Service was not ready: {}", e.into()),
                    )
                })?;
            let codec = tonic::codec::ProstCodec::default();
            let path = http::uri::PathAndQuery::from_static(
                "/finance.v1.FinanceService/CancelInstallmentPlan",
            );
            let mut req = request.into_request();
            req.extensions_mut()
                .insert(
                    GrpcMethod::new("finance.v1.FinanceService", "CancelInstallmentPlan"),
                );
            self.inner.unary(req, path, codec).await
        }
        pub async fn mark_installment_charged(
            &mut self,
            request: impl tonic::IntoRequest<super::MarkInstallmentChargedRequest>,
        ) -> std::result::Result<
            tonic::Response<super::MarkInstallmentChargedResponse>,
            tonic::Status,
        > {
            self.inner
                .ready()
                .await
                .map_err(|e| {
                    tonic::Status::new(
                        tonic::Code::Unknown,
                        format!("Service was not ready: {}", e.into()),
                    )
                })?;
            let codec = tonic::codec::ProstCodec::default();
            let path = http::uri::PathAndQuery::from_static(
                "/finance.v1.FinanceService/MarkInstallmentCharged",
            );
            let mut req = request.into_request();
            req.extensions_mut()
                .insert(
                    GrpcMethod::new(
                        "finance.v1.FinanceService",
                        "MarkInstallmentCharged",
                    ),
                );
            self.inner.unary(req, path, codec).await
        }
        pub async fn record_installment_charge(
            &mut self,
            request: impl tonic::IntoRequest<super::RecordInstallmentChargeRequest>,
        ) -> std::result::Result<
            tonic::Response<super::RecordInstallmentChargeResponse>,
            tonic::Status,
        > {
            self.inner
                .ready()
                .await
                .map_err(|e| {
                    tonic::Status::new(
                        tonic::Code::Unknown,
                        format!("Service was not ready: {}", e.into()),
                    )
                })?;
            let codec = tonic::codec::ProstCodec::default();
            let path = http::uri::PathAndQuery::from_static(
                "/finance.v1.FinanceService/RecordInstallmentCharge",
            );
            let mut req = request.into_request();
            req.extensions_mut()
                .insert(
                    GrpcMethod::new(
                        "finance.v1.FinanceService",
                        "RecordInstallmentCharge",
                    ),
                );
            self.inner.unary(req, path, codec).await
        }
        pub async fn undo_installment_charge(
            &mut self,
            request: impl tonic::IntoRequest<super::UndoInstallmentChargeRequest>,
        ) -> std::result::Result<
            tonic::Response<super::UndoInstallmentChargeResponse>,
            tonic::Status,
        > {
            self.inner
                .ready()
                .await
                .map_err(|e| {
                    tonic::Status::new(
                        tonic::Code::Unknown,
                        format!("Service was not ready: {}", e.into()),
                    )
                })?;
            let codec = tonic::codec::ProstCodec::default();
            let path = http::uri::PathAndQuery::from_static(
                "/finance.v1.FinanceService/UndoInstallmentCharge",
            );
            let mut req = request.into_request();
            req.extensions_mut()
                .insert(
                    GrpcMethod::new("finance.v1.FinanceService", "UndoInstallmentCharge"),
                );
            self.inner.unary(req, path, codec).await
        }
        pub async fn record_installment_payment(
            &mut self,
            request: impl tonic::IntoRequest<super::RecordInstallmentPaymentRequest>,
        ) -> std::result::Result<
            tonic::Response<super::RecordInstallmentPaymentResponse>,
            tonic::Status,
        > {
            self.inner
                .ready()
                .await
                .map_err(|e| {
                    tonic::Status::new(
                        tonic::Code::Unknown,
                        format!("Service was not ready: {}", e.into()),
                    )
                })?;
            let codec = tonic::codec::ProstCodec::default();
            let path = http::uri::PathAndQuery::from_static(
                "/finance.v1.FinanceService/RecordInstallmentPayment",
            );
            let mut req = request.into_request();
            req.extensions_mut()
                .insert(
                    GrpcMethod::new(
                        "finance.v1.FinanceService",
                        "RecordInstallmentPayment",
                    ),
                );
            self.inner.unary(req, path, codec).await
        }
        pub async fn undo_installment_payment(
            &mut self,
            request: impl tonic::IntoRequest<super::UndoInstallmentPaymentRequest>,
        ) -> std::result::Result<
            tonic::Response<super::UndoInstallmentPaymentResponse>,
            tonic::Status,
        > {
            self.inner
                .ready()
                .await
                .map_err(|e| {
                    tonic::Status::new(
                        tonic::Code::Unknown,
                        format!("Service was not ready: {}", e.into()),
                    )
                })?;
            let codec = tonic::codec::ProstCodec::default();
            let path = http::uri::PathAndQuery::from_static(
                "/finance.v1.FinanceService/UndoInstallmentPayment",
            );
            let mut req = request.into_request();
            req.extensions_mut()
                .insert(
                    GrpcMethod::new(
                        "finance.v1.FinanceService",
                        "UndoInstallmentPayment",
                    ),
                );
            self.inner.unary(req, path, codec).await
        }
        pub async fn waive_installment(
            &mut self,
            request: impl tonic::IntoRequest<super::WaiveInstallmentRequest>,
        ) -> std::result::Result<
            tonic::Response<super::WaiveInstallmentResponse>,
            tonic::Status,
        > {
            self.inner
                .ready()
                .await
                .map_err(|e| {
                    tonic::Status::new(
                        tonic::Code::Unknown,
                        format!("Service was not ready: {}", e.into()),
                    )
                })?;
            let codec = tonic::codec::ProstCodec::default();
            let path = http::uri::PathAndQuery::from_static(
                "/finance.v1.FinanceService/WaiveInstallment",
            );
            let mut req = request.into_request();
            req.extensions_mut()
                .insert(
                    GrpcMethod::new("finance.v1.FinanceService", "WaiveInstallment"),
                );
            self.inner.unary(req, path, codec).await
        }
        pub async fn settle_installment_plan(
            &mut self,
            request: impl tonic::IntoRequest<super::SettleInstallmentPlanRequest>,
        ) -> std::result::Result<
            tonic::Response<super::SettleInstallmentPlanResponse>,
            tonic::Status,
        > {
            self.inner
                .ready()
                .await
                .map_err(|e| {
                    tonic::Status::new(
                        tonic::Code::Unknown,
                        format!("Service was not ready: {}", e.into()),
                    )
                })?;
            let codec = tonic::codec::ProstCodec::default();
            let path = http::uri::PathAndQuery::from_static(
                "/finance.v1.FinanceService/SettleInstallmentPlan",
            );
            let mut req = request.into_request();
            req.extensions_mut()
                .insert(
                    GrpcMethod::new("finance.v1.FinanceService", "SettleInstallmentPlan"),
                );
            self.inner.unary(req, path, codec).await
        }
        pub async fn undo_installment_settlement(
            &mut self,
            request: impl tonic::IntoRequest<super::UndoInstallmentSettlementRequest>,
        ) -> std::result::Result<
            tonic::Response<super::UndoInstallmentSettlementResponse>,
            tonic::Status,
        > {
            self.inner
                .ready()
                .await
                .map_err(|e| {
                    tonic::Status::new(
                        tonic::Code::Unknown,
                        format!("Service was not ready: {}", e.into()),
                    )
                })?;
            let codec = tonic::codec::ProstCodec::default();
            let path = http::uri::PathAndQuery::from_static(
                "/finance.v1.FinanceService/UndoInstallmentSettlement",
            );
            let mut req = request.into_request();
            req.extensions_mut()
                .insert(
                    GrpcMethod::new(
                        "finance.v1.FinanceService",
                        "UndoInstallmentSettlement",
                    ),
                );
            self.inner.unary(req, path, codec).await
        }
        pub async fn update_settings(
            &mut self,
            request: impl tonic::IntoRequest<super::UpdateSettingsRequest>,
        ) -> std::result::Result<
            tonic::Response<super::UpdateSettingsResponse>,
            tonic::Status,
        > {
            self.inner
                .ready()
                .await
                .map_err(|e| {
                    tonic::Status::new(
                        tonic::Code::Unknown,
                        format!("Service was not ready: {}", e.into()),
                    )
                })?;
            let codec = tonic::codec::ProstCodec::default();
            let path = http::uri::PathAndQuery::from_static(
                "/finance.v1.FinanceService/UpdateSettings",
            );
            let mut req = request.into_request();
            req.extensions_mut()
                .insert(GrpcMethod::new("finance.v1.FinanceService", "UpdateSettings"));
            self.inner.unary(req, path, codec).await
        }
        pub async fn set_interest_terms(
            &mut self,
            request: impl tonic::IntoRequest<super::SetInterestTermsRequest>,
        ) -> std::result::Result<
            tonic::Response<super::SetInterestTermsResponse>,
            tonic::Status,
        > {
            self.inner
                .ready()
                .await
                .map_err(|e| {
                    tonic::Status::new(
                        tonic::Code::Unknown,
                        format!("Service was not ready: {}", e.into()),
                    )
                })?;
            let codec = tonic::codec::ProstCodec::default();
            let path = http::uri::PathAndQuery::from_static(
                "/finance.v1.FinanceService/SetInterestTerms",
            );
            let mut req = request.into_request();
            req.extensions_mut()
                .insert(
                    GrpcMethod::new("finance.v1.FinanceService", "SetInterestTerms"),
                );
            self.inner.unary(req, path, codec).await
        }
        pub async fn list_interest_terms(
            &mut self,
            request: impl tonic::IntoRequest<super::ListInterestTermsRequest>,
        ) -> std::result::Result<
            tonic::Response<super::ListInterestTermsResponse>,
            tonic::Status,
        > {
            self.inner
                .ready()
                .await
                .map_err(|e| {
                    tonic::Status::new(
                        tonic::Code::Unknown,
                        format!("Service was not ready: {}", e.into()),
                    )
                })?;
            let codec = tonic::codec::ProstCodec::default();
            let path = http::uri::PathAndQuery::from_static(
                "/finance.v1.FinanceService/ListInterestTerms",
            );
            let mut req = request.into_request();
            req.extensions_mut()
                .insert(
                    GrpcMethod::new("finance.v1.FinanceService", "ListInterestTerms"),
                );
            self.inner.unary(req, path, codec).await
        }
        pub async fn cancel_scheduled_interest_terms(
            &mut self,
            request: impl tonic::IntoRequest<super::CancelScheduledInterestTermsRequest>,
        ) -> std::result::Result<
            tonic::Response<super::CancelScheduledInterestTermsResponse>,
            tonic::Status,
        > {
            self.inner
                .ready()
                .await
                .map_err(|e| {
                    tonic::Status::new(
                        tonic::Code::Unknown,
                        format!("Service was not ready: {}", e.into()),
                    )
                })?;
            let codec = tonic::codec::ProstCodec::default();
            let path = http::uri::PathAndQuery::from_static(
                "/finance.v1.FinanceService/CancelScheduledInterestTerms",
            );
            let mut req = request.into_request();
            req.extensions_mut()
                .insert(
                    GrpcMethod::new(
                        "finance.v1.FinanceService",
                        "CancelScheduledInterestTerms",
                    ),
                );
            self.inner.unary(req, path, codec).await
        }
        pub async fn record_interest_payment(
            &mut self,
            request: impl tonic::IntoRequest<super::RecordInterestPaymentRequest>,
        ) -> std::result::Result<
            tonic::Response<super::RecordInterestPaymentResponse>,
            tonic::Status,
        > {
            self.inner
                .ready()
                .await
                .map_err(|e| {
                    tonic::Status::new(
                        tonic::Code::Unknown,
                        format!("Service was not ready: {}", e.into()),
                    )
                })?;
            let codec = tonic::codec::ProstCodec::default();
            let path = http::uri::PathAndQuery::from_static(
                "/finance.v1.FinanceService/RecordInterestPayment",
            );
            let mut req = request.into_request();
            req.extensions_mut()
                .insert(
                    GrpcMethod::new("finance.v1.FinanceService", "RecordInterestPayment"),
                );
            self.inner.unary(req, path, codec).await
        }
        pub async fn get_interest_projection(
            &mut self,
            request: impl tonic::IntoRequest<super::GetInterestProjectionRequest>,
        ) -> std::result::Result<
            tonic::Response<super::GetInterestProjectionResponse>,
            tonic::Status,
        > {
            self.inner
                .ready()
                .await
                .map_err(|e| {
                    tonic::Status::new(
                        tonic::Code::Unknown,
                        format!("Service was not ready: {}", e.into()),
                    )
                })?;
            let codec = tonic::codec::ProstCodec::default();
            let path = http::uri::PathAndQuery::from_static(
                "/finance.v1.FinanceService/GetInterestProjection",
            );
            let mut req = request.into_request();
            req.extensions_mut()
                .insert(
                    GrpcMethod::new("finance.v1.FinanceService", "GetInterestProjection"),
                );
            self.inner.unary(req, path, codec).await
        }
        pub async fn get_interest_projections(
            &mut self,
            request: impl tonic::IntoRequest<super::GetInterestProjectionsRequest>,
        ) -> std::result::Result<
            tonic::Response<super::GetInterestProjectionsResponse>,
            tonic::Status,
        > {
            self.inner
                .ready()
                .await
                .map_err(|e| {
                    tonic::Status::new(
                        tonic::Code::Unknown,
                        format!("Service was not ready: {}", e.into()),
                    )
                })?;
            let codec = tonic::codec::ProstCodec::default();
            let path = http::uri::PathAndQuery::from_static(
                "/finance.v1.FinanceService/GetInterestProjections",
            );
            let mut req = request.into_request();
            req.extensions_mut()
                .insert(
                    GrpcMethod::new(
                        "finance.v1.FinanceService",
                        "GetInterestProjections",
                    ),
                );
            self.inner.unary(req, path, codec).await
        }
        pub async fn open_term_deposit(
            &mut self,
            request: impl tonic::IntoRequest<super::OpenTermDepositRequest>,
        ) -> std::result::Result<
            tonic::Response<super::OpenTermDepositResponse>,
            tonic::Status,
        > {
            self.inner
                .ready()
                .await
                .map_err(|e| {
                    tonic::Status::new(
                        tonic::Code::Unknown,
                        format!("Service was not ready: {}", e.into()),
                    )
                })?;
            let codec = tonic::codec::ProstCodec::default();
            let path = http::uri::PathAndQuery::from_static(
                "/finance.v1.FinanceService/OpenTermDeposit",
            );
            let mut req = request.into_request();
            req.extensions_mut()
                .insert(GrpcMethod::new("finance.v1.FinanceService", "OpenTermDeposit"));
            self.inner.unary(req, path, codec).await
        }
        pub async fn get_deposit_contract(
            &mut self,
            request: impl tonic::IntoRequest<super::GetDepositContractRequest>,
        ) -> std::result::Result<
            tonic::Response<super::GetDepositContractResponse>,
            tonic::Status,
        > {
            self.inner
                .ready()
                .await
                .map_err(|e| {
                    tonic::Status::new(
                        tonic::Code::Unknown,
                        format!("Service was not ready: {}", e.into()),
                    )
                })?;
            let codec = tonic::codec::ProstCodec::default();
            let path = http::uri::PathAndQuery::from_static(
                "/finance.v1.FinanceService/GetDepositContract",
            );
            let mut req = request.into_request();
            req.extensions_mut()
                .insert(
                    GrpcMethod::new("finance.v1.FinanceService", "GetDepositContract"),
                );
            self.inner.unary(req, path, codec).await
        }
        pub async fn list_deposit_contracts(
            &mut self,
            request: impl tonic::IntoRequest<super::ListDepositContractsRequest>,
        ) -> std::result::Result<
            tonic::Response<super::ListDepositContractsResponse>,
            tonic::Status,
        > {
            self.inner
                .ready()
                .await
                .map_err(|e| {
                    tonic::Status::new(
                        tonic::Code::Unknown,
                        format!("Service was not ready: {}", e.into()),
                    )
                })?;
            let codec = tonic::codec::ProstCodec::default();
            let path = http::uri::PathAndQuery::from_static(
                "/finance.v1.FinanceService/ListDepositContracts",
            );
            let mut req = request.into_request();
            req.extensions_mut()
                .insert(
                    GrpcMethod::new("finance.v1.FinanceService", "ListDepositContracts"),
                );
            self.inner.unary(req, path, codec).await
        }
        pub async fn correct_deposit_terms(
            &mut self,
            request: impl tonic::IntoRequest<super::CorrectDepositTermsRequest>,
        ) -> std::result::Result<
            tonic::Response<super::CorrectDepositTermsResponse>,
            tonic::Status,
        > {
            self.inner
                .ready()
                .await
                .map_err(|e| {
                    tonic::Status::new(
                        tonic::Code::Unknown,
                        format!("Service was not ready: {}", e.into()),
                    )
                })?;
            let codec = tonic::codec::ProstCodec::default();
            let path = http::uri::PathAndQuery::from_static(
                "/finance.v1.FinanceService/CorrectDepositTerms",
            );
            let mut req = request.into_request();
            req.extensions_mut()
                .insert(
                    GrpcMethod::new("finance.v1.FinanceService", "CorrectDepositTerms"),
                );
            self.inner.unary(req, path, codec).await
        }
        pub async fn set_deposit_auto_renew(
            &mut self,
            request: impl tonic::IntoRequest<super::SetDepositAutoRenewRequest>,
        ) -> std::result::Result<
            tonic::Response<super::SetDepositAutoRenewResponse>,
            tonic::Status,
        > {
            self.inner
                .ready()
                .await
                .map_err(|e| {
                    tonic::Status::new(
                        tonic::Code::Unknown,
                        format!("Service was not ready: {}", e.into()),
                    )
                })?;
            let codec = tonic::codec::ProstCodec::default();
            let path = http::uri::PathAndQuery::from_static(
                "/finance.v1.FinanceService/SetDepositAutoRenew",
            );
            let mut req = request.into_request();
            req.extensions_mut()
                .insert(
                    GrpcMethod::new("finance.v1.FinanceService", "SetDepositAutoRenew"),
                );
            self.inner.unary(req, path, codec).await
        }
        pub async fn settle_deposit_maturity(
            &mut self,
            request: impl tonic::IntoRequest<super::SettleDepositMaturityRequest>,
        ) -> std::result::Result<
            tonic::Response<super::SettleDepositMaturityResponse>,
            tonic::Status,
        > {
            self.inner
                .ready()
                .await
                .map_err(|e| {
                    tonic::Status::new(
                        tonic::Code::Unknown,
                        format!("Service was not ready: {}", e.into()),
                    )
                })?;
            let codec = tonic::codec::ProstCodec::default();
            let path = http::uri::PathAndQuery::from_static(
                "/finance.v1.FinanceService/SettleDepositMaturity",
            );
            let mut req = request.into_request();
            req.extensions_mut()
                .insert(
                    GrpcMethod::new("finance.v1.FinanceService", "SettleDepositMaturity"),
                );
            self.inner.unary(req, path, codec).await
        }
        pub async fn early_withdraw_term_deposit(
            &mut self,
            request: impl tonic::IntoRequest<super::EarlyWithdrawTermDepositRequest>,
        ) -> std::result::Result<
            tonic::Response<super::EarlyWithdrawTermDepositResponse>,
            tonic::Status,
        > {
            self.inner
                .ready()
                .await
                .map_err(|e| {
                    tonic::Status::new(
                        tonic::Code::Unknown,
                        format!("Service was not ready: {}", e.into()),
                    )
                })?;
            let codec = tonic::codec::ProstCodec::default();
            let path = http::uri::PathAndQuery::from_static(
                "/finance.v1.FinanceService/EarlyWithdrawTermDeposit",
            );
            let mut req = request.into_request();
            req.extensions_mut()
                .insert(
                    GrpcMethod::new(
                        "finance.v1.FinanceService",
                        "EarlyWithdrawTermDeposit",
                    ),
                );
            self.inner.unary(req, path, codec).await
        }
        pub async fn cancel_deposit_contract(
            &mut self,
            request: impl tonic::IntoRequest<super::CancelDepositContractRequest>,
        ) -> std::result::Result<
            tonic::Response<super::CancelDepositContractResponse>,
            tonic::Status,
        > {
            self.inner
                .ready()
                .await
                .map_err(|e| {
                    tonic::Status::new(
                        tonic::Code::Unknown,
                        format!("Service was not ready: {}", e.into()),
                    )
                })?;
            let codec = tonic::codec::ProstCodec::default();
            let path = http::uri::PathAndQuery::from_static(
                "/finance.v1.FinanceService/CancelDepositContract",
            );
            let mut req = request.into_request();
            req.extensions_mut()
                .insert(
                    GrpcMethod::new("finance.v1.FinanceService", "CancelDepositContract"),
                );
            self.inner.unary(req, path, codec).await
        }
        pub async fn list_renewal_proposals(
            &mut self,
            request: impl tonic::IntoRequest<super::ListRenewalProposalsRequest>,
        ) -> std::result::Result<
            tonic::Response<super::ListRenewalProposalsResponse>,
            tonic::Status,
        > {
            self.inner
                .ready()
                .await
                .map_err(|e| {
                    tonic::Status::new(
                        tonic::Code::Unknown,
                        format!("Service was not ready: {}", e.into()),
                    )
                })?;
            let codec = tonic::codec::ProstCodec::default();
            let path = http::uri::PathAndQuery::from_static(
                "/finance.v1.FinanceService/ListRenewalProposals",
            );
            let mut req = request.into_request();
            req.extensions_mut()
                .insert(
                    GrpcMethod::new("finance.v1.FinanceService", "ListRenewalProposals"),
                );
            self.inner.unary(req, path, codec).await
        }
        pub async fn dismiss_renewal_proposal(
            &mut self,
            request: impl tonic::IntoRequest<super::DismissRenewalProposalRequest>,
        ) -> std::result::Result<
            tonic::Response<super::DismissRenewalProposalResponse>,
            tonic::Status,
        > {
            self.inner
                .ready()
                .await
                .map_err(|e| {
                    tonic::Status::new(
                        tonic::Code::Unknown,
                        format!("Service was not ready: {}", e.into()),
                    )
                })?;
            let codec = tonic::codec::ProstCodec::default();
            let path = http::uri::PathAndQuery::from_static(
                "/finance.v1.FinanceService/DismissRenewalProposal",
            );
            let mut req = request.into_request();
            req.extensions_mut()
                .insert(
                    GrpcMethod::new(
                        "finance.v1.FinanceService",
                        "DismissRenewalProposal",
                    ),
                );
            self.inner.unary(req, path, codec).await
        }
    }
}
/// Generated server implementations.
pub mod finance_service_server {
    #![allow(unused_variables, dead_code, missing_docs, clippy::let_unit_value)]
    use tonic::codegen::*;
    /// Generated trait containing gRPC methods that should be implemented for use with FinanceServiceServer.
    #[async_trait]
    pub trait FinanceService: Send + Sync + 'static {
        async fn list_accounts(
            &self,
            request: tonic::Request<super::ListAccountsRequest>,
        ) -> std::result::Result<
            tonic::Response<super::ListAccountsResponse>,
            tonic::Status,
        >;
        async fn get_account(
            &self,
            request: tonic::Request<super::GetAccountRequest>,
        ) -> std::result::Result<
            tonic::Response<super::GetAccountResponse>,
            tonic::Status,
        >;
        async fn get_account_summary(
            &self,
            request: tonic::Request<super::GetAccountSummaryRequest>,
        ) -> std::result::Result<
            tonic::Response<super::GetAccountSummaryResponse>,
            tonic::Status,
        >;
        async fn list_account_entries(
            &self,
            request: tonic::Request<super::ListAccountEntriesRequest>,
        ) -> std::result::Result<
            tonic::Response<super::ListAccountEntriesResponse>,
            tonic::Status,
        >;
        async fn list_account_access(
            &self,
            request: tonic::Request<super::ListAccountAccessRequest>,
        ) -> std::result::Result<
            tonic::Response<super::ListAccountAccessResponse>,
            tonic::Status,
        >;
        async fn list_categories(
            &self,
            request: tonic::Request<super::ListCategoriesRequest>,
        ) -> std::result::Result<
            tonic::Response<super::ListCategoriesResponse>,
            tonic::Status,
        >;
        async fn list_system_categories(
            &self,
            request: tonic::Request<super::ListSystemCategoriesRequest>,
        ) -> std::result::Result<
            tonic::Response<super::ListSystemCategoriesResponse>,
            tonic::Status,
        >;
        async fn put_system_category(
            &self,
            request: tonic::Request<super::PutSystemCategoryRequest>,
        ) -> std::result::Result<
            tonic::Response<super::PutSystemCategoryResponse>,
            tonic::Status,
        >;
        async fn archive_system_category(
            &self,
            request: tonic::Request<super::ArchiveSystemCategoryRequest>,
        ) -> std::result::Result<
            tonic::Response<super::ArchiveSystemCategoryResponse>,
            tonic::Status,
        >;
        async fn restore_system_category(
            &self,
            request: tonic::Request<super::RestoreSystemCategoryRequest>,
        ) -> std::result::Result<
            tonic::Response<super::RestoreSystemCategoryResponse>,
            tonic::Status,
        >;
        async fn list_transactions(
            &self,
            request: tonic::Request<super::ListTransactionsRequest>,
        ) -> std::result::Result<
            tonic::Response<super::ListTransactionsResponse>,
            tonic::Status,
        >;
        async fn get_transaction(
            &self,
            request: tonic::Request<super::GetTransactionRequest>,
        ) -> std::result::Result<
            tonic::Response<super::GetTransactionResponse>,
            tonic::Status,
        >;
        async fn list_refunds(
            &self,
            request: tonic::Request<super::ListRefundsRequest>,
        ) -> std::result::Result<
            tonic::Response<super::ListRefundsResponse>,
            tonic::Status,
        >;
        async fn list_budgets(
            &self,
            request: tonic::Request<super::ListBudgetsRequest>,
        ) -> std::result::Result<
            tonic::Response<super::ListBudgetsResponse>,
            tonic::Status,
        >;
        async fn list_budget_history(
            &self,
            request: tonic::Request<super::ListBudgetHistoryRequest>,
        ) -> std::result::Result<
            tonic::Response<super::ListBudgetHistoryResponse>,
            tonic::Status,
        >;
        async fn list_debts(
            &self,
            request: tonic::Request<super::ListDebtsRequest>,
        ) -> std::result::Result<
            tonic::Response<super::ListDebtsResponse>,
            tonic::Status,
        >;
        async fn get_debt(
            &self,
            request: tonic::Request<super::GetDebtRequest>,
        ) -> std::result::Result<tonic::Response<super::GetDebtResponse>, tonic::Status>;
        async fn list_debt_payments(
            &self,
            request: tonic::Request<super::ListDebtPaymentsRequest>,
        ) -> std::result::Result<
            tonic::Response<super::ListDebtPaymentsResponse>,
            tonic::Status,
        >;
        async fn get_quick_add(
            &self,
            request: tonic::Request<super::GetQuickAddRequest>,
        ) -> std::result::Result<
            tonic::Response<super::GetQuickAddResponse>,
            tonic::Status,
        >;
        async fn get_dashboard(
            &self,
            request: tonic::Request<super::GetDashboardRequest>,
        ) -> std::result::Result<
            tonic::Response<super::GetDashboardResponse>,
            tonic::Status,
        >;
        async fn get_report(
            &self,
            request: tonic::Request<super::GetReportRequest>,
        ) -> std::result::Result<
            tonic::Response<super::GetReportResponse>,
            tonic::Status,
        >;
        async fn list_savings_goals(
            &self,
            request: tonic::Request<super::ListSavingsGoalsRequest>,
        ) -> std::result::Result<
            tonic::Response<super::ListSavingsGoalsResponse>,
            tonic::Status,
        >;
        async fn get_savings_goal(
            &self,
            request: tonic::Request<super::GetSavingsGoalRequest>,
        ) -> std::result::Result<
            tonic::Response<super::GetSavingsGoalResponse>,
            tonic::Status,
        >;
        async fn list_savings_entries(
            &self,
            request: tonic::Request<super::ListSavingsEntriesRequest>,
        ) -> std::result::Result<
            tonic::Response<super::ListSavingsEntriesResponse>,
            tonic::Status,
        >;
        async fn get_savings_report(
            &self,
            request: tonic::Request<super::GetSavingsReportRequest>,
        ) -> std::result::Result<
            tonic::Response<super::GetSavingsReportResponse>,
            tonic::Status,
        >;
        /// Server streaming response type for the StreamEvents method.
        type StreamEventsStream: tonic::codegen::tokio_stream::Stream<
                Item = std::result::Result<super::StreamEventsResponse, tonic::Status>,
            >
            + Send
            + 'static;
        async fn stream_events(
            &self,
            request: tonic::Request<super::StreamEventsRequest>,
        ) -> std::result::Result<
            tonic::Response<Self::StreamEventsStream>,
            tonic::Status,
        >;
        async fn get_settings(
            &self,
            request: tonic::Request<super::GetSettingsRequest>,
        ) -> std::result::Result<
            tonic::Response<super::GetSettingsResponse>,
            tonic::Status,
        >;
        async fn create_account(
            &self,
            request: tonic::Request<super::CreateAccountRequest>,
        ) -> std::result::Result<
            tonic::Response<super::CreateAccountResponse>,
            tonic::Status,
        >;
        async fn update_account(
            &self,
            request: tonic::Request<super::UpdateAccountRequest>,
        ) -> std::result::Result<
            tonic::Response<super::UpdateAccountResponse>,
            tonic::Status,
        >;
        async fn adjust_account_balance(
            &self,
            request: tonic::Request<super::AdjustAccountBalanceRequest>,
        ) -> std::result::Result<
            tonic::Response<super::AdjustAccountBalanceResponse>,
            tonic::Status,
        >;
        async fn set_account_access(
            &self,
            request: tonic::Request<super::SetAccountAccessRequest>,
        ) -> std::result::Result<
            tonic::Response<super::SetAccountAccessResponse>,
            tonic::Status,
        >;
        async fn archive_account(
            &self,
            request: tonic::Request<super::ArchiveAccountRequest>,
        ) -> std::result::Result<
            tonic::Response<super::ArchiveAccountResponse>,
            tonic::Status,
        >;
        async fn restore_account(
            &self,
            request: tonic::Request<super::RestoreAccountRequest>,
        ) -> std::result::Result<
            tonic::Response<super::RestoreAccountResponse>,
            tonic::Status,
        >;
        async fn delete_account(
            &self,
            request: tonic::Request<super::DeleteAccountRequest>,
        ) -> std::result::Result<
            tonic::Response<super::DeleteAccountResponse>,
            tonic::Status,
        >;
        async fn create_category(
            &self,
            request: tonic::Request<super::CreateCategoryRequest>,
        ) -> std::result::Result<
            tonic::Response<super::CreateCategoryResponse>,
            tonic::Status,
        >;
        async fn update_category(
            &self,
            request: tonic::Request<super::UpdateCategoryRequest>,
        ) -> std::result::Result<
            tonic::Response<super::UpdateCategoryResponse>,
            tonic::Status,
        >;
        async fn archive_category(
            &self,
            request: tonic::Request<super::ArchiveCategoryRequest>,
        ) -> std::result::Result<
            tonic::Response<super::ArchiveCategoryResponse>,
            tonic::Status,
        >;
        async fn restore_category(
            &self,
            request: tonic::Request<super::RestoreCategoryRequest>,
        ) -> std::result::Result<
            tonic::Response<super::RestoreCategoryResponse>,
            tonic::Status,
        >;
        async fn delete_category(
            &self,
            request: tonic::Request<super::DeleteCategoryRequest>,
        ) -> std::result::Result<
            tonic::Response<super::DeleteCategoryResponse>,
            tonic::Status,
        >;
        async fn reassign_category(
            &self,
            request: tonic::Request<super::ReassignCategoryRequest>,
        ) -> std::result::Result<
            tonic::Response<super::ReassignCategoryResponse>,
            tonic::Status,
        >;
        async fn preview_account_move(
            &self,
            request: tonic::Request<super::PreviewAccountMoveRequest>,
        ) -> std::result::Result<
            tonic::Response<super::PreviewAccountMoveResponse>,
            tonic::Status,
        >;
        async fn move_accounts(
            &self,
            request: tonic::Request<super::MoveAccountsRequest>,
        ) -> std::result::Result<
            tonic::Response<super::MoveAccountsResponse>,
            tonic::Status,
        >;
        async fn create_transaction(
            &self,
            request: tonic::Request<super::CreateTransactionRequest>,
        ) -> std::result::Result<
            tonic::Response<super::CreateTransactionResponse>,
            tonic::Status,
        >;
        async fn update_transaction(
            &self,
            request: tonic::Request<super::UpdateTransactionRequest>,
        ) -> std::result::Result<
            tonic::Response<super::UpdateTransactionResponse>,
            tonic::Status,
        >;
        async fn list_transaction_events(
            &self,
            request: tonic::Request<super::ListTransactionEventsRequest>,
        ) -> std::result::Result<
            tonic::Response<super::ListTransactionEventsResponse>,
            tonic::Status,
        >;
        async fn list_transactions_by_source(
            &self,
            request: tonic::Request<super::ListTransactionsBySourceRequest>,
        ) -> std::result::Result<
            tonic::Response<super::ListTransactionsBySourceResponse>,
            tonic::Status,
        >;
        async fn reset_workspace_data(
            &self,
            request: tonic::Request<super::ResetWorkspaceDataRequest>,
        ) -> std::result::Result<
            tonic::Response<super::ResetWorkspaceDataResponse>,
            tonic::Status,
        >;
        async fn delete_transaction(
            &self,
            request: tonic::Request<super::DeleteTransactionRequest>,
        ) -> std::result::Result<
            tonic::Response<super::DeleteTransactionResponse>,
            tonic::Status,
        >;
        async fn undo_delete_transaction(
            &self,
            request: tonic::Request<super::UndoDeleteTransactionRequest>,
        ) -> std::result::Result<
            tonic::Response<super::UndoDeleteTransactionResponse>,
            tonic::Status,
        >;
        async fn complete_transaction(
            &self,
            request: tonic::Request<super::CompleteTransactionRequest>,
        ) -> std::result::Result<
            tonic::Response<super::CompleteTransactionResponse>,
            tonic::Status,
        >;
        async fn create_refund(
            &self,
            request: tonic::Request<super::CreateRefundRequest>,
        ) -> std::result::Result<
            tonic::Response<super::CreateRefundResponse>,
            tonic::Status,
        >;
        async fn create_transfer(
            &self,
            request: tonic::Request<super::CreateTransferRequest>,
        ) -> std::result::Result<
            tonic::Response<super::CreateTransferResponse>,
            tonic::Status,
        >;
        async fn update_transfer(
            &self,
            request: tonic::Request<super::UpdateTransferRequest>,
        ) -> std::result::Result<
            tonic::Response<super::UpdateTransferResponse>,
            tonic::Status,
        >;
        async fn delete_transfer(
            &self,
            request: tonic::Request<super::DeleteTransferRequest>,
        ) -> std::result::Result<
            tonic::Response<super::DeleteTransferResponse>,
            tonic::Status,
        >;
        async fn undo_delete_transfer(
            &self,
            request: tonic::Request<super::UndoDeleteTransferRequest>,
        ) -> std::result::Result<
            tonic::Response<super::UndoDeleteTransferResponse>,
            tonic::Status,
        >;
        async fn set_workspace_budget(
            &self,
            request: tonic::Request<super::SetWorkspaceBudgetRequest>,
        ) -> std::result::Result<
            tonic::Response<super::SetWorkspaceBudgetResponse>,
            tonic::Status,
        >;
        async fn set_category_budget(
            &self,
            request: tonic::Request<super::SetCategoryBudgetRequest>,
        ) -> std::result::Result<
            tonic::Response<super::SetCategoryBudgetResponse>,
            tonic::Status,
        >;
        async fn clear_budget(
            &self,
            request: tonic::Request<super::ClearBudgetRequest>,
        ) -> std::result::Result<
            tonic::Response<super::ClearBudgetResponse>,
            tonic::Status,
        >;
        async fn create_debt(
            &self,
            request: tonic::Request<super::CreateDebtRequest>,
        ) -> std::result::Result<
            tonic::Response<super::CreateDebtResponse>,
            tonic::Status,
        >;
        async fn update_debt(
            &self,
            request: tonic::Request<super::UpdateDebtRequest>,
        ) -> std::result::Result<
            tonic::Response<super::UpdateDebtResponse>,
            tonic::Status,
        >;
        async fn void_debt(
            &self,
            request: tonic::Request<super::VoidDebtRequest>,
        ) -> std::result::Result<
            tonic::Response<super::VoidDebtResponse>,
            tonic::Status,
        >;
        async fn undo_void_debt(
            &self,
            request: tonic::Request<super::UndoVoidDebtRequest>,
        ) -> std::result::Result<
            tonic::Response<super::UndoVoidDebtResponse>,
            tonic::Status,
        >;
        async fn record_debt_payment(
            &self,
            request: tonic::Request<super::RecordDebtPaymentRequest>,
        ) -> std::result::Result<
            tonic::Response<super::RecordDebtPaymentResponse>,
            tonic::Status,
        >;
        async fn void_debt_payment(
            &self,
            request: tonic::Request<super::VoidDebtPaymentRequest>,
        ) -> std::result::Result<
            tonic::Response<super::VoidDebtPaymentResponse>,
            tonic::Status,
        >;
        async fn undo_void_debt_payment(
            &self,
            request: tonic::Request<super::UndoVoidDebtPaymentRequest>,
        ) -> std::result::Result<
            tonic::Response<super::UndoVoidDebtPaymentResponse>,
            tonic::Status,
        >;
        async fn adjust_debt(
            &self,
            request: tonic::Request<super::AdjustDebtRequest>,
        ) -> std::result::Result<
            tonic::Response<super::AdjustDebtResponse>,
            tonic::Status,
        >;
        async fn convert_debt_to_loan(
            &self,
            request: tonic::Request<super::ConvertDebtToLoanRequest>,
        ) -> std::result::Result<
            tonic::Response<super::ConvertDebtToLoanResponse>,
            tonic::Status,
        >;
        async fn remove_debt_loan(
            &self,
            request: tonic::Request<super::RemoveDebtLoanRequest>,
        ) -> std::result::Result<
            tonic::Response<super::RemoveDebtLoanResponse>,
            tonic::Status,
        >;
        async fn set_debt_rate(
            &self,
            request: tonic::Request<super::SetDebtRateRequest>,
        ) -> std::result::Result<
            tonic::Response<super::SetDebtRateResponse>,
            tonic::Status,
        >;
        async fn delete_debt_rate(
            &self,
            request: tonic::Request<super::DeleteDebtRateRequest>,
        ) -> std::result::Result<
            tonic::Response<super::DeleteDebtRateResponse>,
            tonic::Status,
        >;
        async fn preview_debt_schedule(
            &self,
            request: tonic::Request<super::PreviewDebtScheduleRequest>,
        ) -> std::result::Result<
            tonic::Response<super::PreviewDebtScheduleResponse>,
            tonic::Status,
        >;
        async fn create_savings_goal(
            &self,
            request: tonic::Request<super::CreateSavingsGoalRequest>,
        ) -> std::result::Result<
            tonic::Response<super::CreateSavingsGoalResponse>,
            tonic::Status,
        >;
        async fn update_savings_goal(
            &self,
            request: tonic::Request<super::UpdateSavingsGoalRequest>,
        ) -> std::result::Result<
            tonic::Response<super::UpdateSavingsGoalResponse>,
            tonic::Status,
        >;
        async fn set_savings_goal_access(
            &self,
            request: tonic::Request<super::SetSavingsGoalAccessRequest>,
        ) -> std::result::Result<
            tonic::Response<super::SetSavingsGoalAccessResponse>,
            tonic::Status,
        >;
        async fn archive_savings_goal(
            &self,
            request: tonic::Request<super::ArchiveSavingsGoalRequest>,
        ) -> std::result::Result<
            tonic::Response<super::ArchiveSavingsGoalResponse>,
            tonic::Status,
        >;
        async fn restore_savings_goal(
            &self,
            request: tonic::Request<super::RestoreSavingsGoalRequest>,
        ) -> std::result::Result<
            tonic::Response<super::RestoreSavingsGoalResponse>,
            tonic::Status,
        >;
        async fn add_savings_contribution(
            &self,
            request: tonic::Request<super::AddSavingsContributionRequest>,
        ) -> std::result::Result<
            tonic::Response<super::AddSavingsContributionResponse>,
            tonic::Status,
        >;
        async fn withdraw_savings(
            &self,
            request: tonic::Request<super::WithdrawSavingsRequest>,
        ) -> std::result::Result<
            tonic::Response<super::WithdrawSavingsResponse>,
            tonic::Status,
        >;
        async fn use_savings(
            &self,
            request: tonic::Request<super::UseSavingsRequest>,
        ) -> std::result::Result<
            tonic::Response<super::UseSavingsResponse>,
            tonic::Status,
        >;
        async fn mark_savings_goal_used(
            &self,
            request: tonic::Request<super::MarkSavingsGoalUsedRequest>,
        ) -> std::result::Result<
            tonic::Response<super::MarkSavingsGoalUsedResponse>,
            tonic::Status,
        >;
        async fn reopen_savings_goal(
            &self,
            request: tonic::Request<super::ReopenSavingsGoalRequest>,
        ) -> std::result::Result<
            tonic::Response<super::ReopenSavingsGoalResponse>,
            tonic::Status,
        >;
        async fn list_installment_plans(
            &self,
            request: tonic::Request<super::ListInstallmentPlansRequest>,
        ) -> std::result::Result<
            tonic::Response<super::ListInstallmentPlansResponse>,
            tonic::Status,
        >;
        async fn get_installment_plan(
            &self,
            request: tonic::Request<super::GetInstallmentPlanRequest>,
        ) -> std::result::Result<
            tonic::Response<super::GetInstallmentPlanResponse>,
            tonic::Status,
        >;
        async fn list_linkable_transfers(
            &self,
            request: tonic::Request<super::ListLinkableTransfersRequest>,
        ) -> std::result::Result<
            tonic::Response<super::ListLinkableTransfersResponse>,
            tonic::Status,
        >;
        async fn preview_installment_settlement(
            &self,
            request: tonic::Request<super::PreviewInstallmentSettlementRequest>,
        ) -> std::result::Result<
            tonic::Response<super::PreviewInstallmentSettlementResponse>,
            tonic::Status,
        >;
        async fn create_installment_plan(
            &self,
            request: tonic::Request<super::CreateInstallmentPlanRequest>,
        ) -> std::result::Result<
            tonic::Response<super::CreateInstallmentPlanResponse>,
            tonic::Status,
        >;
        async fn update_installment_plan(
            &self,
            request: tonic::Request<super::UpdateInstallmentPlanRequest>,
        ) -> std::result::Result<
            tonic::Response<super::UpdateInstallmentPlanResponse>,
            tonic::Status,
        >;
        async fn cancel_installment_plan(
            &self,
            request: tonic::Request<super::CancelInstallmentPlanRequest>,
        ) -> std::result::Result<
            tonic::Response<super::CancelInstallmentPlanResponse>,
            tonic::Status,
        >;
        async fn mark_installment_charged(
            &self,
            request: tonic::Request<super::MarkInstallmentChargedRequest>,
        ) -> std::result::Result<
            tonic::Response<super::MarkInstallmentChargedResponse>,
            tonic::Status,
        >;
        async fn record_installment_charge(
            &self,
            request: tonic::Request<super::RecordInstallmentChargeRequest>,
        ) -> std::result::Result<
            tonic::Response<super::RecordInstallmentChargeResponse>,
            tonic::Status,
        >;
        async fn undo_installment_charge(
            &self,
            request: tonic::Request<super::UndoInstallmentChargeRequest>,
        ) -> std::result::Result<
            tonic::Response<super::UndoInstallmentChargeResponse>,
            tonic::Status,
        >;
        async fn record_installment_payment(
            &self,
            request: tonic::Request<super::RecordInstallmentPaymentRequest>,
        ) -> std::result::Result<
            tonic::Response<super::RecordInstallmentPaymentResponse>,
            tonic::Status,
        >;
        async fn undo_installment_payment(
            &self,
            request: tonic::Request<super::UndoInstallmentPaymentRequest>,
        ) -> std::result::Result<
            tonic::Response<super::UndoInstallmentPaymentResponse>,
            tonic::Status,
        >;
        async fn waive_installment(
            &self,
            request: tonic::Request<super::WaiveInstallmentRequest>,
        ) -> std::result::Result<
            tonic::Response<super::WaiveInstallmentResponse>,
            tonic::Status,
        >;
        async fn settle_installment_plan(
            &self,
            request: tonic::Request<super::SettleInstallmentPlanRequest>,
        ) -> std::result::Result<
            tonic::Response<super::SettleInstallmentPlanResponse>,
            tonic::Status,
        >;
        async fn undo_installment_settlement(
            &self,
            request: tonic::Request<super::UndoInstallmentSettlementRequest>,
        ) -> std::result::Result<
            tonic::Response<super::UndoInstallmentSettlementResponse>,
            tonic::Status,
        >;
        async fn update_settings(
            &self,
            request: tonic::Request<super::UpdateSettingsRequest>,
        ) -> std::result::Result<
            tonic::Response<super::UpdateSettingsResponse>,
            tonic::Status,
        >;
        async fn set_interest_terms(
            &self,
            request: tonic::Request<super::SetInterestTermsRequest>,
        ) -> std::result::Result<
            tonic::Response<super::SetInterestTermsResponse>,
            tonic::Status,
        >;
        async fn list_interest_terms(
            &self,
            request: tonic::Request<super::ListInterestTermsRequest>,
        ) -> std::result::Result<
            tonic::Response<super::ListInterestTermsResponse>,
            tonic::Status,
        >;
        async fn cancel_scheduled_interest_terms(
            &self,
            request: tonic::Request<super::CancelScheduledInterestTermsRequest>,
        ) -> std::result::Result<
            tonic::Response<super::CancelScheduledInterestTermsResponse>,
            tonic::Status,
        >;
        async fn record_interest_payment(
            &self,
            request: tonic::Request<super::RecordInterestPaymentRequest>,
        ) -> std::result::Result<
            tonic::Response<super::RecordInterestPaymentResponse>,
            tonic::Status,
        >;
        async fn get_interest_projection(
            &self,
            request: tonic::Request<super::GetInterestProjectionRequest>,
        ) -> std::result::Result<
            tonic::Response<super::GetInterestProjectionResponse>,
            tonic::Status,
        >;
        async fn get_interest_projections(
            &self,
            request: tonic::Request<super::GetInterestProjectionsRequest>,
        ) -> std::result::Result<
            tonic::Response<super::GetInterestProjectionsResponse>,
            tonic::Status,
        >;
        async fn open_term_deposit(
            &self,
            request: tonic::Request<super::OpenTermDepositRequest>,
        ) -> std::result::Result<
            tonic::Response<super::OpenTermDepositResponse>,
            tonic::Status,
        >;
        async fn get_deposit_contract(
            &self,
            request: tonic::Request<super::GetDepositContractRequest>,
        ) -> std::result::Result<
            tonic::Response<super::GetDepositContractResponse>,
            tonic::Status,
        >;
        async fn list_deposit_contracts(
            &self,
            request: tonic::Request<super::ListDepositContractsRequest>,
        ) -> std::result::Result<
            tonic::Response<super::ListDepositContractsResponse>,
            tonic::Status,
        >;
        async fn correct_deposit_terms(
            &self,
            request: tonic::Request<super::CorrectDepositTermsRequest>,
        ) -> std::result::Result<
            tonic::Response<super::CorrectDepositTermsResponse>,
            tonic::Status,
        >;
        async fn set_deposit_auto_renew(
            &self,
            request: tonic::Request<super::SetDepositAutoRenewRequest>,
        ) -> std::result::Result<
            tonic::Response<super::SetDepositAutoRenewResponse>,
            tonic::Status,
        >;
        async fn settle_deposit_maturity(
            &self,
            request: tonic::Request<super::SettleDepositMaturityRequest>,
        ) -> std::result::Result<
            tonic::Response<super::SettleDepositMaturityResponse>,
            tonic::Status,
        >;
        async fn early_withdraw_term_deposit(
            &self,
            request: tonic::Request<super::EarlyWithdrawTermDepositRequest>,
        ) -> std::result::Result<
            tonic::Response<super::EarlyWithdrawTermDepositResponse>,
            tonic::Status,
        >;
        async fn cancel_deposit_contract(
            &self,
            request: tonic::Request<super::CancelDepositContractRequest>,
        ) -> std::result::Result<
            tonic::Response<super::CancelDepositContractResponse>,
            tonic::Status,
        >;
        async fn list_renewal_proposals(
            &self,
            request: tonic::Request<super::ListRenewalProposalsRequest>,
        ) -> std::result::Result<
            tonic::Response<super::ListRenewalProposalsResponse>,
            tonic::Status,
        >;
        async fn dismiss_renewal_proposal(
            &self,
            request: tonic::Request<super::DismissRenewalProposalRequest>,
        ) -> std::result::Result<
            tonic::Response<super::DismissRenewalProposalResponse>,
            tonic::Status,
        >;
    }
    #[derive(Debug)]
    pub struct FinanceServiceServer<T: FinanceService> {
        inner: Arc<T>,
        accept_compression_encodings: EnabledCompressionEncodings,
        send_compression_encodings: EnabledCompressionEncodings,
        max_decoding_message_size: Option<usize>,
        max_encoding_message_size: Option<usize>,
    }
    impl<T: FinanceService> FinanceServiceServer<T> {
        pub fn new(inner: T) -> Self {
            Self::from_arc(Arc::new(inner))
        }
        pub fn from_arc(inner: Arc<T>) -> Self {
            Self {
                inner,
                accept_compression_encodings: Default::default(),
                send_compression_encodings: Default::default(),
                max_decoding_message_size: None,
                max_encoding_message_size: None,
            }
        }
        pub fn with_interceptor<F>(
            inner: T,
            interceptor: F,
        ) -> InterceptedService<Self, F>
        where
            F: tonic::service::Interceptor,
        {
            InterceptedService::new(Self::new(inner), interceptor)
        }
        /// Enable decompressing requests with the given encoding.
        #[must_use]
        pub fn accept_compressed(mut self, encoding: CompressionEncoding) -> Self {
            self.accept_compression_encodings.enable(encoding);
            self
        }
        /// Compress responses with the given encoding, if the client supports it.
        #[must_use]
        pub fn send_compressed(mut self, encoding: CompressionEncoding) -> Self {
            self.send_compression_encodings.enable(encoding);
            self
        }
        /// Limits the maximum size of a decoded message.
        ///
        /// Default: `4MB`
        #[must_use]
        pub fn max_decoding_message_size(mut self, limit: usize) -> Self {
            self.max_decoding_message_size = Some(limit);
            self
        }
        /// Limits the maximum size of an encoded message.
        ///
        /// Default: `usize::MAX`
        #[must_use]
        pub fn max_encoding_message_size(mut self, limit: usize) -> Self {
            self.max_encoding_message_size = Some(limit);
            self
        }
    }
    impl<T, B> tonic::codegen::Service<http::Request<B>> for FinanceServiceServer<T>
    where
        T: FinanceService,
        B: Body + Send + 'static,
        B::Error: Into<StdError> + Send + 'static,
    {
        type Response = http::Response<tonic::body::BoxBody>;
        type Error = std::convert::Infallible;
        type Future = BoxFuture<Self::Response, Self::Error>;
        fn poll_ready(
            &mut self,
            _cx: &mut Context<'_>,
        ) -> Poll<std::result::Result<(), Self::Error>> {
            Poll::Ready(Ok(()))
        }
        fn call(&mut self, req: http::Request<B>) -> Self::Future {
            match req.uri().path() {
                "/finance.v1.FinanceService/ListAccounts" => {
                    #[allow(non_camel_case_types)]
                    struct ListAccountsSvc<T: FinanceService>(pub Arc<T>);
                    impl<
                        T: FinanceService,
                    > tonic::server::UnaryService<super::ListAccountsRequest>
                    for ListAccountsSvc<T> {
                        type Response = super::ListAccountsResponse;
                        type Future = BoxFuture<
                            tonic::Response<Self::Response>,
                            tonic::Status,
                        >;
                        fn call(
                            &mut self,
                            request: tonic::Request<super::ListAccountsRequest>,
                        ) -> Self::Future {
                            let inner = Arc::clone(&self.0);
                            let fut = async move {
                                <T as FinanceService>::list_accounts(&inner, request).await
                            };
                            Box::pin(fut)
                        }
                    }
                    let accept_compression_encodings = self.accept_compression_encodings;
                    let send_compression_encodings = self.send_compression_encodings;
                    let max_decoding_message_size = self.max_decoding_message_size;
                    let max_encoding_message_size = self.max_encoding_message_size;
                    let inner = self.inner.clone();
                    let fut = async move {
                        let method = ListAccountsSvc(inner);
                        let codec = tonic::codec::ProstCodec::default();
                        let mut grpc = tonic::server::Grpc::new(codec)
                            .apply_compression_config(
                                accept_compression_encodings,
                                send_compression_encodings,
                            )
                            .apply_max_message_size_config(
                                max_decoding_message_size,
                                max_encoding_message_size,
                            );
                        let res = grpc.unary(method, req).await;
                        Ok(res)
                    };
                    Box::pin(fut)
                }
                "/finance.v1.FinanceService/GetAccount" => {
                    #[allow(non_camel_case_types)]
                    struct GetAccountSvc<T: FinanceService>(pub Arc<T>);
                    impl<
                        T: FinanceService,
                    > tonic::server::UnaryService<super::GetAccountRequest>
                    for GetAccountSvc<T> {
                        type Response = super::GetAccountResponse;
                        type Future = BoxFuture<
                            tonic::Response<Self::Response>,
                            tonic::Status,
                        >;
                        fn call(
                            &mut self,
                            request: tonic::Request<super::GetAccountRequest>,
                        ) -> Self::Future {
                            let inner = Arc::clone(&self.0);
                            let fut = async move {
                                <T as FinanceService>::get_account(&inner, request).await
                            };
                            Box::pin(fut)
                        }
                    }
                    let accept_compression_encodings = self.accept_compression_encodings;
                    let send_compression_encodings = self.send_compression_encodings;
                    let max_decoding_message_size = self.max_decoding_message_size;
                    let max_encoding_message_size = self.max_encoding_message_size;
                    let inner = self.inner.clone();
                    let fut = async move {
                        let method = GetAccountSvc(inner);
                        let codec = tonic::codec::ProstCodec::default();
                        let mut grpc = tonic::server::Grpc::new(codec)
                            .apply_compression_config(
                                accept_compression_encodings,
                                send_compression_encodings,
                            )
                            .apply_max_message_size_config(
                                max_decoding_message_size,
                                max_encoding_message_size,
                            );
                        let res = grpc.unary(method, req).await;
                        Ok(res)
                    };
                    Box::pin(fut)
                }
                "/finance.v1.FinanceService/GetAccountSummary" => {
                    #[allow(non_camel_case_types)]
                    struct GetAccountSummarySvc<T: FinanceService>(pub Arc<T>);
                    impl<
                        T: FinanceService,
                    > tonic::server::UnaryService<super::GetAccountSummaryRequest>
                    for GetAccountSummarySvc<T> {
                        type Response = super::GetAccountSummaryResponse;
                        type Future = BoxFuture<
                            tonic::Response<Self::Response>,
                            tonic::Status,
                        >;
                        fn call(
                            &mut self,
                            request: tonic::Request<super::GetAccountSummaryRequest>,
                        ) -> Self::Future {
                            let inner = Arc::clone(&self.0);
                            let fut = async move {
                                <T as FinanceService>::get_account_summary(&inner, request)
                                    .await
                            };
                            Box::pin(fut)
                        }
                    }
                    let accept_compression_encodings = self.accept_compression_encodings;
                    let send_compression_encodings = self.send_compression_encodings;
                    let max_decoding_message_size = self.max_decoding_message_size;
                    let max_encoding_message_size = self.max_encoding_message_size;
                    let inner = self.inner.clone();
                    let fut = async move {
                        let method = GetAccountSummarySvc(inner);
                        let codec = tonic::codec::ProstCodec::default();
                        let mut grpc = tonic::server::Grpc::new(codec)
                            .apply_compression_config(
                                accept_compression_encodings,
                                send_compression_encodings,
                            )
                            .apply_max_message_size_config(
                                max_decoding_message_size,
                                max_encoding_message_size,
                            );
                        let res = grpc.unary(method, req).await;
                        Ok(res)
                    };
                    Box::pin(fut)
                }
                "/finance.v1.FinanceService/ListAccountEntries" => {
                    #[allow(non_camel_case_types)]
                    struct ListAccountEntriesSvc<T: FinanceService>(pub Arc<T>);
                    impl<
                        T: FinanceService,
                    > tonic::server::UnaryService<super::ListAccountEntriesRequest>
                    for ListAccountEntriesSvc<T> {
                        type Response = super::ListAccountEntriesResponse;
                        type Future = BoxFuture<
                            tonic::Response<Self::Response>,
                            tonic::Status,
                        >;
                        fn call(
                            &mut self,
                            request: tonic::Request<super::ListAccountEntriesRequest>,
                        ) -> Self::Future {
                            let inner = Arc::clone(&self.0);
                            let fut = async move {
                                <T as FinanceService>::list_account_entries(&inner, request)
                                    .await
                            };
                            Box::pin(fut)
                        }
                    }
                    let accept_compression_encodings = self.accept_compression_encodings;
                    let send_compression_encodings = self.send_compression_encodings;
                    let max_decoding_message_size = self.max_decoding_message_size;
                    let max_encoding_message_size = self.max_encoding_message_size;
                    let inner = self.inner.clone();
                    let fut = async move {
                        let method = ListAccountEntriesSvc(inner);
                        let codec = tonic::codec::ProstCodec::default();
                        let mut grpc = tonic::server::Grpc::new(codec)
                            .apply_compression_config(
                                accept_compression_encodings,
                                send_compression_encodings,
                            )
                            .apply_max_message_size_config(
                                max_decoding_message_size,
                                max_encoding_message_size,
                            );
                        let res = grpc.unary(method, req).await;
                        Ok(res)
                    };
                    Box::pin(fut)
                }
                "/finance.v1.FinanceService/ListAccountAccess" => {
                    #[allow(non_camel_case_types)]
                    struct ListAccountAccessSvc<T: FinanceService>(pub Arc<T>);
                    impl<
                        T: FinanceService,
                    > tonic::server::UnaryService<super::ListAccountAccessRequest>
                    for ListAccountAccessSvc<T> {
                        type Response = super::ListAccountAccessResponse;
                        type Future = BoxFuture<
                            tonic::Response<Self::Response>,
                            tonic::Status,
                        >;
                        fn call(
                            &mut self,
                            request: tonic::Request<super::ListAccountAccessRequest>,
                        ) -> Self::Future {
                            let inner = Arc::clone(&self.0);
                            let fut = async move {
                                <T as FinanceService>::list_account_access(&inner, request)
                                    .await
                            };
                            Box::pin(fut)
                        }
                    }
                    let accept_compression_encodings = self.accept_compression_encodings;
                    let send_compression_encodings = self.send_compression_encodings;
                    let max_decoding_message_size = self.max_decoding_message_size;
                    let max_encoding_message_size = self.max_encoding_message_size;
                    let inner = self.inner.clone();
                    let fut = async move {
                        let method = ListAccountAccessSvc(inner);
                        let codec = tonic::codec::ProstCodec::default();
                        let mut grpc = tonic::server::Grpc::new(codec)
                            .apply_compression_config(
                                accept_compression_encodings,
                                send_compression_encodings,
                            )
                            .apply_max_message_size_config(
                                max_decoding_message_size,
                                max_encoding_message_size,
                            );
                        let res = grpc.unary(method, req).await;
                        Ok(res)
                    };
                    Box::pin(fut)
                }
                "/finance.v1.FinanceService/ListCategories" => {
                    #[allow(non_camel_case_types)]
                    struct ListCategoriesSvc<T: FinanceService>(pub Arc<T>);
                    impl<
                        T: FinanceService,
                    > tonic::server::UnaryService<super::ListCategoriesRequest>
                    for ListCategoriesSvc<T> {
                        type Response = super::ListCategoriesResponse;
                        type Future = BoxFuture<
                            tonic::Response<Self::Response>,
                            tonic::Status,
                        >;
                        fn call(
                            &mut self,
                            request: tonic::Request<super::ListCategoriesRequest>,
                        ) -> Self::Future {
                            let inner = Arc::clone(&self.0);
                            let fut = async move {
                                <T as FinanceService>::list_categories(&inner, request)
                                    .await
                            };
                            Box::pin(fut)
                        }
                    }
                    let accept_compression_encodings = self.accept_compression_encodings;
                    let send_compression_encodings = self.send_compression_encodings;
                    let max_decoding_message_size = self.max_decoding_message_size;
                    let max_encoding_message_size = self.max_encoding_message_size;
                    let inner = self.inner.clone();
                    let fut = async move {
                        let method = ListCategoriesSvc(inner);
                        let codec = tonic::codec::ProstCodec::default();
                        let mut grpc = tonic::server::Grpc::new(codec)
                            .apply_compression_config(
                                accept_compression_encodings,
                                send_compression_encodings,
                            )
                            .apply_max_message_size_config(
                                max_decoding_message_size,
                                max_encoding_message_size,
                            );
                        let res = grpc.unary(method, req).await;
                        Ok(res)
                    };
                    Box::pin(fut)
                }
                "/finance.v1.FinanceService/ListSystemCategories" => {
                    #[allow(non_camel_case_types)]
                    struct ListSystemCategoriesSvc<T: FinanceService>(pub Arc<T>);
                    impl<
                        T: FinanceService,
                    > tonic::server::UnaryService<super::ListSystemCategoriesRequest>
                    for ListSystemCategoriesSvc<T> {
                        type Response = super::ListSystemCategoriesResponse;
                        type Future = BoxFuture<
                            tonic::Response<Self::Response>,
                            tonic::Status,
                        >;
                        fn call(
                            &mut self,
                            request: tonic::Request<super::ListSystemCategoriesRequest>,
                        ) -> Self::Future {
                            let inner = Arc::clone(&self.0);
                            let fut = async move {
                                <T as FinanceService>::list_system_categories(
                                        &inner,
                                        request,
                                    )
                                    .await
                            };
                            Box::pin(fut)
                        }
                    }
                    let accept_compression_encodings = self.accept_compression_encodings;
                    let send_compression_encodings = self.send_compression_encodings;
                    let max_decoding_message_size = self.max_decoding_message_size;
                    let max_encoding_message_size = self.max_encoding_message_size;
                    let inner = self.inner.clone();
                    let fut = async move {
                        let method = ListSystemCategoriesSvc(inner);
                        let codec = tonic::codec::ProstCodec::default();
                        let mut grpc = tonic::server::Grpc::new(codec)
                            .apply_compression_config(
                                accept_compression_encodings,
                                send_compression_encodings,
                            )
                            .apply_max_message_size_config(
                                max_decoding_message_size,
                                max_encoding_message_size,
                            );
                        let res = grpc.unary(method, req).await;
                        Ok(res)
                    };
                    Box::pin(fut)
                }
                "/finance.v1.FinanceService/PutSystemCategory" => {
                    #[allow(non_camel_case_types)]
                    struct PutSystemCategorySvc<T: FinanceService>(pub Arc<T>);
                    impl<
                        T: FinanceService,
                    > tonic::server::UnaryService<super::PutSystemCategoryRequest>
                    for PutSystemCategorySvc<T> {
                        type Response = super::PutSystemCategoryResponse;
                        type Future = BoxFuture<
                            tonic::Response<Self::Response>,
                            tonic::Status,
                        >;
                        fn call(
                            &mut self,
                            request: tonic::Request<super::PutSystemCategoryRequest>,
                        ) -> Self::Future {
                            let inner = Arc::clone(&self.0);
                            let fut = async move {
                                <T as FinanceService>::put_system_category(&inner, request)
                                    .await
                            };
                            Box::pin(fut)
                        }
                    }
                    let accept_compression_encodings = self.accept_compression_encodings;
                    let send_compression_encodings = self.send_compression_encodings;
                    let max_decoding_message_size = self.max_decoding_message_size;
                    let max_encoding_message_size = self.max_encoding_message_size;
                    let inner = self.inner.clone();
                    let fut = async move {
                        let method = PutSystemCategorySvc(inner);
                        let codec = tonic::codec::ProstCodec::default();
                        let mut grpc = tonic::server::Grpc::new(codec)
                            .apply_compression_config(
                                accept_compression_encodings,
                                send_compression_encodings,
                            )
                            .apply_max_message_size_config(
                                max_decoding_message_size,
                                max_encoding_message_size,
                            );
                        let res = grpc.unary(method, req).await;
                        Ok(res)
                    };
                    Box::pin(fut)
                }
                "/finance.v1.FinanceService/ArchiveSystemCategory" => {
                    #[allow(non_camel_case_types)]
                    struct ArchiveSystemCategorySvc<T: FinanceService>(pub Arc<T>);
                    impl<
                        T: FinanceService,
                    > tonic::server::UnaryService<super::ArchiveSystemCategoryRequest>
                    for ArchiveSystemCategorySvc<T> {
                        type Response = super::ArchiveSystemCategoryResponse;
                        type Future = BoxFuture<
                            tonic::Response<Self::Response>,
                            tonic::Status,
                        >;
                        fn call(
                            &mut self,
                            request: tonic::Request<super::ArchiveSystemCategoryRequest>,
                        ) -> Self::Future {
                            let inner = Arc::clone(&self.0);
                            let fut = async move {
                                <T as FinanceService>::archive_system_category(
                                        &inner,
                                        request,
                                    )
                                    .await
                            };
                            Box::pin(fut)
                        }
                    }
                    let accept_compression_encodings = self.accept_compression_encodings;
                    let send_compression_encodings = self.send_compression_encodings;
                    let max_decoding_message_size = self.max_decoding_message_size;
                    let max_encoding_message_size = self.max_encoding_message_size;
                    let inner = self.inner.clone();
                    let fut = async move {
                        let method = ArchiveSystemCategorySvc(inner);
                        let codec = tonic::codec::ProstCodec::default();
                        let mut grpc = tonic::server::Grpc::new(codec)
                            .apply_compression_config(
                                accept_compression_encodings,
                                send_compression_encodings,
                            )
                            .apply_max_message_size_config(
                                max_decoding_message_size,
                                max_encoding_message_size,
                            );
                        let res = grpc.unary(method, req).await;
                        Ok(res)
                    };
                    Box::pin(fut)
                }
                "/finance.v1.FinanceService/RestoreSystemCategory" => {
                    #[allow(non_camel_case_types)]
                    struct RestoreSystemCategorySvc<T: FinanceService>(pub Arc<T>);
                    impl<
                        T: FinanceService,
                    > tonic::server::UnaryService<super::RestoreSystemCategoryRequest>
                    for RestoreSystemCategorySvc<T> {
                        type Response = super::RestoreSystemCategoryResponse;
                        type Future = BoxFuture<
                            tonic::Response<Self::Response>,
                            tonic::Status,
                        >;
                        fn call(
                            &mut self,
                            request: tonic::Request<super::RestoreSystemCategoryRequest>,
                        ) -> Self::Future {
                            let inner = Arc::clone(&self.0);
                            let fut = async move {
                                <T as FinanceService>::restore_system_category(
                                        &inner,
                                        request,
                                    )
                                    .await
                            };
                            Box::pin(fut)
                        }
                    }
                    let accept_compression_encodings = self.accept_compression_encodings;
                    let send_compression_encodings = self.send_compression_encodings;
                    let max_decoding_message_size = self.max_decoding_message_size;
                    let max_encoding_message_size = self.max_encoding_message_size;
                    let inner = self.inner.clone();
                    let fut = async move {
                        let method = RestoreSystemCategorySvc(inner);
                        let codec = tonic::codec::ProstCodec::default();
                        let mut grpc = tonic::server::Grpc::new(codec)
                            .apply_compression_config(
                                accept_compression_encodings,
                                send_compression_encodings,
                            )
                            .apply_max_message_size_config(
                                max_decoding_message_size,
                                max_encoding_message_size,
                            );
                        let res = grpc.unary(method, req).await;
                        Ok(res)
                    };
                    Box::pin(fut)
                }
                "/finance.v1.FinanceService/ListTransactions" => {
                    #[allow(non_camel_case_types)]
                    struct ListTransactionsSvc<T: FinanceService>(pub Arc<T>);
                    impl<
                        T: FinanceService,
                    > tonic::server::UnaryService<super::ListTransactionsRequest>
                    for ListTransactionsSvc<T> {
                        type Response = super::ListTransactionsResponse;
                        type Future = BoxFuture<
                            tonic::Response<Self::Response>,
                            tonic::Status,
                        >;
                        fn call(
                            &mut self,
                            request: tonic::Request<super::ListTransactionsRequest>,
                        ) -> Self::Future {
                            let inner = Arc::clone(&self.0);
                            let fut = async move {
                                <T as FinanceService>::list_transactions(&inner, request)
                                    .await
                            };
                            Box::pin(fut)
                        }
                    }
                    let accept_compression_encodings = self.accept_compression_encodings;
                    let send_compression_encodings = self.send_compression_encodings;
                    let max_decoding_message_size = self.max_decoding_message_size;
                    let max_encoding_message_size = self.max_encoding_message_size;
                    let inner = self.inner.clone();
                    let fut = async move {
                        let method = ListTransactionsSvc(inner);
                        let codec = tonic::codec::ProstCodec::default();
                        let mut grpc = tonic::server::Grpc::new(codec)
                            .apply_compression_config(
                                accept_compression_encodings,
                                send_compression_encodings,
                            )
                            .apply_max_message_size_config(
                                max_decoding_message_size,
                                max_encoding_message_size,
                            );
                        let res = grpc.unary(method, req).await;
                        Ok(res)
                    };
                    Box::pin(fut)
                }
                "/finance.v1.FinanceService/GetTransaction" => {
                    #[allow(non_camel_case_types)]
                    struct GetTransactionSvc<T: FinanceService>(pub Arc<T>);
                    impl<
                        T: FinanceService,
                    > tonic::server::UnaryService<super::GetTransactionRequest>
                    for GetTransactionSvc<T> {
                        type Response = super::GetTransactionResponse;
                        type Future = BoxFuture<
                            tonic::Response<Self::Response>,
                            tonic::Status,
                        >;
                        fn call(
                            &mut self,
                            request: tonic::Request<super::GetTransactionRequest>,
                        ) -> Self::Future {
                            let inner = Arc::clone(&self.0);
                            let fut = async move {
                                <T as FinanceService>::get_transaction(&inner, request)
                                    .await
                            };
                            Box::pin(fut)
                        }
                    }
                    let accept_compression_encodings = self.accept_compression_encodings;
                    let send_compression_encodings = self.send_compression_encodings;
                    let max_decoding_message_size = self.max_decoding_message_size;
                    let max_encoding_message_size = self.max_encoding_message_size;
                    let inner = self.inner.clone();
                    let fut = async move {
                        let method = GetTransactionSvc(inner);
                        let codec = tonic::codec::ProstCodec::default();
                        let mut grpc = tonic::server::Grpc::new(codec)
                            .apply_compression_config(
                                accept_compression_encodings,
                                send_compression_encodings,
                            )
                            .apply_max_message_size_config(
                                max_decoding_message_size,
                                max_encoding_message_size,
                            );
                        let res = grpc.unary(method, req).await;
                        Ok(res)
                    };
                    Box::pin(fut)
                }
                "/finance.v1.FinanceService/ListRefunds" => {
                    #[allow(non_camel_case_types)]
                    struct ListRefundsSvc<T: FinanceService>(pub Arc<T>);
                    impl<
                        T: FinanceService,
                    > tonic::server::UnaryService<super::ListRefundsRequest>
                    for ListRefundsSvc<T> {
                        type Response = super::ListRefundsResponse;
                        type Future = BoxFuture<
                            tonic::Response<Self::Response>,
                            tonic::Status,
                        >;
                        fn call(
                            &mut self,
                            request: tonic::Request<super::ListRefundsRequest>,
                        ) -> Self::Future {
                            let inner = Arc::clone(&self.0);
                            let fut = async move {
                                <T as FinanceService>::list_refunds(&inner, request).await
                            };
                            Box::pin(fut)
                        }
                    }
                    let accept_compression_encodings = self.accept_compression_encodings;
                    let send_compression_encodings = self.send_compression_encodings;
                    let max_decoding_message_size = self.max_decoding_message_size;
                    let max_encoding_message_size = self.max_encoding_message_size;
                    let inner = self.inner.clone();
                    let fut = async move {
                        let method = ListRefundsSvc(inner);
                        let codec = tonic::codec::ProstCodec::default();
                        let mut grpc = tonic::server::Grpc::new(codec)
                            .apply_compression_config(
                                accept_compression_encodings,
                                send_compression_encodings,
                            )
                            .apply_max_message_size_config(
                                max_decoding_message_size,
                                max_encoding_message_size,
                            );
                        let res = grpc.unary(method, req).await;
                        Ok(res)
                    };
                    Box::pin(fut)
                }
                "/finance.v1.FinanceService/ListBudgets" => {
                    #[allow(non_camel_case_types)]
                    struct ListBudgetsSvc<T: FinanceService>(pub Arc<T>);
                    impl<
                        T: FinanceService,
                    > tonic::server::UnaryService<super::ListBudgetsRequest>
                    for ListBudgetsSvc<T> {
                        type Response = super::ListBudgetsResponse;
                        type Future = BoxFuture<
                            tonic::Response<Self::Response>,
                            tonic::Status,
                        >;
                        fn call(
                            &mut self,
                            request: tonic::Request<super::ListBudgetsRequest>,
                        ) -> Self::Future {
                            let inner = Arc::clone(&self.0);
                            let fut = async move {
                                <T as FinanceService>::list_budgets(&inner, request).await
                            };
                            Box::pin(fut)
                        }
                    }
                    let accept_compression_encodings = self.accept_compression_encodings;
                    let send_compression_encodings = self.send_compression_encodings;
                    let max_decoding_message_size = self.max_decoding_message_size;
                    let max_encoding_message_size = self.max_encoding_message_size;
                    let inner = self.inner.clone();
                    let fut = async move {
                        let method = ListBudgetsSvc(inner);
                        let codec = tonic::codec::ProstCodec::default();
                        let mut grpc = tonic::server::Grpc::new(codec)
                            .apply_compression_config(
                                accept_compression_encodings,
                                send_compression_encodings,
                            )
                            .apply_max_message_size_config(
                                max_decoding_message_size,
                                max_encoding_message_size,
                            );
                        let res = grpc.unary(method, req).await;
                        Ok(res)
                    };
                    Box::pin(fut)
                }
                "/finance.v1.FinanceService/ListBudgetHistory" => {
                    #[allow(non_camel_case_types)]
                    struct ListBudgetHistorySvc<T: FinanceService>(pub Arc<T>);
                    impl<
                        T: FinanceService,
                    > tonic::server::UnaryService<super::ListBudgetHistoryRequest>
                    for ListBudgetHistorySvc<T> {
                        type Response = super::ListBudgetHistoryResponse;
                        type Future = BoxFuture<
                            tonic::Response<Self::Response>,
                            tonic::Status,
                        >;
                        fn call(
                            &mut self,
                            request: tonic::Request<super::ListBudgetHistoryRequest>,
                        ) -> Self::Future {
                            let inner = Arc::clone(&self.0);
                            let fut = async move {
                                <T as FinanceService>::list_budget_history(&inner, request)
                                    .await
                            };
                            Box::pin(fut)
                        }
                    }
                    let accept_compression_encodings = self.accept_compression_encodings;
                    let send_compression_encodings = self.send_compression_encodings;
                    let max_decoding_message_size = self.max_decoding_message_size;
                    let max_encoding_message_size = self.max_encoding_message_size;
                    let inner = self.inner.clone();
                    let fut = async move {
                        let method = ListBudgetHistorySvc(inner);
                        let codec = tonic::codec::ProstCodec::default();
                        let mut grpc = tonic::server::Grpc::new(codec)
                            .apply_compression_config(
                                accept_compression_encodings,
                                send_compression_encodings,
                            )
                            .apply_max_message_size_config(
                                max_decoding_message_size,
                                max_encoding_message_size,
                            );
                        let res = grpc.unary(method, req).await;
                        Ok(res)
                    };
                    Box::pin(fut)
                }
                "/finance.v1.FinanceService/ListDebts" => {
                    #[allow(non_camel_case_types)]
                    struct ListDebtsSvc<T: FinanceService>(pub Arc<T>);
                    impl<
                        T: FinanceService,
                    > tonic::server::UnaryService<super::ListDebtsRequest>
                    for ListDebtsSvc<T> {
                        type Response = super::ListDebtsResponse;
                        type Future = BoxFuture<
                            tonic::Response<Self::Response>,
                            tonic::Status,
                        >;
                        fn call(
                            &mut self,
                            request: tonic::Request<super::ListDebtsRequest>,
                        ) -> Self::Future {
                            let inner = Arc::clone(&self.0);
                            let fut = async move {
                                <T as FinanceService>::list_debts(&inner, request).await
                            };
                            Box::pin(fut)
                        }
                    }
                    let accept_compression_encodings = self.accept_compression_encodings;
                    let send_compression_encodings = self.send_compression_encodings;
                    let max_decoding_message_size = self.max_decoding_message_size;
                    let max_encoding_message_size = self.max_encoding_message_size;
                    let inner = self.inner.clone();
                    let fut = async move {
                        let method = ListDebtsSvc(inner);
                        let codec = tonic::codec::ProstCodec::default();
                        let mut grpc = tonic::server::Grpc::new(codec)
                            .apply_compression_config(
                                accept_compression_encodings,
                                send_compression_encodings,
                            )
                            .apply_max_message_size_config(
                                max_decoding_message_size,
                                max_encoding_message_size,
                            );
                        let res = grpc.unary(method, req).await;
                        Ok(res)
                    };
                    Box::pin(fut)
                }
                "/finance.v1.FinanceService/GetDebt" => {
                    #[allow(non_camel_case_types)]
                    struct GetDebtSvc<T: FinanceService>(pub Arc<T>);
                    impl<
                        T: FinanceService,
                    > tonic::server::UnaryService<super::GetDebtRequest>
                    for GetDebtSvc<T> {
                        type Response = super::GetDebtResponse;
                        type Future = BoxFuture<
                            tonic::Response<Self::Response>,
                            tonic::Status,
                        >;
                        fn call(
                            &mut self,
                            request: tonic::Request<super::GetDebtRequest>,
                        ) -> Self::Future {
                            let inner = Arc::clone(&self.0);
                            let fut = async move {
                                <T as FinanceService>::get_debt(&inner, request).await
                            };
                            Box::pin(fut)
                        }
                    }
                    let accept_compression_encodings = self.accept_compression_encodings;
                    let send_compression_encodings = self.send_compression_encodings;
                    let max_decoding_message_size = self.max_decoding_message_size;
                    let max_encoding_message_size = self.max_encoding_message_size;
                    let inner = self.inner.clone();
                    let fut = async move {
                        let method = GetDebtSvc(inner);
                        let codec = tonic::codec::ProstCodec::default();
                        let mut grpc = tonic::server::Grpc::new(codec)
                            .apply_compression_config(
                                accept_compression_encodings,
                                send_compression_encodings,
                            )
                            .apply_max_message_size_config(
                                max_decoding_message_size,
                                max_encoding_message_size,
                            );
                        let res = grpc.unary(method, req).await;
                        Ok(res)
                    };
                    Box::pin(fut)
                }
                "/finance.v1.FinanceService/ListDebtPayments" => {
                    #[allow(non_camel_case_types)]
                    struct ListDebtPaymentsSvc<T: FinanceService>(pub Arc<T>);
                    impl<
                        T: FinanceService,
                    > tonic::server::UnaryService<super::ListDebtPaymentsRequest>
                    for ListDebtPaymentsSvc<T> {
                        type Response = super::ListDebtPaymentsResponse;
                        type Future = BoxFuture<
                            tonic::Response<Self::Response>,
                            tonic::Status,
                        >;
                        fn call(
                            &mut self,
                            request: tonic::Request<super::ListDebtPaymentsRequest>,
                        ) -> Self::Future {
                            let inner = Arc::clone(&self.0);
                            let fut = async move {
                                <T as FinanceService>::list_debt_payments(&inner, request)
                                    .await
                            };
                            Box::pin(fut)
                        }
                    }
                    let accept_compression_encodings = self.accept_compression_encodings;
                    let send_compression_encodings = self.send_compression_encodings;
                    let max_decoding_message_size = self.max_decoding_message_size;
                    let max_encoding_message_size = self.max_encoding_message_size;
                    let inner = self.inner.clone();
                    let fut = async move {
                        let method = ListDebtPaymentsSvc(inner);
                        let codec = tonic::codec::ProstCodec::default();
                        let mut grpc = tonic::server::Grpc::new(codec)
                            .apply_compression_config(
                                accept_compression_encodings,
                                send_compression_encodings,
                            )
                            .apply_max_message_size_config(
                                max_decoding_message_size,
                                max_encoding_message_size,
                            );
                        let res = grpc.unary(method, req).await;
                        Ok(res)
                    };
                    Box::pin(fut)
                }
                "/finance.v1.FinanceService/GetQuickAdd" => {
                    #[allow(non_camel_case_types)]
                    struct GetQuickAddSvc<T: FinanceService>(pub Arc<T>);
                    impl<
                        T: FinanceService,
                    > tonic::server::UnaryService<super::GetQuickAddRequest>
                    for GetQuickAddSvc<T> {
                        type Response = super::GetQuickAddResponse;
                        type Future = BoxFuture<
                            tonic::Response<Self::Response>,
                            tonic::Status,
                        >;
                        fn call(
                            &mut self,
                            request: tonic::Request<super::GetQuickAddRequest>,
                        ) -> Self::Future {
                            let inner = Arc::clone(&self.0);
                            let fut = async move {
                                <T as FinanceService>::get_quick_add(&inner, request).await
                            };
                            Box::pin(fut)
                        }
                    }
                    let accept_compression_encodings = self.accept_compression_encodings;
                    let send_compression_encodings = self.send_compression_encodings;
                    let max_decoding_message_size = self.max_decoding_message_size;
                    let max_encoding_message_size = self.max_encoding_message_size;
                    let inner = self.inner.clone();
                    let fut = async move {
                        let method = GetQuickAddSvc(inner);
                        let codec = tonic::codec::ProstCodec::default();
                        let mut grpc = tonic::server::Grpc::new(codec)
                            .apply_compression_config(
                                accept_compression_encodings,
                                send_compression_encodings,
                            )
                            .apply_max_message_size_config(
                                max_decoding_message_size,
                                max_encoding_message_size,
                            );
                        let res = grpc.unary(method, req).await;
                        Ok(res)
                    };
                    Box::pin(fut)
                }
                "/finance.v1.FinanceService/GetDashboard" => {
                    #[allow(non_camel_case_types)]
                    struct GetDashboardSvc<T: FinanceService>(pub Arc<T>);
                    impl<
                        T: FinanceService,
                    > tonic::server::UnaryService<super::GetDashboardRequest>
                    for GetDashboardSvc<T> {
                        type Response = super::GetDashboardResponse;
                        type Future = BoxFuture<
                            tonic::Response<Self::Response>,
                            tonic::Status,
                        >;
                        fn call(
                            &mut self,
                            request: tonic::Request<super::GetDashboardRequest>,
                        ) -> Self::Future {
                            let inner = Arc::clone(&self.0);
                            let fut = async move {
                                <T as FinanceService>::get_dashboard(&inner, request).await
                            };
                            Box::pin(fut)
                        }
                    }
                    let accept_compression_encodings = self.accept_compression_encodings;
                    let send_compression_encodings = self.send_compression_encodings;
                    let max_decoding_message_size = self.max_decoding_message_size;
                    let max_encoding_message_size = self.max_encoding_message_size;
                    let inner = self.inner.clone();
                    let fut = async move {
                        let method = GetDashboardSvc(inner);
                        let codec = tonic::codec::ProstCodec::default();
                        let mut grpc = tonic::server::Grpc::new(codec)
                            .apply_compression_config(
                                accept_compression_encodings,
                                send_compression_encodings,
                            )
                            .apply_max_message_size_config(
                                max_decoding_message_size,
                                max_encoding_message_size,
                            );
                        let res = grpc.unary(method, req).await;
                        Ok(res)
                    };
                    Box::pin(fut)
                }
                "/finance.v1.FinanceService/GetReport" => {
                    #[allow(non_camel_case_types)]
                    struct GetReportSvc<T: FinanceService>(pub Arc<T>);
                    impl<
                        T: FinanceService,
                    > tonic::server::UnaryService<super::GetReportRequest>
                    for GetReportSvc<T> {
                        type Response = super::GetReportResponse;
                        type Future = BoxFuture<
                            tonic::Response<Self::Response>,
                            tonic::Status,
                        >;
                        fn call(
                            &mut self,
                            request: tonic::Request<super::GetReportRequest>,
                        ) -> Self::Future {
                            let inner = Arc::clone(&self.0);
                            let fut = async move {
                                <T as FinanceService>::get_report(&inner, request).await
                            };
                            Box::pin(fut)
                        }
                    }
                    let accept_compression_encodings = self.accept_compression_encodings;
                    let send_compression_encodings = self.send_compression_encodings;
                    let max_decoding_message_size = self.max_decoding_message_size;
                    let max_encoding_message_size = self.max_encoding_message_size;
                    let inner = self.inner.clone();
                    let fut = async move {
                        let method = GetReportSvc(inner);
                        let codec = tonic::codec::ProstCodec::default();
                        let mut grpc = tonic::server::Grpc::new(codec)
                            .apply_compression_config(
                                accept_compression_encodings,
                                send_compression_encodings,
                            )
                            .apply_max_message_size_config(
                                max_decoding_message_size,
                                max_encoding_message_size,
                            );
                        let res = grpc.unary(method, req).await;
                        Ok(res)
                    };
                    Box::pin(fut)
                }
                "/finance.v1.FinanceService/ListSavingsGoals" => {
                    #[allow(non_camel_case_types)]
                    struct ListSavingsGoalsSvc<T: FinanceService>(pub Arc<T>);
                    impl<
                        T: FinanceService,
                    > tonic::server::UnaryService<super::ListSavingsGoalsRequest>
                    for ListSavingsGoalsSvc<T> {
                        type Response = super::ListSavingsGoalsResponse;
                        type Future = BoxFuture<
                            tonic::Response<Self::Response>,
                            tonic::Status,
                        >;
                        fn call(
                            &mut self,
                            request: tonic::Request<super::ListSavingsGoalsRequest>,
                        ) -> Self::Future {
                            let inner = Arc::clone(&self.0);
                            let fut = async move {
                                <T as FinanceService>::list_savings_goals(&inner, request)
                                    .await
                            };
                            Box::pin(fut)
                        }
                    }
                    let accept_compression_encodings = self.accept_compression_encodings;
                    let send_compression_encodings = self.send_compression_encodings;
                    let max_decoding_message_size = self.max_decoding_message_size;
                    let max_encoding_message_size = self.max_encoding_message_size;
                    let inner = self.inner.clone();
                    let fut = async move {
                        let method = ListSavingsGoalsSvc(inner);
                        let codec = tonic::codec::ProstCodec::default();
                        let mut grpc = tonic::server::Grpc::new(codec)
                            .apply_compression_config(
                                accept_compression_encodings,
                                send_compression_encodings,
                            )
                            .apply_max_message_size_config(
                                max_decoding_message_size,
                                max_encoding_message_size,
                            );
                        let res = grpc.unary(method, req).await;
                        Ok(res)
                    };
                    Box::pin(fut)
                }
                "/finance.v1.FinanceService/GetSavingsGoal" => {
                    #[allow(non_camel_case_types)]
                    struct GetSavingsGoalSvc<T: FinanceService>(pub Arc<T>);
                    impl<
                        T: FinanceService,
                    > tonic::server::UnaryService<super::GetSavingsGoalRequest>
                    for GetSavingsGoalSvc<T> {
                        type Response = super::GetSavingsGoalResponse;
                        type Future = BoxFuture<
                            tonic::Response<Self::Response>,
                            tonic::Status,
                        >;
                        fn call(
                            &mut self,
                            request: tonic::Request<super::GetSavingsGoalRequest>,
                        ) -> Self::Future {
                            let inner = Arc::clone(&self.0);
                            let fut = async move {
                                <T as FinanceService>::get_savings_goal(&inner, request)
                                    .await
                            };
                            Box::pin(fut)
                        }
                    }
                    let accept_compression_encodings = self.accept_compression_encodings;
                    let send_compression_encodings = self.send_compression_encodings;
                    let max_decoding_message_size = self.max_decoding_message_size;
                    let max_encoding_message_size = self.max_encoding_message_size;
                    let inner = self.inner.clone();
                    let fut = async move {
                        let method = GetSavingsGoalSvc(inner);
                        let codec = tonic::codec::ProstCodec::default();
                        let mut grpc = tonic::server::Grpc::new(codec)
                            .apply_compression_config(
                                accept_compression_encodings,
                                send_compression_encodings,
                            )
                            .apply_max_message_size_config(
                                max_decoding_message_size,
                                max_encoding_message_size,
                            );
                        let res = grpc.unary(method, req).await;
                        Ok(res)
                    };
                    Box::pin(fut)
                }
                "/finance.v1.FinanceService/ListSavingsEntries" => {
                    #[allow(non_camel_case_types)]
                    struct ListSavingsEntriesSvc<T: FinanceService>(pub Arc<T>);
                    impl<
                        T: FinanceService,
                    > tonic::server::UnaryService<super::ListSavingsEntriesRequest>
                    for ListSavingsEntriesSvc<T> {
                        type Response = super::ListSavingsEntriesResponse;
                        type Future = BoxFuture<
                            tonic::Response<Self::Response>,
                            tonic::Status,
                        >;
                        fn call(
                            &mut self,
                            request: tonic::Request<super::ListSavingsEntriesRequest>,
                        ) -> Self::Future {
                            let inner = Arc::clone(&self.0);
                            let fut = async move {
                                <T as FinanceService>::list_savings_entries(&inner, request)
                                    .await
                            };
                            Box::pin(fut)
                        }
                    }
                    let accept_compression_encodings = self.accept_compression_encodings;
                    let send_compression_encodings = self.send_compression_encodings;
                    let max_decoding_message_size = self.max_decoding_message_size;
                    let max_encoding_message_size = self.max_encoding_message_size;
                    let inner = self.inner.clone();
                    let fut = async move {
                        let method = ListSavingsEntriesSvc(inner);
                        let codec = tonic::codec::ProstCodec::default();
                        let mut grpc = tonic::server::Grpc::new(codec)
                            .apply_compression_config(
                                accept_compression_encodings,
                                send_compression_encodings,
                            )
                            .apply_max_message_size_config(
                                max_decoding_message_size,
                                max_encoding_message_size,
                            );
                        let res = grpc.unary(method, req).await;
                        Ok(res)
                    };
                    Box::pin(fut)
                }
                "/finance.v1.FinanceService/GetSavingsReport" => {
                    #[allow(non_camel_case_types)]
                    struct GetSavingsReportSvc<T: FinanceService>(pub Arc<T>);
                    impl<
                        T: FinanceService,
                    > tonic::server::UnaryService<super::GetSavingsReportRequest>
                    for GetSavingsReportSvc<T> {
                        type Response = super::GetSavingsReportResponse;
                        type Future = BoxFuture<
                            tonic::Response<Self::Response>,
                            tonic::Status,
                        >;
                        fn call(
                            &mut self,
                            request: tonic::Request<super::GetSavingsReportRequest>,
                        ) -> Self::Future {
                            let inner = Arc::clone(&self.0);
                            let fut = async move {
                                <T as FinanceService>::get_savings_report(&inner, request)
                                    .await
                            };
                            Box::pin(fut)
                        }
                    }
                    let accept_compression_encodings = self.accept_compression_encodings;
                    let send_compression_encodings = self.send_compression_encodings;
                    let max_decoding_message_size = self.max_decoding_message_size;
                    let max_encoding_message_size = self.max_encoding_message_size;
                    let inner = self.inner.clone();
                    let fut = async move {
                        let method = GetSavingsReportSvc(inner);
                        let codec = tonic::codec::ProstCodec::default();
                        let mut grpc = tonic::server::Grpc::new(codec)
                            .apply_compression_config(
                                accept_compression_encodings,
                                send_compression_encodings,
                            )
                            .apply_max_message_size_config(
                                max_decoding_message_size,
                                max_encoding_message_size,
                            );
                        let res = grpc.unary(method, req).await;
                        Ok(res)
                    };
                    Box::pin(fut)
                }
                "/finance.v1.FinanceService/StreamEvents" => {
                    #[allow(non_camel_case_types)]
                    struct StreamEventsSvc<T: FinanceService>(pub Arc<T>);
                    impl<
                        T: FinanceService,
                    > tonic::server::ServerStreamingService<super::StreamEventsRequest>
                    for StreamEventsSvc<T> {
                        type Response = super::StreamEventsResponse;
                        type ResponseStream = T::StreamEventsStream;
                        type Future = BoxFuture<
                            tonic::Response<Self::ResponseStream>,
                            tonic::Status,
                        >;
                        fn call(
                            &mut self,
                            request: tonic::Request<super::StreamEventsRequest>,
                        ) -> Self::Future {
                            let inner = Arc::clone(&self.0);
                            let fut = async move {
                                <T as FinanceService>::stream_events(&inner, request).await
                            };
                            Box::pin(fut)
                        }
                    }
                    let accept_compression_encodings = self.accept_compression_encodings;
                    let send_compression_encodings = self.send_compression_encodings;
                    let max_decoding_message_size = self.max_decoding_message_size;
                    let max_encoding_message_size = self.max_encoding_message_size;
                    let inner = self.inner.clone();
                    let fut = async move {
                        let method = StreamEventsSvc(inner);
                        let codec = tonic::codec::ProstCodec::default();
                        let mut grpc = tonic::server::Grpc::new(codec)
                            .apply_compression_config(
                                accept_compression_encodings,
                                send_compression_encodings,
                            )
                            .apply_max_message_size_config(
                                max_decoding_message_size,
                                max_encoding_message_size,
                            );
                        let res = grpc.server_streaming(method, req).await;
                        Ok(res)
                    };
                    Box::pin(fut)
                }
                "/finance.v1.FinanceService/GetSettings" => {
                    #[allow(non_camel_case_types)]
                    struct GetSettingsSvc<T: FinanceService>(pub Arc<T>);
                    impl<
                        T: FinanceService,
                    > tonic::server::UnaryService<super::GetSettingsRequest>
                    for GetSettingsSvc<T> {
                        type Response = super::GetSettingsResponse;
                        type Future = BoxFuture<
                            tonic::Response<Self::Response>,
                            tonic::Status,
                        >;
                        fn call(
                            &mut self,
                            request: tonic::Request<super::GetSettingsRequest>,
                        ) -> Self::Future {
                            let inner = Arc::clone(&self.0);
                            let fut = async move {
                                <T as FinanceService>::get_settings(&inner, request).await
                            };
                            Box::pin(fut)
                        }
                    }
                    let accept_compression_encodings = self.accept_compression_encodings;
                    let send_compression_encodings = self.send_compression_encodings;
                    let max_decoding_message_size = self.max_decoding_message_size;
                    let max_encoding_message_size = self.max_encoding_message_size;
                    let inner = self.inner.clone();
                    let fut = async move {
                        let method = GetSettingsSvc(inner);
                        let codec = tonic::codec::ProstCodec::default();
                        let mut grpc = tonic::server::Grpc::new(codec)
                            .apply_compression_config(
                                accept_compression_encodings,
                                send_compression_encodings,
                            )
                            .apply_max_message_size_config(
                                max_decoding_message_size,
                                max_encoding_message_size,
                            );
                        let res = grpc.unary(method, req).await;
                        Ok(res)
                    };
                    Box::pin(fut)
                }
                "/finance.v1.FinanceService/CreateAccount" => {
                    #[allow(non_camel_case_types)]
                    struct CreateAccountSvc<T: FinanceService>(pub Arc<T>);
                    impl<
                        T: FinanceService,
                    > tonic::server::UnaryService<super::CreateAccountRequest>
                    for CreateAccountSvc<T> {
                        type Response = super::CreateAccountResponse;
                        type Future = BoxFuture<
                            tonic::Response<Self::Response>,
                            tonic::Status,
                        >;
                        fn call(
                            &mut self,
                            request: tonic::Request<super::CreateAccountRequest>,
                        ) -> Self::Future {
                            let inner = Arc::clone(&self.0);
                            let fut = async move {
                                <T as FinanceService>::create_account(&inner, request).await
                            };
                            Box::pin(fut)
                        }
                    }
                    let accept_compression_encodings = self.accept_compression_encodings;
                    let send_compression_encodings = self.send_compression_encodings;
                    let max_decoding_message_size = self.max_decoding_message_size;
                    let max_encoding_message_size = self.max_encoding_message_size;
                    let inner = self.inner.clone();
                    let fut = async move {
                        let method = CreateAccountSvc(inner);
                        let codec = tonic::codec::ProstCodec::default();
                        let mut grpc = tonic::server::Grpc::new(codec)
                            .apply_compression_config(
                                accept_compression_encodings,
                                send_compression_encodings,
                            )
                            .apply_max_message_size_config(
                                max_decoding_message_size,
                                max_encoding_message_size,
                            );
                        let res = grpc.unary(method, req).await;
                        Ok(res)
                    };
                    Box::pin(fut)
                }
                "/finance.v1.FinanceService/UpdateAccount" => {
                    #[allow(non_camel_case_types)]
                    struct UpdateAccountSvc<T: FinanceService>(pub Arc<T>);
                    impl<
                        T: FinanceService,
                    > tonic::server::UnaryService<super::UpdateAccountRequest>
                    for UpdateAccountSvc<T> {
                        type Response = super::UpdateAccountResponse;
                        type Future = BoxFuture<
                            tonic::Response<Self::Response>,
                            tonic::Status,
                        >;
                        fn call(
                            &mut self,
                            request: tonic::Request<super::UpdateAccountRequest>,
                        ) -> Self::Future {
                            let inner = Arc::clone(&self.0);
                            let fut = async move {
                                <T as FinanceService>::update_account(&inner, request).await
                            };
                            Box::pin(fut)
                        }
                    }
                    let accept_compression_encodings = self.accept_compression_encodings;
                    let send_compression_encodings = self.send_compression_encodings;
                    let max_decoding_message_size = self.max_decoding_message_size;
                    let max_encoding_message_size = self.max_encoding_message_size;
                    let inner = self.inner.clone();
                    let fut = async move {
                        let method = UpdateAccountSvc(inner);
                        let codec = tonic::codec::ProstCodec::default();
                        let mut grpc = tonic::server::Grpc::new(codec)
                            .apply_compression_config(
                                accept_compression_encodings,
                                send_compression_encodings,
                            )
                            .apply_max_message_size_config(
                                max_decoding_message_size,
                                max_encoding_message_size,
                            );
                        let res = grpc.unary(method, req).await;
                        Ok(res)
                    };
                    Box::pin(fut)
                }
                "/finance.v1.FinanceService/AdjustAccountBalance" => {
                    #[allow(non_camel_case_types)]
                    struct AdjustAccountBalanceSvc<T: FinanceService>(pub Arc<T>);
                    impl<
                        T: FinanceService,
                    > tonic::server::UnaryService<super::AdjustAccountBalanceRequest>
                    for AdjustAccountBalanceSvc<T> {
                        type Response = super::AdjustAccountBalanceResponse;
                        type Future = BoxFuture<
                            tonic::Response<Self::Response>,
                            tonic::Status,
                        >;
                        fn call(
                            &mut self,
                            request: tonic::Request<super::AdjustAccountBalanceRequest>,
                        ) -> Self::Future {
                            let inner = Arc::clone(&self.0);
                            let fut = async move {
                                <T as FinanceService>::adjust_account_balance(
                                        &inner,
                                        request,
                                    )
                                    .await
                            };
                            Box::pin(fut)
                        }
                    }
                    let accept_compression_encodings = self.accept_compression_encodings;
                    let send_compression_encodings = self.send_compression_encodings;
                    let max_decoding_message_size = self.max_decoding_message_size;
                    let max_encoding_message_size = self.max_encoding_message_size;
                    let inner = self.inner.clone();
                    let fut = async move {
                        let method = AdjustAccountBalanceSvc(inner);
                        let codec = tonic::codec::ProstCodec::default();
                        let mut grpc = tonic::server::Grpc::new(codec)
                            .apply_compression_config(
                                accept_compression_encodings,
                                send_compression_encodings,
                            )
                            .apply_max_message_size_config(
                                max_decoding_message_size,
                                max_encoding_message_size,
                            );
                        let res = grpc.unary(method, req).await;
                        Ok(res)
                    };
                    Box::pin(fut)
                }
                "/finance.v1.FinanceService/SetAccountAccess" => {
                    #[allow(non_camel_case_types)]
                    struct SetAccountAccessSvc<T: FinanceService>(pub Arc<T>);
                    impl<
                        T: FinanceService,
                    > tonic::server::UnaryService<super::SetAccountAccessRequest>
                    for SetAccountAccessSvc<T> {
                        type Response = super::SetAccountAccessResponse;
                        type Future = BoxFuture<
                            tonic::Response<Self::Response>,
                            tonic::Status,
                        >;
                        fn call(
                            &mut self,
                            request: tonic::Request<super::SetAccountAccessRequest>,
                        ) -> Self::Future {
                            let inner = Arc::clone(&self.0);
                            let fut = async move {
                                <T as FinanceService>::set_account_access(&inner, request)
                                    .await
                            };
                            Box::pin(fut)
                        }
                    }
                    let accept_compression_encodings = self.accept_compression_encodings;
                    let send_compression_encodings = self.send_compression_encodings;
                    let max_decoding_message_size = self.max_decoding_message_size;
                    let max_encoding_message_size = self.max_encoding_message_size;
                    let inner = self.inner.clone();
                    let fut = async move {
                        let method = SetAccountAccessSvc(inner);
                        let codec = tonic::codec::ProstCodec::default();
                        let mut grpc = tonic::server::Grpc::new(codec)
                            .apply_compression_config(
                                accept_compression_encodings,
                                send_compression_encodings,
                            )
                            .apply_max_message_size_config(
                                max_decoding_message_size,
                                max_encoding_message_size,
                            );
                        let res = grpc.unary(method, req).await;
                        Ok(res)
                    };
                    Box::pin(fut)
                }
                "/finance.v1.FinanceService/ArchiveAccount" => {
                    #[allow(non_camel_case_types)]
                    struct ArchiveAccountSvc<T: FinanceService>(pub Arc<T>);
                    impl<
                        T: FinanceService,
                    > tonic::server::UnaryService<super::ArchiveAccountRequest>
                    for ArchiveAccountSvc<T> {
                        type Response = super::ArchiveAccountResponse;
                        type Future = BoxFuture<
                            tonic::Response<Self::Response>,
                            tonic::Status,
                        >;
                        fn call(
                            &mut self,
                            request: tonic::Request<super::ArchiveAccountRequest>,
                        ) -> Self::Future {
                            let inner = Arc::clone(&self.0);
                            let fut = async move {
                                <T as FinanceService>::archive_account(&inner, request)
                                    .await
                            };
                            Box::pin(fut)
                        }
                    }
                    let accept_compression_encodings = self.accept_compression_encodings;
                    let send_compression_encodings = self.send_compression_encodings;
                    let max_decoding_message_size = self.max_decoding_message_size;
                    let max_encoding_message_size = self.max_encoding_message_size;
                    let inner = self.inner.clone();
                    let fut = async move {
                        let method = ArchiveAccountSvc(inner);
                        let codec = tonic::codec::ProstCodec::default();
                        let mut grpc = tonic::server::Grpc::new(codec)
                            .apply_compression_config(
                                accept_compression_encodings,
                                send_compression_encodings,
                            )
                            .apply_max_message_size_config(
                                max_decoding_message_size,
                                max_encoding_message_size,
                            );
                        let res = grpc.unary(method, req).await;
                        Ok(res)
                    };
                    Box::pin(fut)
                }
                "/finance.v1.FinanceService/RestoreAccount" => {
                    #[allow(non_camel_case_types)]
                    struct RestoreAccountSvc<T: FinanceService>(pub Arc<T>);
                    impl<
                        T: FinanceService,
                    > tonic::server::UnaryService<super::RestoreAccountRequest>
                    for RestoreAccountSvc<T> {
                        type Response = super::RestoreAccountResponse;
                        type Future = BoxFuture<
                            tonic::Response<Self::Response>,
                            tonic::Status,
                        >;
                        fn call(
                            &mut self,
                            request: tonic::Request<super::RestoreAccountRequest>,
                        ) -> Self::Future {
                            let inner = Arc::clone(&self.0);
                            let fut = async move {
                                <T as FinanceService>::restore_account(&inner, request)
                                    .await
                            };
                            Box::pin(fut)
                        }
                    }
                    let accept_compression_encodings = self.accept_compression_encodings;
                    let send_compression_encodings = self.send_compression_encodings;
                    let max_decoding_message_size = self.max_decoding_message_size;
                    let max_encoding_message_size = self.max_encoding_message_size;
                    let inner = self.inner.clone();
                    let fut = async move {
                        let method = RestoreAccountSvc(inner);
                        let codec = tonic::codec::ProstCodec::default();
                        let mut grpc = tonic::server::Grpc::new(codec)
                            .apply_compression_config(
                                accept_compression_encodings,
                                send_compression_encodings,
                            )
                            .apply_max_message_size_config(
                                max_decoding_message_size,
                                max_encoding_message_size,
                            );
                        let res = grpc.unary(method, req).await;
                        Ok(res)
                    };
                    Box::pin(fut)
                }
                "/finance.v1.FinanceService/DeleteAccount" => {
                    #[allow(non_camel_case_types)]
                    struct DeleteAccountSvc<T: FinanceService>(pub Arc<T>);
                    impl<
                        T: FinanceService,
                    > tonic::server::UnaryService<super::DeleteAccountRequest>
                    for DeleteAccountSvc<T> {
                        type Response = super::DeleteAccountResponse;
                        type Future = BoxFuture<
                            tonic::Response<Self::Response>,
                            tonic::Status,
                        >;
                        fn call(
                            &mut self,
                            request: tonic::Request<super::DeleteAccountRequest>,
                        ) -> Self::Future {
                            let inner = Arc::clone(&self.0);
                            let fut = async move {
                                <T as FinanceService>::delete_account(&inner, request).await
                            };
                            Box::pin(fut)
                        }
                    }
                    let accept_compression_encodings = self.accept_compression_encodings;
                    let send_compression_encodings = self.send_compression_encodings;
                    let max_decoding_message_size = self.max_decoding_message_size;
                    let max_encoding_message_size = self.max_encoding_message_size;
                    let inner = self.inner.clone();
                    let fut = async move {
                        let method = DeleteAccountSvc(inner);
                        let codec = tonic::codec::ProstCodec::default();
                        let mut grpc = tonic::server::Grpc::new(codec)
                            .apply_compression_config(
                                accept_compression_encodings,
                                send_compression_encodings,
                            )
                            .apply_max_message_size_config(
                                max_decoding_message_size,
                                max_encoding_message_size,
                            );
                        let res = grpc.unary(method, req).await;
                        Ok(res)
                    };
                    Box::pin(fut)
                }
                "/finance.v1.FinanceService/CreateCategory" => {
                    #[allow(non_camel_case_types)]
                    struct CreateCategorySvc<T: FinanceService>(pub Arc<T>);
                    impl<
                        T: FinanceService,
                    > tonic::server::UnaryService<super::CreateCategoryRequest>
                    for CreateCategorySvc<T> {
                        type Response = super::CreateCategoryResponse;
                        type Future = BoxFuture<
                            tonic::Response<Self::Response>,
                            tonic::Status,
                        >;
                        fn call(
                            &mut self,
                            request: tonic::Request<super::CreateCategoryRequest>,
                        ) -> Self::Future {
                            let inner = Arc::clone(&self.0);
                            let fut = async move {
                                <T as FinanceService>::create_category(&inner, request)
                                    .await
                            };
                            Box::pin(fut)
                        }
                    }
                    let accept_compression_encodings = self.accept_compression_encodings;
                    let send_compression_encodings = self.send_compression_encodings;
                    let max_decoding_message_size = self.max_decoding_message_size;
                    let max_encoding_message_size = self.max_encoding_message_size;
                    let inner = self.inner.clone();
                    let fut = async move {
                        let method = CreateCategorySvc(inner);
                        let codec = tonic::codec::ProstCodec::default();
                        let mut grpc = tonic::server::Grpc::new(codec)
                            .apply_compression_config(
                                accept_compression_encodings,
                                send_compression_encodings,
                            )
                            .apply_max_message_size_config(
                                max_decoding_message_size,
                                max_encoding_message_size,
                            );
                        let res = grpc.unary(method, req).await;
                        Ok(res)
                    };
                    Box::pin(fut)
                }
                "/finance.v1.FinanceService/UpdateCategory" => {
                    #[allow(non_camel_case_types)]
                    struct UpdateCategorySvc<T: FinanceService>(pub Arc<T>);
                    impl<
                        T: FinanceService,
                    > tonic::server::UnaryService<super::UpdateCategoryRequest>
                    for UpdateCategorySvc<T> {
                        type Response = super::UpdateCategoryResponse;
                        type Future = BoxFuture<
                            tonic::Response<Self::Response>,
                            tonic::Status,
                        >;
                        fn call(
                            &mut self,
                            request: tonic::Request<super::UpdateCategoryRequest>,
                        ) -> Self::Future {
                            let inner = Arc::clone(&self.0);
                            let fut = async move {
                                <T as FinanceService>::update_category(&inner, request)
                                    .await
                            };
                            Box::pin(fut)
                        }
                    }
                    let accept_compression_encodings = self.accept_compression_encodings;
                    let send_compression_encodings = self.send_compression_encodings;
                    let max_decoding_message_size = self.max_decoding_message_size;
                    let max_encoding_message_size = self.max_encoding_message_size;
                    let inner = self.inner.clone();
                    let fut = async move {
                        let method = UpdateCategorySvc(inner);
                        let codec = tonic::codec::ProstCodec::default();
                        let mut grpc = tonic::server::Grpc::new(codec)
                            .apply_compression_config(
                                accept_compression_encodings,
                                send_compression_encodings,
                            )
                            .apply_max_message_size_config(
                                max_decoding_message_size,
                                max_encoding_message_size,
                            );
                        let res = grpc.unary(method, req).await;
                        Ok(res)
                    };
                    Box::pin(fut)
                }
                "/finance.v1.FinanceService/ArchiveCategory" => {
                    #[allow(non_camel_case_types)]
                    struct ArchiveCategorySvc<T: FinanceService>(pub Arc<T>);
                    impl<
                        T: FinanceService,
                    > tonic::server::UnaryService<super::ArchiveCategoryRequest>
                    for ArchiveCategorySvc<T> {
                        type Response = super::ArchiveCategoryResponse;
                        type Future = BoxFuture<
                            tonic::Response<Self::Response>,
                            tonic::Status,
                        >;
                        fn call(
                            &mut self,
                            request: tonic::Request<super::ArchiveCategoryRequest>,
                        ) -> Self::Future {
                            let inner = Arc::clone(&self.0);
                            let fut = async move {
                                <T as FinanceService>::archive_category(&inner, request)
                                    .await
                            };
                            Box::pin(fut)
                        }
                    }
                    let accept_compression_encodings = self.accept_compression_encodings;
                    let send_compression_encodings = self.send_compression_encodings;
                    let max_decoding_message_size = self.max_decoding_message_size;
                    let max_encoding_message_size = self.max_encoding_message_size;
                    let inner = self.inner.clone();
                    let fut = async move {
                        let method = ArchiveCategorySvc(inner);
                        let codec = tonic::codec::ProstCodec::default();
                        let mut grpc = tonic::server::Grpc::new(codec)
                            .apply_compression_config(
                                accept_compression_encodings,
                                send_compression_encodings,
                            )
                            .apply_max_message_size_config(
                                max_decoding_message_size,
                                max_encoding_message_size,
                            );
                        let res = grpc.unary(method, req).await;
                        Ok(res)
                    };
                    Box::pin(fut)
                }
                "/finance.v1.FinanceService/RestoreCategory" => {
                    #[allow(non_camel_case_types)]
                    struct RestoreCategorySvc<T: FinanceService>(pub Arc<T>);
                    impl<
                        T: FinanceService,
                    > tonic::server::UnaryService<super::RestoreCategoryRequest>
                    for RestoreCategorySvc<T> {
                        type Response = super::RestoreCategoryResponse;
                        type Future = BoxFuture<
                            tonic::Response<Self::Response>,
                            tonic::Status,
                        >;
                        fn call(
                            &mut self,
                            request: tonic::Request<super::RestoreCategoryRequest>,
                        ) -> Self::Future {
                            let inner = Arc::clone(&self.0);
                            let fut = async move {
                                <T as FinanceService>::restore_category(&inner, request)
                                    .await
                            };
                            Box::pin(fut)
                        }
                    }
                    let accept_compression_encodings = self.accept_compression_encodings;
                    let send_compression_encodings = self.send_compression_encodings;
                    let max_decoding_message_size = self.max_decoding_message_size;
                    let max_encoding_message_size = self.max_encoding_message_size;
                    let inner = self.inner.clone();
                    let fut = async move {
                        let method = RestoreCategorySvc(inner);
                        let codec = tonic::codec::ProstCodec::default();
                        let mut grpc = tonic::server::Grpc::new(codec)
                            .apply_compression_config(
                                accept_compression_encodings,
                                send_compression_encodings,
                            )
                            .apply_max_message_size_config(
                                max_decoding_message_size,
                                max_encoding_message_size,
                            );
                        let res = grpc.unary(method, req).await;
                        Ok(res)
                    };
                    Box::pin(fut)
                }
                "/finance.v1.FinanceService/DeleteCategory" => {
                    #[allow(non_camel_case_types)]
                    struct DeleteCategorySvc<T: FinanceService>(pub Arc<T>);
                    impl<
                        T: FinanceService,
                    > tonic::server::UnaryService<super::DeleteCategoryRequest>
                    for DeleteCategorySvc<T> {
                        type Response = super::DeleteCategoryResponse;
                        type Future = BoxFuture<
                            tonic::Response<Self::Response>,
                            tonic::Status,
                        >;
                        fn call(
                            &mut self,
                            request: tonic::Request<super::DeleteCategoryRequest>,
                        ) -> Self::Future {
                            let inner = Arc::clone(&self.0);
                            let fut = async move {
                                <T as FinanceService>::delete_category(&inner, request)
                                    .await
                            };
                            Box::pin(fut)
                        }
                    }
                    let accept_compression_encodings = self.accept_compression_encodings;
                    let send_compression_encodings = self.send_compression_encodings;
                    let max_decoding_message_size = self.max_decoding_message_size;
                    let max_encoding_message_size = self.max_encoding_message_size;
                    let inner = self.inner.clone();
                    let fut = async move {
                        let method = DeleteCategorySvc(inner);
                        let codec = tonic::codec::ProstCodec::default();
                        let mut grpc = tonic::server::Grpc::new(codec)
                            .apply_compression_config(
                                accept_compression_encodings,
                                send_compression_encodings,
                            )
                            .apply_max_message_size_config(
                                max_decoding_message_size,
                                max_encoding_message_size,
                            );
                        let res = grpc.unary(method, req).await;
                        Ok(res)
                    };
                    Box::pin(fut)
                }
                "/finance.v1.FinanceService/ReassignCategory" => {
                    #[allow(non_camel_case_types)]
                    struct ReassignCategorySvc<T: FinanceService>(pub Arc<T>);
                    impl<
                        T: FinanceService,
                    > tonic::server::UnaryService<super::ReassignCategoryRequest>
                    for ReassignCategorySvc<T> {
                        type Response = super::ReassignCategoryResponse;
                        type Future = BoxFuture<
                            tonic::Response<Self::Response>,
                            tonic::Status,
                        >;
                        fn call(
                            &mut self,
                            request: tonic::Request<super::ReassignCategoryRequest>,
                        ) -> Self::Future {
                            let inner = Arc::clone(&self.0);
                            let fut = async move {
                                <T as FinanceService>::reassign_category(&inner, request)
                                    .await
                            };
                            Box::pin(fut)
                        }
                    }
                    let accept_compression_encodings = self.accept_compression_encodings;
                    let send_compression_encodings = self.send_compression_encodings;
                    let max_decoding_message_size = self.max_decoding_message_size;
                    let max_encoding_message_size = self.max_encoding_message_size;
                    let inner = self.inner.clone();
                    let fut = async move {
                        let method = ReassignCategorySvc(inner);
                        let codec = tonic::codec::ProstCodec::default();
                        let mut grpc = tonic::server::Grpc::new(codec)
                            .apply_compression_config(
                                accept_compression_encodings,
                                send_compression_encodings,
                            )
                            .apply_max_message_size_config(
                                max_decoding_message_size,
                                max_encoding_message_size,
                            );
                        let res = grpc.unary(method, req).await;
                        Ok(res)
                    };
                    Box::pin(fut)
                }
                "/finance.v1.FinanceService/PreviewAccountMove" => {
                    #[allow(non_camel_case_types)]
                    struct PreviewAccountMoveSvc<T: FinanceService>(pub Arc<T>);
                    impl<
                        T: FinanceService,
                    > tonic::server::UnaryService<super::PreviewAccountMoveRequest>
                    for PreviewAccountMoveSvc<T> {
                        type Response = super::PreviewAccountMoveResponse;
                        type Future = BoxFuture<
                            tonic::Response<Self::Response>,
                            tonic::Status,
                        >;
                        fn call(
                            &mut self,
                            request: tonic::Request<super::PreviewAccountMoveRequest>,
                        ) -> Self::Future {
                            let inner = Arc::clone(&self.0);
                            let fut = async move {
                                <T as FinanceService>::preview_account_move(&inner, request)
                                    .await
                            };
                            Box::pin(fut)
                        }
                    }
                    let accept_compression_encodings = self.accept_compression_encodings;
                    let send_compression_encodings = self.send_compression_encodings;
                    let max_decoding_message_size = self.max_decoding_message_size;
                    let max_encoding_message_size = self.max_encoding_message_size;
                    let inner = self.inner.clone();
                    let fut = async move {
                        let method = PreviewAccountMoveSvc(inner);
                        let codec = tonic::codec::ProstCodec::default();
                        let mut grpc = tonic::server::Grpc::new(codec)
                            .apply_compression_config(
                                accept_compression_encodings,
                                send_compression_encodings,
                            )
                            .apply_max_message_size_config(
                                max_decoding_message_size,
                                max_encoding_message_size,
                            );
                        let res = grpc.unary(method, req).await;
                        Ok(res)
                    };
                    Box::pin(fut)
                }
                "/finance.v1.FinanceService/MoveAccounts" => {
                    #[allow(non_camel_case_types)]
                    struct MoveAccountsSvc<T: FinanceService>(pub Arc<T>);
                    impl<
                        T: FinanceService,
                    > tonic::server::UnaryService<super::MoveAccountsRequest>
                    for MoveAccountsSvc<T> {
                        type Response = super::MoveAccountsResponse;
                        type Future = BoxFuture<
                            tonic::Response<Self::Response>,
                            tonic::Status,
                        >;
                        fn call(
                            &mut self,
                            request: tonic::Request<super::MoveAccountsRequest>,
                        ) -> Self::Future {
                            let inner = Arc::clone(&self.0);
                            let fut = async move {
                                <T as FinanceService>::move_accounts(&inner, request).await
                            };
                            Box::pin(fut)
                        }
                    }
                    let accept_compression_encodings = self.accept_compression_encodings;
                    let send_compression_encodings = self.send_compression_encodings;
                    let max_decoding_message_size = self.max_decoding_message_size;
                    let max_encoding_message_size = self.max_encoding_message_size;
                    let inner = self.inner.clone();
                    let fut = async move {
                        let method = MoveAccountsSvc(inner);
                        let codec = tonic::codec::ProstCodec::default();
                        let mut grpc = tonic::server::Grpc::new(codec)
                            .apply_compression_config(
                                accept_compression_encodings,
                                send_compression_encodings,
                            )
                            .apply_max_message_size_config(
                                max_decoding_message_size,
                                max_encoding_message_size,
                            );
                        let res = grpc.unary(method, req).await;
                        Ok(res)
                    };
                    Box::pin(fut)
                }
                "/finance.v1.FinanceService/CreateTransaction" => {
                    #[allow(non_camel_case_types)]
                    struct CreateTransactionSvc<T: FinanceService>(pub Arc<T>);
                    impl<
                        T: FinanceService,
                    > tonic::server::UnaryService<super::CreateTransactionRequest>
                    for CreateTransactionSvc<T> {
                        type Response = super::CreateTransactionResponse;
                        type Future = BoxFuture<
                            tonic::Response<Self::Response>,
                            tonic::Status,
                        >;
                        fn call(
                            &mut self,
                            request: tonic::Request<super::CreateTransactionRequest>,
                        ) -> Self::Future {
                            let inner = Arc::clone(&self.0);
                            let fut = async move {
                                <T as FinanceService>::create_transaction(&inner, request)
                                    .await
                            };
                            Box::pin(fut)
                        }
                    }
                    let accept_compression_encodings = self.accept_compression_encodings;
                    let send_compression_encodings = self.send_compression_encodings;
                    let max_decoding_message_size = self.max_decoding_message_size;
                    let max_encoding_message_size = self.max_encoding_message_size;
                    let inner = self.inner.clone();
                    let fut = async move {
                        let method = CreateTransactionSvc(inner);
                        let codec = tonic::codec::ProstCodec::default();
                        let mut grpc = tonic::server::Grpc::new(codec)
                            .apply_compression_config(
                                accept_compression_encodings,
                                send_compression_encodings,
                            )
                            .apply_max_message_size_config(
                                max_decoding_message_size,
                                max_encoding_message_size,
                            );
                        let res = grpc.unary(method, req).await;
                        Ok(res)
                    };
                    Box::pin(fut)
                }
                "/finance.v1.FinanceService/UpdateTransaction" => {
                    #[allow(non_camel_case_types)]
                    struct UpdateTransactionSvc<T: FinanceService>(pub Arc<T>);
                    impl<
                        T: FinanceService,
                    > tonic::server::UnaryService<super::UpdateTransactionRequest>
                    for UpdateTransactionSvc<T> {
                        type Response = super::UpdateTransactionResponse;
                        type Future = BoxFuture<
                            tonic::Response<Self::Response>,
                            tonic::Status,
                        >;
                        fn call(
                            &mut self,
                            request: tonic::Request<super::UpdateTransactionRequest>,
                        ) -> Self::Future {
                            let inner = Arc::clone(&self.0);
                            let fut = async move {
                                <T as FinanceService>::update_transaction(&inner, request)
                                    .await
                            };
                            Box::pin(fut)
                        }
                    }
                    let accept_compression_encodings = self.accept_compression_encodings;
                    let send_compression_encodings = self.send_compression_encodings;
                    let max_decoding_message_size = self.max_decoding_message_size;
                    let max_encoding_message_size = self.max_encoding_message_size;
                    let inner = self.inner.clone();
                    let fut = async move {
                        let method = UpdateTransactionSvc(inner);
                        let codec = tonic::codec::ProstCodec::default();
                        let mut grpc = tonic::server::Grpc::new(codec)
                            .apply_compression_config(
                                accept_compression_encodings,
                                send_compression_encodings,
                            )
                            .apply_max_message_size_config(
                                max_decoding_message_size,
                                max_encoding_message_size,
                            );
                        let res = grpc.unary(method, req).await;
                        Ok(res)
                    };
                    Box::pin(fut)
                }
                "/finance.v1.FinanceService/ListTransactionEvents" => {
                    #[allow(non_camel_case_types)]
                    struct ListTransactionEventsSvc<T: FinanceService>(pub Arc<T>);
                    impl<
                        T: FinanceService,
                    > tonic::server::UnaryService<super::ListTransactionEventsRequest>
                    for ListTransactionEventsSvc<T> {
                        type Response = super::ListTransactionEventsResponse;
                        type Future = BoxFuture<
                            tonic::Response<Self::Response>,
                            tonic::Status,
                        >;
                        fn call(
                            &mut self,
                            request: tonic::Request<super::ListTransactionEventsRequest>,
                        ) -> Self::Future {
                            let inner = Arc::clone(&self.0);
                            let fut = async move {
                                <T as FinanceService>::list_transaction_events(
                                        &inner,
                                        request,
                                    )
                                    .await
                            };
                            Box::pin(fut)
                        }
                    }
                    let accept_compression_encodings = self.accept_compression_encodings;
                    let send_compression_encodings = self.send_compression_encodings;
                    let max_decoding_message_size = self.max_decoding_message_size;
                    let max_encoding_message_size = self.max_encoding_message_size;
                    let inner = self.inner.clone();
                    let fut = async move {
                        let method = ListTransactionEventsSvc(inner);
                        let codec = tonic::codec::ProstCodec::default();
                        let mut grpc = tonic::server::Grpc::new(codec)
                            .apply_compression_config(
                                accept_compression_encodings,
                                send_compression_encodings,
                            )
                            .apply_max_message_size_config(
                                max_decoding_message_size,
                                max_encoding_message_size,
                            );
                        let res = grpc.unary(method, req).await;
                        Ok(res)
                    };
                    Box::pin(fut)
                }
                "/finance.v1.FinanceService/ListTransactionsBySource" => {
                    #[allow(non_camel_case_types)]
                    struct ListTransactionsBySourceSvc<T: FinanceService>(pub Arc<T>);
                    impl<
                        T: FinanceService,
                    > tonic::server::UnaryService<super::ListTransactionsBySourceRequest>
                    for ListTransactionsBySourceSvc<T> {
                        type Response = super::ListTransactionsBySourceResponse;
                        type Future = BoxFuture<
                            tonic::Response<Self::Response>,
                            tonic::Status,
                        >;
                        fn call(
                            &mut self,
                            request: tonic::Request<
                                super::ListTransactionsBySourceRequest,
                            >,
                        ) -> Self::Future {
                            let inner = Arc::clone(&self.0);
                            let fut = async move {
                                <T as FinanceService>::list_transactions_by_source(
                                        &inner,
                                        request,
                                    )
                                    .await
                            };
                            Box::pin(fut)
                        }
                    }
                    let accept_compression_encodings = self.accept_compression_encodings;
                    let send_compression_encodings = self.send_compression_encodings;
                    let max_decoding_message_size = self.max_decoding_message_size;
                    let max_encoding_message_size = self.max_encoding_message_size;
                    let inner = self.inner.clone();
                    let fut = async move {
                        let method = ListTransactionsBySourceSvc(inner);
                        let codec = tonic::codec::ProstCodec::default();
                        let mut grpc = tonic::server::Grpc::new(codec)
                            .apply_compression_config(
                                accept_compression_encodings,
                                send_compression_encodings,
                            )
                            .apply_max_message_size_config(
                                max_decoding_message_size,
                                max_encoding_message_size,
                            );
                        let res = grpc.unary(method, req).await;
                        Ok(res)
                    };
                    Box::pin(fut)
                }
                "/finance.v1.FinanceService/ResetWorkspaceData" => {
                    #[allow(non_camel_case_types)]
                    struct ResetWorkspaceDataSvc<T: FinanceService>(pub Arc<T>);
                    impl<
                        T: FinanceService,
                    > tonic::server::UnaryService<super::ResetWorkspaceDataRequest>
                    for ResetWorkspaceDataSvc<T> {
                        type Response = super::ResetWorkspaceDataResponse;
                        type Future = BoxFuture<
                            tonic::Response<Self::Response>,
                            tonic::Status,
                        >;
                        fn call(
                            &mut self,
                            request: tonic::Request<super::ResetWorkspaceDataRequest>,
                        ) -> Self::Future {
                            let inner = Arc::clone(&self.0);
                            let fut = async move {
                                <T as FinanceService>::reset_workspace_data(&inner, request)
                                    .await
                            };
                            Box::pin(fut)
                        }
                    }
                    let accept_compression_encodings = self.accept_compression_encodings;
                    let send_compression_encodings = self.send_compression_encodings;
                    let max_decoding_message_size = self.max_decoding_message_size;
                    let max_encoding_message_size = self.max_encoding_message_size;
                    let inner = self.inner.clone();
                    let fut = async move {
                        let method = ResetWorkspaceDataSvc(inner);
                        let codec = tonic::codec::ProstCodec::default();
                        let mut grpc = tonic::server::Grpc::new(codec)
                            .apply_compression_config(
                                accept_compression_encodings,
                                send_compression_encodings,
                            )
                            .apply_max_message_size_config(
                                max_decoding_message_size,
                                max_encoding_message_size,
                            );
                        let res = grpc.unary(method, req).await;
                        Ok(res)
                    };
                    Box::pin(fut)
                }
                "/finance.v1.FinanceService/DeleteTransaction" => {
                    #[allow(non_camel_case_types)]
                    struct DeleteTransactionSvc<T: FinanceService>(pub Arc<T>);
                    impl<
                        T: FinanceService,
                    > tonic::server::UnaryService<super::DeleteTransactionRequest>
                    for DeleteTransactionSvc<T> {
                        type Response = super::DeleteTransactionResponse;
                        type Future = BoxFuture<
                            tonic::Response<Self::Response>,
                            tonic::Status,
                        >;
                        fn call(
                            &mut self,
                            request: tonic::Request<super::DeleteTransactionRequest>,
                        ) -> Self::Future {
                            let inner = Arc::clone(&self.0);
                            let fut = async move {
                                <T as FinanceService>::delete_transaction(&inner, request)
                                    .await
                            };
                            Box::pin(fut)
                        }
                    }
                    let accept_compression_encodings = self.accept_compression_encodings;
                    let send_compression_encodings = self.send_compression_encodings;
                    let max_decoding_message_size = self.max_decoding_message_size;
                    let max_encoding_message_size = self.max_encoding_message_size;
                    let inner = self.inner.clone();
                    let fut = async move {
                        let method = DeleteTransactionSvc(inner);
                        let codec = tonic::codec::ProstCodec::default();
                        let mut grpc = tonic::server::Grpc::new(codec)
                            .apply_compression_config(
                                accept_compression_encodings,
                                send_compression_encodings,
                            )
                            .apply_max_message_size_config(
                                max_decoding_message_size,
                                max_encoding_message_size,
                            );
                        let res = grpc.unary(method, req).await;
                        Ok(res)
                    };
                    Box::pin(fut)
                }
                "/finance.v1.FinanceService/UndoDeleteTransaction" => {
                    #[allow(non_camel_case_types)]
                    struct UndoDeleteTransactionSvc<T: FinanceService>(pub Arc<T>);
                    impl<
                        T: FinanceService,
                    > tonic::server::UnaryService<super::UndoDeleteTransactionRequest>
                    for UndoDeleteTransactionSvc<T> {
                        type Response = super::UndoDeleteTransactionResponse;
                        type Future = BoxFuture<
                            tonic::Response<Self::Response>,
                            tonic::Status,
                        >;
                        fn call(
                            &mut self,
                            request: tonic::Request<super::UndoDeleteTransactionRequest>,
                        ) -> Self::Future {
                            let inner = Arc::clone(&self.0);
                            let fut = async move {
                                <T as FinanceService>::undo_delete_transaction(
                                        &inner,
                                        request,
                                    )
                                    .await
                            };
                            Box::pin(fut)
                        }
                    }
                    let accept_compression_encodings = self.accept_compression_encodings;
                    let send_compression_encodings = self.send_compression_encodings;
                    let max_decoding_message_size = self.max_decoding_message_size;
                    let max_encoding_message_size = self.max_encoding_message_size;
                    let inner = self.inner.clone();
                    let fut = async move {
                        let method = UndoDeleteTransactionSvc(inner);
                        let codec = tonic::codec::ProstCodec::default();
                        let mut grpc = tonic::server::Grpc::new(codec)
                            .apply_compression_config(
                                accept_compression_encodings,
                                send_compression_encodings,
                            )
                            .apply_max_message_size_config(
                                max_decoding_message_size,
                                max_encoding_message_size,
                            );
                        let res = grpc.unary(method, req).await;
                        Ok(res)
                    };
                    Box::pin(fut)
                }
                "/finance.v1.FinanceService/CompleteTransaction" => {
                    #[allow(non_camel_case_types)]
                    struct CompleteTransactionSvc<T: FinanceService>(pub Arc<T>);
                    impl<
                        T: FinanceService,
                    > tonic::server::UnaryService<super::CompleteTransactionRequest>
                    for CompleteTransactionSvc<T> {
                        type Response = super::CompleteTransactionResponse;
                        type Future = BoxFuture<
                            tonic::Response<Self::Response>,
                            tonic::Status,
                        >;
                        fn call(
                            &mut self,
                            request: tonic::Request<super::CompleteTransactionRequest>,
                        ) -> Self::Future {
                            let inner = Arc::clone(&self.0);
                            let fut = async move {
                                <T as FinanceService>::complete_transaction(&inner, request)
                                    .await
                            };
                            Box::pin(fut)
                        }
                    }
                    let accept_compression_encodings = self.accept_compression_encodings;
                    let send_compression_encodings = self.send_compression_encodings;
                    let max_decoding_message_size = self.max_decoding_message_size;
                    let max_encoding_message_size = self.max_encoding_message_size;
                    let inner = self.inner.clone();
                    let fut = async move {
                        let method = CompleteTransactionSvc(inner);
                        let codec = tonic::codec::ProstCodec::default();
                        let mut grpc = tonic::server::Grpc::new(codec)
                            .apply_compression_config(
                                accept_compression_encodings,
                                send_compression_encodings,
                            )
                            .apply_max_message_size_config(
                                max_decoding_message_size,
                                max_encoding_message_size,
                            );
                        let res = grpc.unary(method, req).await;
                        Ok(res)
                    };
                    Box::pin(fut)
                }
                "/finance.v1.FinanceService/CreateRefund" => {
                    #[allow(non_camel_case_types)]
                    struct CreateRefundSvc<T: FinanceService>(pub Arc<T>);
                    impl<
                        T: FinanceService,
                    > tonic::server::UnaryService<super::CreateRefundRequest>
                    for CreateRefundSvc<T> {
                        type Response = super::CreateRefundResponse;
                        type Future = BoxFuture<
                            tonic::Response<Self::Response>,
                            tonic::Status,
                        >;
                        fn call(
                            &mut self,
                            request: tonic::Request<super::CreateRefundRequest>,
                        ) -> Self::Future {
                            let inner = Arc::clone(&self.0);
                            let fut = async move {
                                <T as FinanceService>::create_refund(&inner, request).await
                            };
                            Box::pin(fut)
                        }
                    }
                    let accept_compression_encodings = self.accept_compression_encodings;
                    let send_compression_encodings = self.send_compression_encodings;
                    let max_decoding_message_size = self.max_decoding_message_size;
                    let max_encoding_message_size = self.max_encoding_message_size;
                    let inner = self.inner.clone();
                    let fut = async move {
                        let method = CreateRefundSvc(inner);
                        let codec = tonic::codec::ProstCodec::default();
                        let mut grpc = tonic::server::Grpc::new(codec)
                            .apply_compression_config(
                                accept_compression_encodings,
                                send_compression_encodings,
                            )
                            .apply_max_message_size_config(
                                max_decoding_message_size,
                                max_encoding_message_size,
                            );
                        let res = grpc.unary(method, req).await;
                        Ok(res)
                    };
                    Box::pin(fut)
                }
                "/finance.v1.FinanceService/CreateTransfer" => {
                    #[allow(non_camel_case_types)]
                    struct CreateTransferSvc<T: FinanceService>(pub Arc<T>);
                    impl<
                        T: FinanceService,
                    > tonic::server::UnaryService<super::CreateTransferRequest>
                    for CreateTransferSvc<T> {
                        type Response = super::CreateTransferResponse;
                        type Future = BoxFuture<
                            tonic::Response<Self::Response>,
                            tonic::Status,
                        >;
                        fn call(
                            &mut self,
                            request: tonic::Request<super::CreateTransferRequest>,
                        ) -> Self::Future {
                            let inner = Arc::clone(&self.0);
                            let fut = async move {
                                <T as FinanceService>::create_transfer(&inner, request)
                                    .await
                            };
                            Box::pin(fut)
                        }
                    }
                    let accept_compression_encodings = self.accept_compression_encodings;
                    let send_compression_encodings = self.send_compression_encodings;
                    let max_decoding_message_size = self.max_decoding_message_size;
                    let max_encoding_message_size = self.max_encoding_message_size;
                    let inner = self.inner.clone();
                    let fut = async move {
                        let method = CreateTransferSvc(inner);
                        let codec = tonic::codec::ProstCodec::default();
                        let mut grpc = tonic::server::Grpc::new(codec)
                            .apply_compression_config(
                                accept_compression_encodings,
                                send_compression_encodings,
                            )
                            .apply_max_message_size_config(
                                max_decoding_message_size,
                                max_encoding_message_size,
                            );
                        let res = grpc.unary(method, req).await;
                        Ok(res)
                    };
                    Box::pin(fut)
                }
                "/finance.v1.FinanceService/UpdateTransfer" => {
                    #[allow(non_camel_case_types)]
                    struct UpdateTransferSvc<T: FinanceService>(pub Arc<T>);
                    impl<
                        T: FinanceService,
                    > tonic::server::UnaryService<super::UpdateTransferRequest>
                    for UpdateTransferSvc<T> {
                        type Response = super::UpdateTransferResponse;
                        type Future = BoxFuture<
                            tonic::Response<Self::Response>,
                            tonic::Status,
                        >;
                        fn call(
                            &mut self,
                            request: tonic::Request<super::UpdateTransferRequest>,
                        ) -> Self::Future {
                            let inner = Arc::clone(&self.0);
                            let fut = async move {
                                <T as FinanceService>::update_transfer(&inner, request)
                                    .await
                            };
                            Box::pin(fut)
                        }
                    }
                    let accept_compression_encodings = self.accept_compression_encodings;
                    let send_compression_encodings = self.send_compression_encodings;
                    let max_decoding_message_size = self.max_decoding_message_size;
                    let max_encoding_message_size = self.max_encoding_message_size;
                    let inner = self.inner.clone();
                    let fut = async move {
                        let method = UpdateTransferSvc(inner);
                        let codec = tonic::codec::ProstCodec::default();
                        let mut grpc = tonic::server::Grpc::new(codec)
                            .apply_compression_config(
                                accept_compression_encodings,
                                send_compression_encodings,
                            )
                            .apply_max_message_size_config(
                                max_decoding_message_size,
                                max_encoding_message_size,
                            );
                        let res = grpc.unary(method, req).await;
                        Ok(res)
                    };
                    Box::pin(fut)
                }
                "/finance.v1.FinanceService/DeleteTransfer" => {
                    #[allow(non_camel_case_types)]
                    struct DeleteTransferSvc<T: FinanceService>(pub Arc<T>);
                    impl<
                        T: FinanceService,
                    > tonic::server::UnaryService<super::DeleteTransferRequest>
                    for DeleteTransferSvc<T> {
                        type Response = super::DeleteTransferResponse;
                        type Future = BoxFuture<
                            tonic::Response<Self::Response>,
                            tonic::Status,
                        >;
                        fn call(
                            &mut self,
                            request: tonic::Request<super::DeleteTransferRequest>,
                        ) -> Self::Future {
                            let inner = Arc::clone(&self.0);
                            let fut = async move {
                                <T as FinanceService>::delete_transfer(&inner, request)
                                    .await
                            };
                            Box::pin(fut)
                        }
                    }
                    let accept_compression_encodings = self.accept_compression_encodings;
                    let send_compression_encodings = self.send_compression_encodings;
                    let max_decoding_message_size = self.max_decoding_message_size;
                    let max_encoding_message_size = self.max_encoding_message_size;
                    let inner = self.inner.clone();
                    let fut = async move {
                        let method = DeleteTransferSvc(inner);
                        let codec = tonic::codec::ProstCodec::default();
                        let mut grpc = tonic::server::Grpc::new(codec)
                            .apply_compression_config(
                                accept_compression_encodings,
                                send_compression_encodings,
                            )
                            .apply_max_message_size_config(
                                max_decoding_message_size,
                                max_encoding_message_size,
                            );
                        let res = grpc.unary(method, req).await;
                        Ok(res)
                    };
                    Box::pin(fut)
                }
                "/finance.v1.FinanceService/UndoDeleteTransfer" => {
                    #[allow(non_camel_case_types)]
                    struct UndoDeleteTransferSvc<T: FinanceService>(pub Arc<T>);
                    impl<
                        T: FinanceService,
                    > tonic::server::UnaryService<super::UndoDeleteTransferRequest>
                    for UndoDeleteTransferSvc<T> {
                        type Response = super::UndoDeleteTransferResponse;
                        type Future = BoxFuture<
                            tonic::Response<Self::Response>,
                            tonic::Status,
                        >;
                        fn call(
                            &mut self,
                            request: tonic::Request<super::UndoDeleteTransferRequest>,
                        ) -> Self::Future {
                            let inner = Arc::clone(&self.0);
                            let fut = async move {
                                <T as FinanceService>::undo_delete_transfer(&inner, request)
                                    .await
                            };
                            Box::pin(fut)
                        }
                    }
                    let accept_compression_encodings = self.accept_compression_encodings;
                    let send_compression_encodings = self.send_compression_encodings;
                    let max_decoding_message_size = self.max_decoding_message_size;
                    let max_encoding_message_size = self.max_encoding_message_size;
                    let inner = self.inner.clone();
                    let fut = async move {
                        let method = UndoDeleteTransferSvc(inner);
                        let codec = tonic::codec::ProstCodec::default();
                        let mut grpc = tonic::server::Grpc::new(codec)
                            .apply_compression_config(
                                accept_compression_encodings,
                                send_compression_encodings,
                            )
                            .apply_max_message_size_config(
                                max_decoding_message_size,
                                max_encoding_message_size,
                            );
                        let res = grpc.unary(method, req).await;
                        Ok(res)
                    };
                    Box::pin(fut)
                }
                "/finance.v1.FinanceService/SetWorkspaceBudget" => {
                    #[allow(non_camel_case_types)]
                    struct SetWorkspaceBudgetSvc<T: FinanceService>(pub Arc<T>);
                    impl<
                        T: FinanceService,
                    > tonic::server::UnaryService<super::SetWorkspaceBudgetRequest>
                    for SetWorkspaceBudgetSvc<T> {
                        type Response = super::SetWorkspaceBudgetResponse;
                        type Future = BoxFuture<
                            tonic::Response<Self::Response>,
                            tonic::Status,
                        >;
                        fn call(
                            &mut self,
                            request: tonic::Request<super::SetWorkspaceBudgetRequest>,
                        ) -> Self::Future {
                            let inner = Arc::clone(&self.0);
                            let fut = async move {
                                <T as FinanceService>::set_workspace_budget(&inner, request)
                                    .await
                            };
                            Box::pin(fut)
                        }
                    }
                    let accept_compression_encodings = self.accept_compression_encodings;
                    let send_compression_encodings = self.send_compression_encodings;
                    let max_decoding_message_size = self.max_decoding_message_size;
                    let max_encoding_message_size = self.max_encoding_message_size;
                    let inner = self.inner.clone();
                    let fut = async move {
                        let method = SetWorkspaceBudgetSvc(inner);
                        let codec = tonic::codec::ProstCodec::default();
                        let mut grpc = tonic::server::Grpc::new(codec)
                            .apply_compression_config(
                                accept_compression_encodings,
                                send_compression_encodings,
                            )
                            .apply_max_message_size_config(
                                max_decoding_message_size,
                                max_encoding_message_size,
                            );
                        let res = grpc.unary(method, req).await;
                        Ok(res)
                    };
                    Box::pin(fut)
                }
                "/finance.v1.FinanceService/SetCategoryBudget" => {
                    #[allow(non_camel_case_types)]
                    struct SetCategoryBudgetSvc<T: FinanceService>(pub Arc<T>);
                    impl<
                        T: FinanceService,
                    > tonic::server::UnaryService<super::SetCategoryBudgetRequest>
                    for SetCategoryBudgetSvc<T> {
                        type Response = super::SetCategoryBudgetResponse;
                        type Future = BoxFuture<
                            tonic::Response<Self::Response>,
                            tonic::Status,
                        >;
                        fn call(
                            &mut self,
                            request: tonic::Request<super::SetCategoryBudgetRequest>,
                        ) -> Self::Future {
                            let inner = Arc::clone(&self.0);
                            let fut = async move {
                                <T as FinanceService>::set_category_budget(&inner, request)
                                    .await
                            };
                            Box::pin(fut)
                        }
                    }
                    let accept_compression_encodings = self.accept_compression_encodings;
                    let send_compression_encodings = self.send_compression_encodings;
                    let max_decoding_message_size = self.max_decoding_message_size;
                    let max_encoding_message_size = self.max_encoding_message_size;
                    let inner = self.inner.clone();
                    let fut = async move {
                        let method = SetCategoryBudgetSvc(inner);
                        let codec = tonic::codec::ProstCodec::default();
                        let mut grpc = tonic::server::Grpc::new(codec)
                            .apply_compression_config(
                                accept_compression_encodings,
                                send_compression_encodings,
                            )
                            .apply_max_message_size_config(
                                max_decoding_message_size,
                                max_encoding_message_size,
                            );
                        let res = grpc.unary(method, req).await;
                        Ok(res)
                    };
                    Box::pin(fut)
                }
                "/finance.v1.FinanceService/ClearBudget" => {
                    #[allow(non_camel_case_types)]
                    struct ClearBudgetSvc<T: FinanceService>(pub Arc<T>);
                    impl<
                        T: FinanceService,
                    > tonic::server::UnaryService<super::ClearBudgetRequest>
                    for ClearBudgetSvc<T> {
                        type Response = super::ClearBudgetResponse;
                        type Future = BoxFuture<
                            tonic::Response<Self::Response>,
                            tonic::Status,
                        >;
                        fn call(
                            &mut self,
                            request: tonic::Request<super::ClearBudgetRequest>,
                        ) -> Self::Future {
                            let inner = Arc::clone(&self.0);
                            let fut = async move {
                                <T as FinanceService>::clear_budget(&inner, request).await
                            };
                            Box::pin(fut)
                        }
                    }
                    let accept_compression_encodings = self.accept_compression_encodings;
                    let send_compression_encodings = self.send_compression_encodings;
                    let max_decoding_message_size = self.max_decoding_message_size;
                    let max_encoding_message_size = self.max_encoding_message_size;
                    let inner = self.inner.clone();
                    let fut = async move {
                        let method = ClearBudgetSvc(inner);
                        let codec = tonic::codec::ProstCodec::default();
                        let mut grpc = tonic::server::Grpc::new(codec)
                            .apply_compression_config(
                                accept_compression_encodings,
                                send_compression_encodings,
                            )
                            .apply_max_message_size_config(
                                max_decoding_message_size,
                                max_encoding_message_size,
                            );
                        let res = grpc.unary(method, req).await;
                        Ok(res)
                    };
                    Box::pin(fut)
                }
                "/finance.v1.FinanceService/CreateDebt" => {
                    #[allow(non_camel_case_types)]
                    struct CreateDebtSvc<T: FinanceService>(pub Arc<T>);
                    impl<
                        T: FinanceService,
                    > tonic::server::UnaryService<super::CreateDebtRequest>
                    for CreateDebtSvc<T> {
                        type Response = super::CreateDebtResponse;
                        type Future = BoxFuture<
                            tonic::Response<Self::Response>,
                            tonic::Status,
                        >;
                        fn call(
                            &mut self,
                            request: tonic::Request<super::CreateDebtRequest>,
                        ) -> Self::Future {
                            let inner = Arc::clone(&self.0);
                            let fut = async move {
                                <T as FinanceService>::create_debt(&inner, request).await
                            };
                            Box::pin(fut)
                        }
                    }
                    let accept_compression_encodings = self.accept_compression_encodings;
                    let send_compression_encodings = self.send_compression_encodings;
                    let max_decoding_message_size = self.max_decoding_message_size;
                    let max_encoding_message_size = self.max_encoding_message_size;
                    let inner = self.inner.clone();
                    let fut = async move {
                        let method = CreateDebtSvc(inner);
                        let codec = tonic::codec::ProstCodec::default();
                        let mut grpc = tonic::server::Grpc::new(codec)
                            .apply_compression_config(
                                accept_compression_encodings,
                                send_compression_encodings,
                            )
                            .apply_max_message_size_config(
                                max_decoding_message_size,
                                max_encoding_message_size,
                            );
                        let res = grpc.unary(method, req).await;
                        Ok(res)
                    };
                    Box::pin(fut)
                }
                "/finance.v1.FinanceService/UpdateDebt" => {
                    #[allow(non_camel_case_types)]
                    struct UpdateDebtSvc<T: FinanceService>(pub Arc<T>);
                    impl<
                        T: FinanceService,
                    > tonic::server::UnaryService<super::UpdateDebtRequest>
                    for UpdateDebtSvc<T> {
                        type Response = super::UpdateDebtResponse;
                        type Future = BoxFuture<
                            tonic::Response<Self::Response>,
                            tonic::Status,
                        >;
                        fn call(
                            &mut self,
                            request: tonic::Request<super::UpdateDebtRequest>,
                        ) -> Self::Future {
                            let inner = Arc::clone(&self.0);
                            let fut = async move {
                                <T as FinanceService>::update_debt(&inner, request).await
                            };
                            Box::pin(fut)
                        }
                    }
                    let accept_compression_encodings = self.accept_compression_encodings;
                    let send_compression_encodings = self.send_compression_encodings;
                    let max_decoding_message_size = self.max_decoding_message_size;
                    let max_encoding_message_size = self.max_encoding_message_size;
                    let inner = self.inner.clone();
                    let fut = async move {
                        let method = UpdateDebtSvc(inner);
                        let codec = tonic::codec::ProstCodec::default();
                        let mut grpc = tonic::server::Grpc::new(codec)
                            .apply_compression_config(
                                accept_compression_encodings,
                                send_compression_encodings,
                            )
                            .apply_max_message_size_config(
                                max_decoding_message_size,
                                max_encoding_message_size,
                            );
                        let res = grpc.unary(method, req).await;
                        Ok(res)
                    };
                    Box::pin(fut)
                }
                "/finance.v1.FinanceService/VoidDebt" => {
                    #[allow(non_camel_case_types)]
                    struct VoidDebtSvc<T: FinanceService>(pub Arc<T>);
                    impl<
                        T: FinanceService,
                    > tonic::server::UnaryService<super::VoidDebtRequest>
                    for VoidDebtSvc<T> {
                        type Response = super::VoidDebtResponse;
                        type Future = BoxFuture<
                            tonic::Response<Self::Response>,
                            tonic::Status,
                        >;
                        fn call(
                            &mut self,
                            request: tonic::Request<super::VoidDebtRequest>,
                        ) -> Self::Future {
                            let inner = Arc::clone(&self.0);
                            let fut = async move {
                                <T as FinanceService>::void_debt(&inner, request).await
                            };
                            Box::pin(fut)
                        }
                    }
                    let accept_compression_encodings = self.accept_compression_encodings;
                    let send_compression_encodings = self.send_compression_encodings;
                    let max_decoding_message_size = self.max_decoding_message_size;
                    let max_encoding_message_size = self.max_encoding_message_size;
                    let inner = self.inner.clone();
                    let fut = async move {
                        let method = VoidDebtSvc(inner);
                        let codec = tonic::codec::ProstCodec::default();
                        let mut grpc = tonic::server::Grpc::new(codec)
                            .apply_compression_config(
                                accept_compression_encodings,
                                send_compression_encodings,
                            )
                            .apply_max_message_size_config(
                                max_decoding_message_size,
                                max_encoding_message_size,
                            );
                        let res = grpc.unary(method, req).await;
                        Ok(res)
                    };
                    Box::pin(fut)
                }
                "/finance.v1.FinanceService/UndoVoidDebt" => {
                    #[allow(non_camel_case_types)]
                    struct UndoVoidDebtSvc<T: FinanceService>(pub Arc<T>);
                    impl<
                        T: FinanceService,
                    > tonic::server::UnaryService<super::UndoVoidDebtRequest>
                    for UndoVoidDebtSvc<T> {
                        type Response = super::UndoVoidDebtResponse;
                        type Future = BoxFuture<
                            tonic::Response<Self::Response>,
                            tonic::Status,
                        >;
                        fn call(
                            &mut self,
                            request: tonic::Request<super::UndoVoidDebtRequest>,
                        ) -> Self::Future {
                            let inner = Arc::clone(&self.0);
                            let fut = async move {
                                <T as FinanceService>::undo_void_debt(&inner, request).await
                            };
                            Box::pin(fut)
                        }
                    }
                    let accept_compression_encodings = self.accept_compression_encodings;
                    let send_compression_encodings = self.send_compression_encodings;
                    let max_decoding_message_size = self.max_decoding_message_size;
                    let max_encoding_message_size = self.max_encoding_message_size;
                    let inner = self.inner.clone();
                    let fut = async move {
                        let method = UndoVoidDebtSvc(inner);
                        let codec = tonic::codec::ProstCodec::default();
                        let mut grpc = tonic::server::Grpc::new(codec)
                            .apply_compression_config(
                                accept_compression_encodings,
                                send_compression_encodings,
                            )
                            .apply_max_message_size_config(
                                max_decoding_message_size,
                                max_encoding_message_size,
                            );
                        let res = grpc.unary(method, req).await;
                        Ok(res)
                    };
                    Box::pin(fut)
                }
                "/finance.v1.FinanceService/RecordDebtPayment" => {
                    #[allow(non_camel_case_types)]
                    struct RecordDebtPaymentSvc<T: FinanceService>(pub Arc<T>);
                    impl<
                        T: FinanceService,
                    > tonic::server::UnaryService<super::RecordDebtPaymentRequest>
                    for RecordDebtPaymentSvc<T> {
                        type Response = super::RecordDebtPaymentResponse;
                        type Future = BoxFuture<
                            tonic::Response<Self::Response>,
                            tonic::Status,
                        >;
                        fn call(
                            &mut self,
                            request: tonic::Request<super::RecordDebtPaymentRequest>,
                        ) -> Self::Future {
                            let inner = Arc::clone(&self.0);
                            let fut = async move {
                                <T as FinanceService>::record_debt_payment(&inner, request)
                                    .await
                            };
                            Box::pin(fut)
                        }
                    }
                    let accept_compression_encodings = self.accept_compression_encodings;
                    let send_compression_encodings = self.send_compression_encodings;
                    let max_decoding_message_size = self.max_decoding_message_size;
                    let max_encoding_message_size = self.max_encoding_message_size;
                    let inner = self.inner.clone();
                    let fut = async move {
                        let method = RecordDebtPaymentSvc(inner);
                        let codec = tonic::codec::ProstCodec::default();
                        let mut grpc = tonic::server::Grpc::new(codec)
                            .apply_compression_config(
                                accept_compression_encodings,
                                send_compression_encodings,
                            )
                            .apply_max_message_size_config(
                                max_decoding_message_size,
                                max_encoding_message_size,
                            );
                        let res = grpc.unary(method, req).await;
                        Ok(res)
                    };
                    Box::pin(fut)
                }
                "/finance.v1.FinanceService/VoidDebtPayment" => {
                    #[allow(non_camel_case_types)]
                    struct VoidDebtPaymentSvc<T: FinanceService>(pub Arc<T>);
                    impl<
                        T: FinanceService,
                    > tonic::server::UnaryService<super::VoidDebtPaymentRequest>
                    for VoidDebtPaymentSvc<T> {
                        type Response = super::VoidDebtPaymentResponse;
                        type Future = BoxFuture<
                            tonic::Response<Self::Response>,
                            tonic::Status,
                        >;
                        fn call(
                            &mut self,
                            request: tonic::Request<super::VoidDebtPaymentRequest>,
                        ) -> Self::Future {
                            let inner = Arc::clone(&self.0);
                            let fut = async move {
                                <T as FinanceService>::void_debt_payment(&inner, request)
                                    .await
                            };
                            Box::pin(fut)
                        }
                    }
                    let accept_compression_encodings = self.accept_compression_encodings;
                    let send_compression_encodings = self.send_compression_encodings;
                    let max_decoding_message_size = self.max_decoding_message_size;
                    let max_encoding_message_size = self.max_encoding_message_size;
                    let inner = self.inner.clone();
                    let fut = async move {
                        let method = VoidDebtPaymentSvc(inner);
                        let codec = tonic::codec::ProstCodec::default();
                        let mut grpc = tonic::server::Grpc::new(codec)
                            .apply_compression_config(
                                accept_compression_encodings,
                                send_compression_encodings,
                            )
                            .apply_max_message_size_config(
                                max_decoding_message_size,
                                max_encoding_message_size,
                            );
                        let res = grpc.unary(method, req).await;
                        Ok(res)
                    };
                    Box::pin(fut)
                }
                "/finance.v1.FinanceService/UndoVoidDebtPayment" => {
                    #[allow(non_camel_case_types)]
                    struct UndoVoidDebtPaymentSvc<T: FinanceService>(pub Arc<T>);
                    impl<
                        T: FinanceService,
                    > tonic::server::UnaryService<super::UndoVoidDebtPaymentRequest>
                    for UndoVoidDebtPaymentSvc<T> {
                        type Response = super::UndoVoidDebtPaymentResponse;
                        type Future = BoxFuture<
                            tonic::Response<Self::Response>,
                            tonic::Status,
                        >;
                        fn call(
                            &mut self,
                            request: tonic::Request<super::UndoVoidDebtPaymentRequest>,
                        ) -> Self::Future {
                            let inner = Arc::clone(&self.0);
                            let fut = async move {
                                <T as FinanceService>::undo_void_debt_payment(
                                        &inner,
                                        request,
                                    )
                                    .await
                            };
                            Box::pin(fut)
                        }
                    }
                    let accept_compression_encodings = self.accept_compression_encodings;
                    let send_compression_encodings = self.send_compression_encodings;
                    let max_decoding_message_size = self.max_decoding_message_size;
                    let max_encoding_message_size = self.max_encoding_message_size;
                    let inner = self.inner.clone();
                    let fut = async move {
                        let method = UndoVoidDebtPaymentSvc(inner);
                        let codec = tonic::codec::ProstCodec::default();
                        let mut grpc = tonic::server::Grpc::new(codec)
                            .apply_compression_config(
                                accept_compression_encodings,
                                send_compression_encodings,
                            )
                            .apply_max_message_size_config(
                                max_decoding_message_size,
                                max_encoding_message_size,
                            );
                        let res = grpc.unary(method, req).await;
                        Ok(res)
                    };
                    Box::pin(fut)
                }
                "/finance.v1.FinanceService/AdjustDebt" => {
                    #[allow(non_camel_case_types)]
                    struct AdjustDebtSvc<T: FinanceService>(pub Arc<T>);
                    impl<
                        T: FinanceService,
                    > tonic::server::UnaryService<super::AdjustDebtRequest>
                    for AdjustDebtSvc<T> {
                        type Response = super::AdjustDebtResponse;
                        type Future = BoxFuture<
                            tonic::Response<Self::Response>,
                            tonic::Status,
                        >;
                        fn call(
                            &mut self,
                            request: tonic::Request<super::AdjustDebtRequest>,
                        ) -> Self::Future {
                            let inner = Arc::clone(&self.0);
                            let fut = async move {
                                <T as FinanceService>::adjust_debt(&inner, request).await
                            };
                            Box::pin(fut)
                        }
                    }
                    let accept_compression_encodings = self.accept_compression_encodings;
                    let send_compression_encodings = self.send_compression_encodings;
                    let max_decoding_message_size = self.max_decoding_message_size;
                    let max_encoding_message_size = self.max_encoding_message_size;
                    let inner = self.inner.clone();
                    let fut = async move {
                        let method = AdjustDebtSvc(inner);
                        let codec = tonic::codec::ProstCodec::default();
                        let mut grpc = tonic::server::Grpc::new(codec)
                            .apply_compression_config(
                                accept_compression_encodings,
                                send_compression_encodings,
                            )
                            .apply_max_message_size_config(
                                max_decoding_message_size,
                                max_encoding_message_size,
                            );
                        let res = grpc.unary(method, req).await;
                        Ok(res)
                    };
                    Box::pin(fut)
                }
                "/finance.v1.FinanceService/ConvertDebtToLoan" => {
                    #[allow(non_camel_case_types)]
                    struct ConvertDebtToLoanSvc<T: FinanceService>(pub Arc<T>);
                    impl<
                        T: FinanceService,
                    > tonic::server::UnaryService<super::ConvertDebtToLoanRequest>
                    for ConvertDebtToLoanSvc<T> {
                        type Response = super::ConvertDebtToLoanResponse;
                        type Future = BoxFuture<
                            tonic::Response<Self::Response>,
                            tonic::Status,
                        >;
                        fn call(
                            &mut self,
                            request: tonic::Request<super::ConvertDebtToLoanRequest>,
                        ) -> Self::Future {
                            let inner = Arc::clone(&self.0);
                            let fut = async move {
                                <T as FinanceService>::convert_debt_to_loan(&inner, request)
                                    .await
                            };
                            Box::pin(fut)
                        }
                    }
                    let accept_compression_encodings = self.accept_compression_encodings;
                    let send_compression_encodings = self.send_compression_encodings;
                    let max_decoding_message_size = self.max_decoding_message_size;
                    let max_encoding_message_size = self.max_encoding_message_size;
                    let inner = self.inner.clone();
                    let fut = async move {
                        let method = ConvertDebtToLoanSvc(inner);
                        let codec = tonic::codec::ProstCodec::default();
                        let mut grpc = tonic::server::Grpc::new(codec)
                            .apply_compression_config(
                                accept_compression_encodings,
                                send_compression_encodings,
                            )
                            .apply_max_message_size_config(
                                max_decoding_message_size,
                                max_encoding_message_size,
                            );
                        let res = grpc.unary(method, req).await;
                        Ok(res)
                    };
                    Box::pin(fut)
                }
                "/finance.v1.FinanceService/RemoveDebtLoan" => {
                    #[allow(non_camel_case_types)]
                    struct RemoveDebtLoanSvc<T: FinanceService>(pub Arc<T>);
                    impl<
                        T: FinanceService,
                    > tonic::server::UnaryService<super::RemoveDebtLoanRequest>
                    for RemoveDebtLoanSvc<T> {
                        type Response = super::RemoveDebtLoanResponse;
                        type Future = BoxFuture<
                            tonic::Response<Self::Response>,
                            tonic::Status,
                        >;
                        fn call(
                            &mut self,
                            request: tonic::Request<super::RemoveDebtLoanRequest>,
                        ) -> Self::Future {
                            let inner = Arc::clone(&self.0);
                            let fut = async move {
                                <T as FinanceService>::remove_debt_loan(&inner, request)
                                    .await
                            };
                            Box::pin(fut)
                        }
                    }
                    let accept_compression_encodings = self.accept_compression_encodings;
                    let send_compression_encodings = self.send_compression_encodings;
                    let max_decoding_message_size = self.max_decoding_message_size;
                    let max_encoding_message_size = self.max_encoding_message_size;
                    let inner = self.inner.clone();
                    let fut = async move {
                        let method = RemoveDebtLoanSvc(inner);
                        let codec = tonic::codec::ProstCodec::default();
                        let mut grpc = tonic::server::Grpc::new(codec)
                            .apply_compression_config(
                                accept_compression_encodings,
                                send_compression_encodings,
                            )
                            .apply_max_message_size_config(
                                max_decoding_message_size,
                                max_encoding_message_size,
                            );
                        let res = grpc.unary(method, req).await;
                        Ok(res)
                    };
                    Box::pin(fut)
                }
                "/finance.v1.FinanceService/SetDebtRate" => {
                    #[allow(non_camel_case_types)]
                    struct SetDebtRateSvc<T: FinanceService>(pub Arc<T>);
                    impl<
                        T: FinanceService,
                    > tonic::server::UnaryService<super::SetDebtRateRequest>
                    for SetDebtRateSvc<T> {
                        type Response = super::SetDebtRateResponse;
                        type Future = BoxFuture<
                            tonic::Response<Self::Response>,
                            tonic::Status,
                        >;
                        fn call(
                            &mut self,
                            request: tonic::Request<super::SetDebtRateRequest>,
                        ) -> Self::Future {
                            let inner = Arc::clone(&self.0);
                            let fut = async move {
                                <T as FinanceService>::set_debt_rate(&inner, request).await
                            };
                            Box::pin(fut)
                        }
                    }
                    let accept_compression_encodings = self.accept_compression_encodings;
                    let send_compression_encodings = self.send_compression_encodings;
                    let max_decoding_message_size = self.max_decoding_message_size;
                    let max_encoding_message_size = self.max_encoding_message_size;
                    let inner = self.inner.clone();
                    let fut = async move {
                        let method = SetDebtRateSvc(inner);
                        let codec = tonic::codec::ProstCodec::default();
                        let mut grpc = tonic::server::Grpc::new(codec)
                            .apply_compression_config(
                                accept_compression_encodings,
                                send_compression_encodings,
                            )
                            .apply_max_message_size_config(
                                max_decoding_message_size,
                                max_encoding_message_size,
                            );
                        let res = grpc.unary(method, req).await;
                        Ok(res)
                    };
                    Box::pin(fut)
                }
                "/finance.v1.FinanceService/DeleteDebtRate" => {
                    #[allow(non_camel_case_types)]
                    struct DeleteDebtRateSvc<T: FinanceService>(pub Arc<T>);
                    impl<
                        T: FinanceService,
                    > tonic::server::UnaryService<super::DeleteDebtRateRequest>
                    for DeleteDebtRateSvc<T> {
                        type Response = super::DeleteDebtRateResponse;
                        type Future = BoxFuture<
                            tonic::Response<Self::Response>,
                            tonic::Status,
                        >;
                        fn call(
                            &mut self,
                            request: tonic::Request<super::DeleteDebtRateRequest>,
                        ) -> Self::Future {
                            let inner = Arc::clone(&self.0);
                            let fut = async move {
                                <T as FinanceService>::delete_debt_rate(&inner, request)
                                    .await
                            };
                            Box::pin(fut)
                        }
                    }
                    let accept_compression_encodings = self.accept_compression_encodings;
                    let send_compression_encodings = self.send_compression_encodings;
                    let max_decoding_message_size = self.max_decoding_message_size;
                    let max_encoding_message_size = self.max_encoding_message_size;
                    let inner = self.inner.clone();
                    let fut = async move {
                        let method = DeleteDebtRateSvc(inner);
                        let codec = tonic::codec::ProstCodec::default();
                        let mut grpc = tonic::server::Grpc::new(codec)
                            .apply_compression_config(
                                accept_compression_encodings,
                                send_compression_encodings,
                            )
                            .apply_max_message_size_config(
                                max_decoding_message_size,
                                max_encoding_message_size,
                            );
                        let res = grpc.unary(method, req).await;
                        Ok(res)
                    };
                    Box::pin(fut)
                }
                "/finance.v1.FinanceService/PreviewDebtSchedule" => {
                    #[allow(non_camel_case_types)]
                    struct PreviewDebtScheduleSvc<T: FinanceService>(pub Arc<T>);
                    impl<
                        T: FinanceService,
                    > tonic::server::UnaryService<super::PreviewDebtScheduleRequest>
                    for PreviewDebtScheduleSvc<T> {
                        type Response = super::PreviewDebtScheduleResponse;
                        type Future = BoxFuture<
                            tonic::Response<Self::Response>,
                            tonic::Status,
                        >;
                        fn call(
                            &mut self,
                            request: tonic::Request<super::PreviewDebtScheduleRequest>,
                        ) -> Self::Future {
                            let inner = Arc::clone(&self.0);
                            let fut = async move {
                                <T as FinanceService>::preview_debt_schedule(
                                        &inner,
                                        request,
                                    )
                                    .await
                            };
                            Box::pin(fut)
                        }
                    }
                    let accept_compression_encodings = self.accept_compression_encodings;
                    let send_compression_encodings = self.send_compression_encodings;
                    let max_decoding_message_size = self.max_decoding_message_size;
                    let max_encoding_message_size = self.max_encoding_message_size;
                    let inner = self.inner.clone();
                    let fut = async move {
                        let method = PreviewDebtScheduleSvc(inner);
                        let codec = tonic::codec::ProstCodec::default();
                        let mut grpc = tonic::server::Grpc::new(codec)
                            .apply_compression_config(
                                accept_compression_encodings,
                                send_compression_encodings,
                            )
                            .apply_max_message_size_config(
                                max_decoding_message_size,
                                max_encoding_message_size,
                            );
                        let res = grpc.unary(method, req).await;
                        Ok(res)
                    };
                    Box::pin(fut)
                }
                "/finance.v1.FinanceService/CreateSavingsGoal" => {
                    #[allow(non_camel_case_types)]
                    struct CreateSavingsGoalSvc<T: FinanceService>(pub Arc<T>);
                    impl<
                        T: FinanceService,
                    > tonic::server::UnaryService<super::CreateSavingsGoalRequest>
                    for CreateSavingsGoalSvc<T> {
                        type Response = super::CreateSavingsGoalResponse;
                        type Future = BoxFuture<
                            tonic::Response<Self::Response>,
                            tonic::Status,
                        >;
                        fn call(
                            &mut self,
                            request: tonic::Request<super::CreateSavingsGoalRequest>,
                        ) -> Self::Future {
                            let inner = Arc::clone(&self.0);
                            let fut = async move {
                                <T as FinanceService>::create_savings_goal(&inner, request)
                                    .await
                            };
                            Box::pin(fut)
                        }
                    }
                    let accept_compression_encodings = self.accept_compression_encodings;
                    let send_compression_encodings = self.send_compression_encodings;
                    let max_decoding_message_size = self.max_decoding_message_size;
                    let max_encoding_message_size = self.max_encoding_message_size;
                    let inner = self.inner.clone();
                    let fut = async move {
                        let method = CreateSavingsGoalSvc(inner);
                        let codec = tonic::codec::ProstCodec::default();
                        let mut grpc = tonic::server::Grpc::new(codec)
                            .apply_compression_config(
                                accept_compression_encodings,
                                send_compression_encodings,
                            )
                            .apply_max_message_size_config(
                                max_decoding_message_size,
                                max_encoding_message_size,
                            );
                        let res = grpc.unary(method, req).await;
                        Ok(res)
                    };
                    Box::pin(fut)
                }
                "/finance.v1.FinanceService/UpdateSavingsGoal" => {
                    #[allow(non_camel_case_types)]
                    struct UpdateSavingsGoalSvc<T: FinanceService>(pub Arc<T>);
                    impl<
                        T: FinanceService,
                    > tonic::server::UnaryService<super::UpdateSavingsGoalRequest>
                    for UpdateSavingsGoalSvc<T> {
                        type Response = super::UpdateSavingsGoalResponse;
                        type Future = BoxFuture<
                            tonic::Response<Self::Response>,
                            tonic::Status,
                        >;
                        fn call(
                            &mut self,
                            request: tonic::Request<super::UpdateSavingsGoalRequest>,
                        ) -> Self::Future {
                            let inner = Arc::clone(&self.0);
                            let fut = async move {
                                <T as FinanceService>::update_savings_goal(&inner, request)
                                    .await
                            };
                            Box::pin(fut)
                        }
                    }
                    let accept_compression_encodings = self.accept_compression_encodings;
                    let send_compression_encodings = self.send_compression_encodings;
                    let max_decoding_message_size = self.max_decoding_message_size;
                    let max_encoding_message_size = self.max_encoding_message_size;
                    let inner = self.inner.clone();
                    let fut = async move {
                        let method = UpdateSavingsGoalSvc(inner);
                        let codec = tonic::codec::ProstCodec::default();
                        let mut grpc = tonic::server::Grpc::new(codec)
                            .apply_compression_config(
                                accept_compression_encodings,
                                send_compression_encodings,
                            )
                            .apply_max_message_size_config(
                                max_decoding_message_size,
                                max_encoding_message_size,
                            );
                        let res = grpc.unary(method, req).await;
                        Ok(res)
                    };
                    Box::pin(fut)
                }
                "/finance.v1.FinanceService/SetSavingsGoalAccess" => {
                    #[allow(non_camel_case_types)]
                    struct SetSavingsGoalAccessSvc<T: FinanceService>(pub Arc<T>);
                    impl<
                        T: FinanceService,
                    > tonic::server::UnaryService<super::SetSavingsGoalAccessRequest>
                    for SetSavingsGoalAccessSvc<T> {
                        type Response = super::SetSavingsGoalAccessResponse;
                        type Future = BoxFuture<
                            tonic::Response<Self::Response>,
                            tonic::Status,
                        >;
                        fn call(
                            &mut self,
                            request: tonic::Request<super::SetSavingsGoalAccessRequest>,
                        ) -> Self::Future {
                            let inner = Arc::clone(&self.0);
                            let fut = async move {
                                <T as FinanceService>::set_savings_goal_access(
                                        &inner,
                                        request,
                                    )
                                    .await
                            };
                            Box::pin(fut)
                        }
                    }
                    let accept_compression_encodings = self.accept_compression_encodings;
                    let send_compression_encodings = self.send_compression_encodings;
                    let max_decoding_message_size = self.max_decoding_message_size;
                    let max_encoding_message_size = self.max_encoding_message_size;
                    let inner = self.inner.clone();
                    let fut = async move {
                        let method = SetSavingsGoalAccessSvc(inner);
                        let codec = tonic::codec::ProstCodec::default();
                        let mut grpc = tonic::server::Grpc::new(codec)
                            .apply_compression_config(
                                accept_compression_encodings,
                                send_compression_encodings,
                            )
                            .apply_max_message_size_config(
                                max_decoding_message_size,
                                max_encoding_message_size,
                            );
                        let res = grpc.unary(method, req).await;
                        Ok(res)
                    };
                    Box::pin(fut)
                }
                "/finance.v1.FinanceService/ArchiveSavingsGoal" => {
                    #[allow(non_camel_case_types)]
                    struct ArchiveSavingsGoalSvc<T: FinanceService>(pub Arc<T>);
                    impl<
                        T: FinanceService,
                    > tonic::server::UnaryService<super::ArchiveSavingsGoalRequest>
                    for ArchiveSavingsGoalSvc<T> {
                        type Response = super::ArchiveSavingsGoalResponse;
                        type Future = BoxFuture<
                            tonic::Response<Self::Response>,
                            tonic::Status,
                        >;
                        fn call(
                            &mut self,
                            request: tonic::Request<super::ArchiveSavingsGoalRequest>,
                        ) -> Self::Future {
                            let inner = Arc::clone(&self.0);
                            let fut = async move {
                                <T as FinanceService>::archive_savings_goal(&inner, request)
                                    .await
                            };
                            Box::pin(fut)
                        }
                    }
                    let accept_compression_encodings = self.accept_compression_encodings;
                    let send_compression_encodings = self.send_compression_encodings;
                    let max_decoding_message_size = self.max_decoding_message_size;
                    let max_encoding_message_size = self.max_encoding_message_size;
                    let inner = self.inner.clone();
                    let fut = async move {
                        let method = ArchiveSavingsGoalSvc(inner);
                        let codec = tonic::codec::ProstCodec::default();
                        let mut grpc = tonic::server::Grpc::new(codec)
                            .apply_compression_config(
                                accept_compression_encodings,
                                send_compression_encodings,
                            )
                            .apply_max_message_size_config(
                                max_decoding_message_size,
                                max_encoding_message_size,
                            );
                        let res = grpc.unary(method, req).await;
                        Ok(res)
                    };
                    Box::pin(fut)
                }
                "/finance.v1.FinanceService/RestoreSavingsGoal" => {
                    #[allow(non_camel_case_types)]
                    struct RestoreSavingsGoalSvc<T: FinanceService>(pub Arc<T>);
                    impl<
                        T: FinanceService,
                    > tonic::server::UnaryService<super::RestoreSavingsGoalRequest>
                    for RestoreSavingsGoalSvc<T> {
                        type Response = super::RestoreSavingsGoalResponse;
                        type Future = BoxFuture<
                            tonic::Response<Self::Response>,
                            tonic::Status,
                        >;
                        fn call(
                            &mut self,
                            request: tonic::Request<super::RestoreSavingsGoalRequest>,
                        ) -> Self::Future {
                            let inner = Arc::clone(&self.0);
                            let fut = async move {
                                <T as FinanceService>::restore_savings_goal(&inner, request)
                                    .await
                            };
                            Box::pin(fut)
                        }
                    }
                    let accept_compression_encodings = self.accept_compression_encodings;
                    let send_compression_encodings = self.send_compression_encodings;
                    let max_decoding_message_size = self.max_decoding_message_size;
                    let max_encoding_message_size = self.max_encoding_message_size;
                    let inner = self.inner.clone();
                    let fut = async move {
                        let method = RestoreSavingsGoalSvc(inner);
                        let codec = tonic::codec::ProstCodec::default();
                        let mut grpc = tonic::server::Grpc::new(codec)
                            .apply_compression_config(
                                accept_compression_encodings,
                                send_compression_encodings,
                            )
                            .apply_max_message_size_config(
                                max_decoding_message_size,
                                max_encoding_message_size,
                            );
                        let res = grpc.unary(method, req).await;
                        Ok(res)
                    };
                    Box::pin(fut)
                }
                "/finance.v1.FinanceService/AddSavingsContribution" => {
                    #[allow(non_camel_case_types)]
                    struct AddSavingsContributionSvc<T: FinanceService>(pub Arc<T>);
                    impl<
                        T: FinanceService,
                    > tonic::server::UnaryService<super::AddSavingsContributionRequest>
                    for AddSavingsContributionSvc<T> {
                        type Response = super::AddSavingsContributionResponse;
                        type Future = BoxFuture<
                            tonic::Response<Self::Response>,
                            tonic::Status,
                        >;
                        fn call(
                            &mut self,
                            request: tonic::Request<super::AddSavingsContributionRequest>,
                        ) -> Self::Future {
                            let inner = Arc::clone(&self.0);
                            let fut = async move {
                                <T as FinanceService>::add_savings_contribution(
                                        &inner,
                                        request,
                                    )
                                    .await
                            };
                            Box::pin(fut)
                        }
                    }
                    let accept_compression_encodings = self.accept_compression_encodings;
                    let send_compression_encodings = self.send_compression_encodings;
                    let max_decoding_message_size = self.max_decoding_message_size;
                    let max_encoding_message_size = self.max_encoding_message_size;
                    let inner = self.inner.clone();
                    let fut = async move {
                        let method = AddSavingsContributionSvc(inner);
                        let codec = tonic::codec::ProstCodec::default();
                        let mut grpc = tonic::server::Grpc::new(codec)
                            .apply_compression_config(
                                accept_compression_encodings,
                                send_compression_encodings,
                            )
                            .apply_max_message_size_config(
                                max_decoding_message_size,
                                max_encoding_message_size,
                            );
                        let res = grpc.unary(method, req).await;
                        Ok(res)
                    };
                    Box::pin(fut)
                }
                "/finance.v1.FinanceService/WithdrawSavings" => {
                    #[allow(non_camel_case_types)]
                    struct WithdrawSavingsSvc<T: FinanceService>(pub Arc<T>);
                    impl<
                        T: FinanceService,
                    > tonic::server::UnaryService<super::WithdrawSavingsRequest>
                    for WithdrawSavingsSvc<T> {
                        type Response = super::WithdrawSavingsResponse;
                        type Future = BoxFuture<
                            tonic::Response<Self::Response>,
                            tonic::Status,
                        >;
                        fn call(
                            &mut self,
                            request: tonic::Request<super::WithdrawSavingsRequest>,
                        ) -> Self::Future {
                            let inner = Arc::clone(&self.0);
                            let fut = async move {
                                <T as FinanceService>::withdraw_savings(&inner, request)
                                    .await
                            };
                            Box::pin(fut)
                        }
                    }
                    let accept_compression_encodings = self.accept_compression_encodings;
                    let send_compression_encodings = self.send_compression_encodings;
                    let max_decoding_message_size = self.max_decoding_message_size;
                    let max_encoding_message_size = self.max_encoding_message_size;
                    let inner = self.inner.clone();
                    let fut = async move {
                        let method = WithdrawSavingsSvc(inner);
                        let codec = tonic::codec::ProstCodec::default();
                        let mut grpc = tonic::server::Grpc::new(codec)
                            .apply_compression_config(
                                accept_compression_encodings,
                                send_compression_encodings,
                            )
                            .apply_max_message_size_config(
                                max_decoding_message_size,
                                max_encoding_message_size,
                            );
                        let res = grpc.unary(method, req).await;
                        Ok(res)
                    };
                    Box::pin(fut)
                }
                "/finance.v1.FinanceService/UseSavings" => {
                    #[allow(non_camel_case_types)]
                    struct UseSavingsSvc<T: FinanceService>(pub Arc<T>);
                    impl<
                        T: FinanceService,
                    > tonic::server::UnaryService<super::UseSavingsRequest>
                    for UseSavingsSvc<T> {
                        type Response = super::UseSavingsResponse;
                        type Future = BoxFuture<
                            tonic::Response<Self::Response>,
                            tonic::Status,
                        >;
                        fn call(
                            &mut self,
                            request: tonic::Request<super::UseSavingsRequest>,
                        ) -> Self::Future {
                            let inner = Arc::clone(&self.0);
                            let fut = async move {
                                <T as FinanceService>::use_savings(&inner, request).await
                            };
                            Box::pin(fut)
                        }
                    }
                    let accept_compression_encodings = self.accept_compression_encodings;
                    let send_compression_encodings = self.send_compression_encodings;
                    let max_decoding_message_size = self.max_decoding_message_size;
                    let max_encoding_message_size = self.max_encoding_message_size;
                    let inner = self.inner.clone();
                    let fut = async move {
                        let method = UseSavingsSvc(inner);
                        let codec = tonic::codec::ProstCodec::default();
                        let mut grpc = tonic::server::Grpc::new(codec)
                            .apply_compression_config(
                                accept_compression_encodings,
                                send_compression_encodings,
                            )
                            .apply_max_message_size_config(
                                max_decoding_message_size,
                                max_encoding_message_size,
                            );
                        let res = grpc.unary(method, req).await;
                        Ok(res)
                    };
                    Box::pin(fut)
                }
                "/finance.v1.FinanceService/MarkSavingsGoalUsed" => {
                    #[allow(non_camel_case_types)]
                    struct MarkSavingsGoalUsedSvc<T: FinanceService>(pub Arc<T>);
                    impl<
                        T: FinanceService,
                    > tonic::server::UnaryService<super::MarkSavingsGoalUsedRequest>
                    for MarkSavingsGoalUsedSvc<T> {
                        type Response = super::MarkSavingsGoalUsedResponse;
                        type Future = BoxFuture<
                            tonic::Response<Self::Response>,
                            tonic::Status,
                        >;
                        fn call(
                            &mut self,
                            request: tonic::Request<super::MarkSavingsGoalUsedRequest>,
                        ) -> Self::Future {
                            let inner = Arc::clone(&self.0);
                            let fut = async move {
                                <T as FinanceService>::mark_savings_goal_used(
                                        &inner,
                                        request,
                                    )
                                    .await
                            };
                            Box::pin(fut)
                        }
                    }
                    let accept_compression_encodings = self.accept_compression_encodings;
                    let send_compression_encodings = self.send_compression_encodings;
                    let max_decoding_message_size = self.max_decoding_message_size;
                    let max_encoding_message_size = self.max_encoding_message_size;
                    let inner = self.inner.clone();
                    let fut = async move {
                        let method = MarkSavingsGoalUsedSvc(inner);
                        let codec = tonic::codec::ProstCodec::default();
                        let mut grpc = tonic::server::Grpc::new(codec)
                            .apply_compression_config(
                                accept_compression_encodings,
                                send_compression_encodings,
                            )
                            .apply_max_message_size_config(
                                max_decoding_message_size,
                                max_encoding_message_size,
                            );
                        let res = grpc.unary(method, req).await;
                        Ok(res)
                    };
                    Box::pin(fut)
                }
                "/finance.v1.FinanceService/ReopenSavingsGoal" => {
                    #[allow(non_camel_case_types)]
                    struct ReopenSavingsGoalSvc<T: FinanceService>(pub Arc<T>);
                    impl<
                        T: FinanceService,
                    > tonic::server::UnaryService<super::ReopenSavingsGoalRequest>
                    for ReopenSavingsGoalSvc<T> {
                        type Response = super::ReopenSavingsGoalResponse;
                        type Future = BoxFuture<
                            tonic::Response<Self::Response>,
                            tonic::Status,
                        >;
                        fn call(
                            &mut self,
                            request: tonic::Request<super::ReopenSavingsGoalRequest>,
                        ) -> Self::Future {
                            let inner = Arc::clone(&self.0);
                            let fut = async move {
                                <T as FinanceService>::reopen_savings_goal(&inner, request)
                                    .await
                            };
                            Box::pin(fut)
                        }
                    }
                    let accept_compression_encodings = self.accept_compression_encodings;
                    let send_compression_encodings = self.send_compression_encodings;
                    let max_decoding_message_size = self.max_decoding_message_size;
                    let max_encoding_message_size = self.max_encoding_message_size;
                    let inner = self.inner.clone();
                    let fut = async move {
                        let method = ReopenSavingsGoalSvc(inner);
                        let codec = tonic::codec::ProstCodec::default();
                        let mut grpc = tonic::server::Grpc::new(codec)
                            .apply_compression_config(
                                accept_compression_encodings,
                                send_compression_encodings,
                            )
                            .apply_max_message_size_config(
                                max_decoding_message_size,
                                max_encoding_message_size,
                            );
                        let res = grpc.unary(method, req).await;
                        Ok(res)
                    };
                    Box::pin(fut)
                }
                "/finance.v1.FinanceService/ListInstallmentPlans" => {
                    #[allow(non_camel_case_types)]
                    struct ListInstallmentPlansSvc<T: FinanceService>(pub Arc<T>);
                    impl<
                        T: FinanceService,
                    > tonic::server::UnaryService<super::ListInstallmentPlansRequest>
                    for ListInstallmentPlansSvc<T> {
                        type Response = super::ListInstallmentPlansResponse;
                        type Future = BoxFuture<
                            tonic::Response<Self::Response>,
                            tonic::Status,
                        >;
                        fn call(
                            &mut self,
                            request: tonic::Request<super::ListInstallmentPlansRequest>,
                        ) -> Self::Future {
                            let inner = Arc::clone(&self.0);
                            let fut = async move {
                                <T as FinanceService>::list_installment_plans(
                                        &inner,
                                        request,
                                    )
                                    .await
                            };
                            Box::pin(fut)
                        }
                    }
                    let accept_compression_encodings = self.accept_compression_encodings;
                    let send_compression_encodings = self.send_compression_encodings;
                    let max_decoding_message_size = self.max_decoding_message_size;
                    let max_encoding_message_size = self.max_encoding_message_size;
                    let inner = self.inner.clone();
                    let fut = async move {
                        let method = ListInstallmentPlansSvc(inner);
                        let codec = tonic::codec::ProstCodec::default();
                        let mut grpc = tonic::server::Grpc::new(codec)
                            .apply_compression_config(
                                accept_compression_encodings,
                                send_compression_encodings,
                            )
                            .apply_max_message_size_config(
                                max_decoding_message_size,
                                max_encoding_message_size,
                            );
                        let res = grpc.unary(method, req).await;
                        Ok(res)
                    };
                    Box::pin(fut)
                }
                "/finance.v1.FinanceService/GetInstallmentPlan" => {
                    #[allow(non_camel_case_types)]
                    struct GetInstallmentPlanSvc<T: FinanceService>(pub Arc<T>);
                    impl<
                        T: FinanceService,
                    > tonic::server::UnaryService<super::GetInstallmentPlanRequest>
                    for GetInstallmentPlanSvc<T> {
                        type Response = super::GetInstallmentPlanResponse;
                        type Future = BoxFuture<
                            tonic::Response<Self::Response>,
                            tonic::Status,
                        >;
                        fn call(
                            &mut self,
                            request: tonic::Request<super::GetInstallmentPlanRequest>,
                        ) -> Self::Future {
                            let inner = Arc::clone(&self.0);
                            let fut = async move {
                                <T as FinanceService>::get_installment_plan(&inner, request)
                                    .await
                            };
                            Box::pin(fut)
                        }
                    }
                    let accept_compression_encodings = self.accept_compression_encodings;
                    let send_compression_encodings = self.send_compression_encodings;
                    let max_decoding_message_size = self.max_decoding_message_size;
                    let max_encoding_message_size = self.max_encoding_message_size;
                    let inner = self.inner.clone();
                    let fut = async move {
                        let method = GetInstallmentPlanSvc(inner);
                        let codec = tonic::codec::ProstCodec::default();
                        let mut grpc = tonic::server::Grpc::new(codec)
                            .apply_compression_config(
                                accept_compression_encodings,
                                send_compression_encodings,
                            )
                            .apply_max_message_size_config(
                                max_decoding_message_size,
                                max_encoding_message_size,
                            );
                        let res = grpc.unary(method, req).await;
                        Ok(res)
                    };
                    Box::pin(fut)
                }
                "/finance.v1.FinanceService/ListLinkableTransfers" => {
                    #[allow(non_camel_case_types)]
                    struct ListLinkableTransfersSvc<T: FinanceService>(pub Arc<T>);
                    impl<
                        T: FinanceService,
                    > tonic::server::UnaryService<super::ListLinkableTransfersRequest>
                    for ListLinkableTransfersSvc<T> {
                        type Response = super::ListLinkableTransfersResponse;
                        type Future = BoxFuture<
                            tonic::Response<Self::Response>,
                            tonic::Status,
                        >;
                        fn call(
                            &mut self,
                            request: tonic::Request<super::ListLinkableTransfersRequest>,
                        ) -> Self::Future {
                            let inner = Arc::clone(&self.0);
                            let fut = async move {
                                <T as FinanceService>::list_linkable_transfers(
                                        &inner,
                                        request,
                                    )
                                    .await
                            };
                            Box::pin(fut)
                        }
                    }
                    let accept_compression_encodings = self.accept_compression_encodings;
                    let send_compression_encodings = self.send_compression_encodings;
                    let max_decoding_message_size = self.max_decoding_message_size;
                    let max_encoding_message_size = self.max_encoding_message_size;
                    let inner = self.inner.clone();
                    let fut = async move {
                        let method = ListLinkableTransfersSvc(inner);
                        let codec = tonic::codec::ProstCodec::default();
                        let mut grpc = tonic::server::Grpc::new(codec)
                            .apply_compression_config(
                                accept_compression_encodings,
                                send_compression_encodings,
                            )
                            .apply_max_message_size_config(
                                max_decoding_message_size,
                                max_encoding_message_size,
                            );
                        let res = grpc.unary(method, req).await;
                        Ok(res)
                    };
                    Box::pin(fut)
                }
                "/finance.v1.FinanceService/PreviewInstallmentSettlement" => {
                    #[allow(non_camel_case_types)]
                    struct PreviewInstallmentSettlementSvc<T: FinanceService>(
                        pub Arc<T>,
                    );
                    impl<
                        T: FinanceService,
                    > tonic::server::UnaryService<
                        super::PreviewInstallmentSettlementRequest,
                    > for PreviewInstallmentSettlementSvc<T> {
                        type Response = super::PreviewInstallmentSettlementResponse;
                        type Future = BoxFuture<
                            tonic::Response<Self::Response>,
                            tonic::Status,
                        >;
                        fn call(
                            &mut self,
                            request: tonic::Request<
                                super::PreviewInstallmentSettlementRequest,
                            >,
                        ) -> Self::Future {
                            let inner = Arc::clone(&self.0);
                            let fut = async move {
                                <T as FinanceService>::preview_installment_settlement(
                                        &inner,
                                        request,
                                    )
                                    .await
                            };
                            Box::pin(fut)
                        }
                    }
                    let accept_compression_encodings = self.accept_compression_encodings;
                    let send_compression_encodings = self.send_compression_encodings;
                    let max_decoding_message_size = self.max_decoding_message_size;
                    let max_encoding_message_size = self.max_encoding_message_size;
                    let inner = self.inner.clone();
                    let fut = async move {
                        let method = PreviewInstallmentSettlementSvc(inner);
                        let codec = tonic::codec::ProstCodec::default();
                        let mut grpc = tonic::server::Grpc::new(codec)
                            .apply_compression_config(
                                accept_compression_encodings,
                                send_compression_encodings,
                            )
                            .apply_max_message_size_config(
                                max_decoding_message_size,
                                max_encoding_message_size,
                            );
                        let res = grpc.unary(method, req).await;
                        Ok(res)
                    };
                    Box::pin(fut)
                }
                "/finance.v1.FinanceService/CreateInstallmentPlan" => {
                    #[allow(non_camel_case_types)]
                    struct CreateInstallmentPlanSvc<T: FinanceService>(pub Arc<T>);
                    impl<
                        T: FinanceService,
                    > tonic::server::UnaryService<super::CreateInstallmentPlanRequest>
                    for CreateInstallmentPlanSvc<T> {
                        type Response = super::CreateInstallmentPlanResponse;
                        type Future = BoxFuture<
                            tonic::Response<Self::Response>,
                            tonic::Status,
                        >;
                        fn call(
                            &mut self,
                            request: tonic::Request<super::CreateInstallmentPlanRequest>,
                        ) -> Self::Future {
                            let inner = Arc::clone(&self.0);
                            let fut = async move {
                                <T as FinanceService>::create_installment_plan(
                                        &inner,
                                        request,
                                    )
                                    .await
                            };
                            Box::pin(fut)
                        }
                    }
                    let accept_compression_encodings = self.accept_compression_encodings;
                    let send_compression_encodings = self.send_compression_encodings;
                    let max_decoding_message_size = self.max_decoding_message_size;
                    let max_encoding_message_size = self.max_encoding_message_size;
                    let inner = self.inner.clone();
                    let fut = async move {
                        let method = CreateInstallmentPlanSvc(inner);
                        let codec = tonic::codec::ProstCodec::default();
                        let mut grpc = tonic::server::Grpc::new(codec)
                            .apply_compression_config(
                                accept_compression_encodings,
                                send_compression_encodings,
                            )
                            .apply_max_message_size_config(
                                max_decoding_message_size,
                                max_encoding_message_size,
                            );
                        let res = grpc.unary(method, req).await;
                        Ok(res)
                    };
                    Box::pin(fut)
                }
                "/finance.v1.FinanceService/UpdateInstallmentPlan" => {
                    #[allow(non_camel_case_types)]
                    struct UpdateInstallmentPlanSvc<T: FinanceService>(pub Arc<T>);
                    impl<
                        T: FinanceService,
                    > tonic::server::UnaryService<super::UpdateInstallmentPlanRequest>
                    for UpdateInstallmentPlanSvc<T> {
                        type Response = super::UpdateInstallmentPlanResponse;
                        type Future = BoxFuture<
                            tonic::Response<Self::Response>,
                            tonic::Status,
                        >;
                        fn call(
                            &mut self,
                            request: tonic::Request<super::UpdateInstallmentPlanRequest>,
                        ) -> Self::Future {
                            let inner = Arc::clone(&self.0);
                            let fut = async move {
                                <T as FinanceService>::update_installment_plan(
                                        &inner,
                                        request,
                                    )
                                    .await
                            };
                            Box::pin(fut)
                        }
                    }
                    let accept_compression_encodings = self.accept_compression_encodings;
                    let send_compression_encodings = self.send_compression_encodings;
                    let max_decoding_message_size = self.max_decoding_message_size;
                    let max_encoding_message_size = self.max_encoding_message_size;
                    let inner = self.inner.clone();
                    let fut = async move {
                        let method = UpdateInstallmentPlanSvc(inner);
                        let codec = tonic::codec::ProstCodec::default();
                        let mut grpc = tonic::server::Grpc::new(codec)
                            .apply_compression_config(
                                accept_compression_encodings,
                                send_compression_encodings,
                            )
                            .apply_max_message_size_config(
                                max_decoding_message_size,
                                max_encoding_message_size,
                            );
                        let res = grpc.unary(method, req).await;
                        Ok(res)
                    };
                    Box::pin(fut)
                }
                "/finance.v1.FinanceService/CancelInstallmentPlan" => {
                    #[allow(non_camel_case_types)]
                    struct CancelInstallmentPlanSvc<T: FinanceService>(pub Arc<T>);
                    impl<
                        T: FinanceService,
                    > tonic::server::UnaryService<super::CancelInstallmentPlanRequest>
                    for CancelInstallmentPlanSvc<T> {
                        type Response = super::CancelInstallmentPlanResponse;
                        type Future = BoxFuture<
                            tonic::Response<Self::Response>,
                            tonic::Status,
                        >;
                        fn call(
                            &mut self,
                            request: tonic::Request<super::CancelInstallmentPlanRequest>,
                        ) -> Self::Future {
                            let inner = Arc::clone(&self.0);
                            let fut = async move {
                                <T as FinanceService>::cancel_installment_plan(
                                        &inner,
                                        request,
                                    )
                                    .await
                            };
                            Box::pin(fut)
                        }
                    }
                    let accept_compression_encodings = self.accept_compression_encodings;
                    let send_compression_encodings = self.send_compression_encodings;
                    let max_decoding_message_size = self.max_decoding_message_size;
                    let max_encoding_message_size = self.max_encoding_message_size;
                    let inner = self.inner.clone();
                    let fut = async move {
                        let method = CancelInstallmentPlanSvc(inner);
                        let codec = tonic::codec::ProstCodec::default();
                        let mut grpc = tonic::server::Grpc::new(codec)
                            .apply_compression_config(
                                accept_compression_encodings,
                                send_compression_encodings,
                            )
                            .apply_max_message_size_config(
                                max_decoding_message_size,
                                max_encoding_message_size,
                            );
                        let res = grpc.unary(method, req).await;
                        Ok(res)
                    };
                    Box::pin(fut)
                }
                "/finance.v1.FinanceService/MarkInstallmentCharged" => {
                    #[allow(non_camel_case_types)]
                    struct MarkInstallmentChargedSvc<T: FinanceService>(pub Arc<T>);
                    impl<
                        T: FinanceService,
                    > tonic::server::UnaryService<super::MarkInstallmentChargedRequest>
                    for MarkInstallmentChargedSvc<T> {
                        type Response = super::MarkInstallmentChargedResponse;
                        type Future = BoxFuture<
                            tonic::Response<Self::Response>,
                            tonic::Status,
                        >;
                        fn call(
                            &mut self,
                            request: tonic::Request<super::MarkInstallmentChargedRequest>,
                        ) -> Self::Future {
                            let inner = Arc::clone(&self.0);
                            let fut = async move {
                                <T as FinanceService>::mark_installment_charged(
                                        &inner,
                                        request,
                                    )
                                    .await
                            };
                            Box::pin(fut)
                        }
                    }
                    let accept_compression_encodings = self.accept_compression_encodings;
                    let send_compression_encodings = self.send_compression_encodings;
                    let max_decoding_message_size = self.max_decoding_message_size;
                    let max_encoding_message_size = self.max_encoding_message_size;
                    let inner = self.inner.clone();
                    let fut = async move {
                        let method = MarkInstallmentChargedSvc(inner);
                        let codec = tonic::codec::ProstCodec::default();
                        let mut grpc = tonic::server::Grpc::new(codec)
                            .apply_compression_config(
                                accept_compression_encodings,
                                send_compression_encodings,
                            )
                            .apply_max_message_size_config(
                                max_decoding_message_size,
                                max_encoding_message_size,
                            );
                        let res = grpc.unary(method, req).await;
                        Ok(res)
                    };
                    Box::pin(fut)
                }
                "/finance.v1.FinanceService/RecordInstallmentCharge" => {
                    #[allow(non_camel_case_types)]
                    struct RecordInstallmentChargeSvc<T: FinanceService>(pub Arc<T>);
                    impl<
                        T: FinanceService,
                    > tonic::server::UnaryService<super::RecordInstallmentChargeRequest>
                    for RecordInstallmentChargeSvc<T> {
                        type Response = super::RecordInstallmentChargeResponse;
                        type Future = BoxFuture<
                            tonic::Response<Self::Response>,
                            tonic::Status,
                        >;
                        fn call(
                            &mut self,
                            request: tonic::Request<
                                super::RecordInstallmentChargeRequest,
                            >,
                        ) -> Self::Future {
                            let inner = Arc::clone(&self.0);
                            let fut = async move {
                                <T as FinanceService>::record_installment_charge(
                                        &inner,
                                        request,
                                    )
                                    .await
                            };
                            Box::pin(fut)
                        }
                    }
                    let accept_compression_encodings = self.accept_compression_encodings;
                    let send_compression_encodings = self.send_compression_encodings;
                    let max_decoding_message_size = self.max_decoding_message_size;
                    let max_encoding_message_size = self.max_encoding_message_size;
                    let inner = self.inner.clone();
                    let fut = async move {
                        let method = RecordInstallmentChargeSvc(inner);
                        let codec = tonic::codec::ProstCodec::default();
                        let mut grpc = tonic::server::Grpc::new(codec)
                            .apply_compression_config(
                                accept_compression_encodings,
                                send_compression_encodings,
                            )
                            .apply_max_message_size_config(
                                max_decoding_message_size,
                                max_encoding_message_size,
                            );
                        let res = grpc.unary(method, req).await;
                        Ok(res)
                    };
                    Box::pin(fut)
                }
                "/finance.v1.FinanceService/UndoInstallmentCharge" => {
                    #[allow(non_camel_case_types)]
                    struct UndoInstallmentChargeSvc<T: FinanceService>(pub Arc<T>);
                    impl<
                        T: FinanceService,
                    > tonic::server::UnaryService<super::UndoInstallmentChargeRequest>
                    for UndoInstallmentChargeSvc<T> {
                        type Response = super::UndoInstallmentChargeResponse;
                        type Future = BoxFuture<
                            tonic::Response<Self::Response>,
                            tonic::Status,
                        >;
                        fn call(
                            &mut self,
                            request: tonic::Request<super::UndoInstallmentChargeRequest>,
                        ) -> Self::Future {
                            let inner = Arc::clone(&self.0);
                            let fut = async move {
                                <T as FinanceService>::undo_installment_charge(
                                        &inner,
                                        request,
                                    )
                                    .await
                            };
                            Box::pin(fut)
                        }
                    }
                    let accept_compression_encodings = self.accept_compression_encodings;
                    let send_compression_encodings = self.send_compression_encodings;
                    let max_decoding_message_size = self.max_decoding_message_size;
                    let max_encoding_message_size = self.max_encoding_message_size;
                    let inner = self.inner.clone();
                    let fut = async move {
                        let method = UndoInstallmentChargeSvc(inner);
                        let codec = tonic::codec::ProstCodec::default();
                        let mut grpc = tonic::server::Grpc::new(codec)
                            .apply_compression_config(
                                accept_compression_encodings,
                                send_compression_encodings,
                            )
                            .apply_max_message_size_config(
                                max_decoding_message_size,
                                max_encoding_message_size,
                            );
                        let res = grpc.unary(method, req).await;
                        Ok(res)
                    };
                    Box::pin(fut)
                }
                "/finance.v1.FinanceService/RecordInstallmentPayment" => {
                    #[allow(non_camel_case_types)]
                    struct RecordInstallmentPaymentSvc<T: FinanceService>(pub Arc<T>);
                    impl<
                        T: FinanceService,
                    > tonic::server::UnaryService<super::RecordInstallmentPaymentRequest>
                    for RecordInstallmentPaymentSvc<T> {
                        type Response = super::RecordInstallmentPaymentResponse;
                        type Future = BoxFuture<
                            tonic::Response<Self::Response>,
                            tonic::Status,
                        >;
                        fn call(
                            &mut self,
                            request: tonic::Request<
                                super::RecordInstallmentPaymentRequest,
                            >,
                        ) -> Self::Future {
                            let inner = Arc::clone(&self.0);
                            let fut = async move {
                                <T as FinanceService>::record_installment_payment(
                                        &inner,
                                        request,
                                    )
                                    .await
                            };
                            Box::pin(fut)
                        }
                    }
                    let accept_compression_encodings = self.accept_compression_encodings;
                    let send_compression_encodings = self.send_compression_encodings;
                    let max_decoding_message_size = self.max_decoding_message_size;
                    let max_encoding_message_size = self.max_encoding_message_size;
                    let inner = self.inner.clone();
                    let fut = async move {
                        let method = RecordInstallmentPaymentSvc(inner);
                        let codec = tonic::codec::ProstCodec::default();
                        let mut grpc = tonic::server::Grpc::new(codec)
                            .apply_compression_config(
                                accept_compression_encodings,
                                send_compression_encodings,
                            )
                            .apply_max_message_size_config(
                                max_decoding_message_size,
                                max_encoding_message_size,
                            );
                        let res = grpc.unary(method, req).await;
                        Ok(res)
                    };
                    Box::pin(fut)
                }
                "/finance.v1.FinanceService/UndoInstallmentPayment" => {
                    #[allow(non_camel_case_types)]
                    struct UndoInstallmentPaymentSvc<T: FinanceService>(pub Arc<T>);
                    impl<
                        T: FinanceService,
                    > tonic::server::UnaryService<super::UndoInstallmentPaymentRequest>
                    for UndoInstallmentPaymentSvc<T> {
                        type Response = super::UndoInstallmentPaymentResponse;
                        type Future = BoxFuture<
                            tonic::Response<Self::Response>,
                            tonic::Status,
                        >;
                        fn call(
                            &mut self,
                            request: tonic::Request<super::UndoInstallmentPaymentRequest>,
                        ) -> Self::Future {
                            let inner = Arc::clone(&self.0);
                            let fut = async move {
                                <T as FinanceService>::undo_installment_payment(
                                        &inner,
                                        request,
                                    )
                                    .await
                            };
                            Box::pin(fut)
                        }
                    }
                    let accept_compression_encodings = self.accept_compression_encodings;
                    let send_compression_encodings = self.send_compression_encodings;
                    let max_decoding_message_size = self.max_decoding_message_size;
                    let max_encoding_message_size = self.max_encoding_message_size;
                    let inner = self.inner.clone();
                    let fut = async move {
                        let method = UndoInstallmentPaymentSvc(inner);
                        let codec = tonic::codec::ProstCodec::default();
                        let mut grpc = tonic::server::Grpc::new(codec)
                            .apply_compression_config(
                                accept_compression_encodings,
                                send_compression_encodings,
                            )
                            .apply_max_message_size_config(
                                max_decoding_message_size,
                                max_encoding_message_size,
                            );
                        let res = grpc.unary(method, req).await;
                        Ok(res)
                    };
                    Box::pin(fut)
                }
                "/finance.v1.FinanceService/WaiveInstallment" => {
                    #[allow(non_camel_case_types)]
                    struct WaiveInstallmentSvc<T: FinanceService>(pub Arc<T>);
                    impl<
                        T: FinanceService,
                    > tonic::server::UnaryService<super::WaiveInstallmentRequest>
                    for WaiveInstallmentSvc<T> {
                        type Response = super::WaiveInstallmentResponse;
                        type Future = BoxFuture<
                            tonic::Response<Self::Response>,
                            tonic::Status,
                        >;
                        fn call(
                            &mut self,
                            request: tonic::Request<super::WaiveInstallmentRequest>,
                        ) -> Self::Future {
                            let inner = Arc::clone(&self.0);
                            let fut = async move {
                                <T as FinanceService>::waive_installment(&inner, request)
                                    .await
                            };
                            Box::pin(fut)
                        }
                    }
                    let accept_compression_encodings = self.accept_compression_encodings;
                    let send_compression_encodings = self.send_compression_encodings;
                    let max_decoding_message_size = self.max_decoding_message_size;
                    let max_encoding_message_size = self.max_encoding_message_size;
                    let inner = self.inner.clone();
                    let fut = async move {
                        let method = WaiveInstallmentSvc(inner);
                        let codec = tonic::codec::ProstCodec::default();
                        let mut grpc = tonic::server::Grpc::new(codec)
                            .apply_compression_config(
                                accept_compression_encodings,
                                send_compression_encodings,
                            )
                            .apply_max_message_size_config(
                                max_decoding_message_size,
                                max_encoding_message_size,
                            );
                        let res = grpc.unary(method, req).await;
                        Ok(res)
                    };
                    Box::pin(fut)
                }
                "/finance.v1.FinanceService/SettleInstallmentPlan" => {
                    #[allow(non_camel_case_types)]
                    struct SettleInstallmentPlanSvc<T: FinanceService>(pub Arc<T>);
                    impl<
                        T: FinanceService,
                    > tonic::server::UnaryService<super::SettleInstallmentPlanRequest>
                    for SettleInstallmentPlanSvc<T> {
                        type Response = super::SettleInstallmentPlanResponse;
                        type Future = BoxFuture<
                            tonic::Response<Self::Response>,
                            tonic::Status,
                        >;
                        fn call(
                            &mut self,
                            request: tonic::Request<super::SettleInstallmentPlanRequest>,
                        ) -> Self::Future {
                            let inner = Arc::clone(&self.0);
                            let fut = async move {
                                <T as FinanceService>::settle_installment_plan(
                                        &inner,
                                        request,
                                    )
                                    .await
                            };
                            Box::pin(fut)
                        }
                    }
                    let accept_compression_encodings = self.accept_compression_encodings;
                    let send_compression_encodings = self.send_compression_encodings;
                    let max_decoding_message_size = self.max_decoding_message_size;
                    let max_encoding_message_size = self.max_encoding_message_size;
                    let inner = self.inner.clone();
                    let fut = async move {
                        let method = SettleInstallmentPlanSvc(inner);
                        let codec = tonic::codec::ProstCodec::default();
                        let mut grpc = tonic::server::Grpc::new(codec)
                            .apply_compression_config(
                                accept_compression_encodings,
                                send_compression_encodings,
                            )
                            .apply_max_message_size_config(
                                max_decoding_message_size,
                                max_encoding_message_size,
                            );
                        let res = grpc.unary(method, req).await;
                        Ok(res)
                    };
                    Box::pin(fut)
                }
                "/finance.v1.FinanceService/UndoInstallmentSettlement" => {
                    #[allow(non_camel_case_types)]
                    struct UndoInstallmentSettlementSvc<T: FinanceService>(pub Arc<T>);
                    impl<
                        T: FinanceService,
                    > tonic::server::UnaryService<
                        super::UndoInstallmentSettlementRequest,
                    > for UndoInstallmentSettlementSvc<T> {
                        type Response = super::UndoInstallmentSettlementResponse;
                        type Future = BoxFuture<
                            tonic::Response<Self::Response>,
                            tonic::Status,
                        >;
                        fn call(
                            &mut self,
                            request: tonic::Request<
                                super::UndoInstallmentSettlementRequest,
                            >,
                        ) -> Self::Future {
                            let inner = Arc::clone(&self.0);
                            let fut = async move {
                                <T as FinanceService>::undo_installment_settlement(
                                        &inner,
                                        request,
                                    )
                                    .await
                            };
                            Box::pin(fut)
                        }
                    }
                    let accept_compression_encodings = self.accept_compression_encodings;
                    let send_compression_encodings = self.send_compression_encodings;
                    let max_decoding_message_size = self.max_decoding_message_size;
                    let max_encoding_message_size = self.max_encoding_message_size;
                    let inner = self.inner.clone();
                    let fut = async move {
                        let method = UndoInstallmentSettlementSvc(inner);
                        let codec = tonic::codec::ProstCodec::default();
                        let mut grpc = tonic::server::Grpc::new(codec)
                            .apply_compression_config(
                                accept_compression_encodings,
                                send_compression_encodings,
                            )
                            .apply_max_message_size_config(
                                max_decoding_message_size,
                                max_encoding_message_size,
                            );
                        let res = grpc.unary(method, req).await;
                        Ok(res)
                    };
                    Box::pin(fut)
                }
                "/finance.v1.FinanceService/UpdateSettings" => {
                    #[allow(non_camel_case_types)]
                    struct UpdateSettingsSvc<T: FinanceService>(pub Arc<T>);
                    impl<
                        T: FinanceService,
                    > tonic::server::UnaryService<super::UpdateSettingsRequest>
                    for UpdateSettingsSvc<T> {
                        type Response = super::UpdateSettingsResponse;
                        type Future = BoxFuture<
                            tonic::Response<Self::Response>,
                            tonic::Status,
                        >;
                        fn call(
                            &mut self,
                            request: tonic::Request<super::UpdateSettingsRequest>,
                        ) -> Self::Future {
                            let inner = Arc::clone(&self.0);
                            let fut = async move {
                                <T as FinanceService>::update_settings(&inner, request)
                                    .await
                            };
                            Box::pin(fut)
                        }
                    }
                    let accept_compression_encodings = self.accept_compression_encodings;
                    let send_compression_encodings = self.send_compression_encodings;
                    let max_decoding_message_size = self.max_decoding_message_size;
                    let max_encoding_message_size = self.max_encoding_message_size;
                    let inner = self.inner.clone();
                    let fut = async move {
                        let method = UpdateSettingsSvc(inner);
                        let codec = tonic::codec::ProstCodec::default();
                        let mut grpc = tonic::server::Grpc::new(codec)
                            .apply_compression_config(
                                accept_compression_encodings,
                                send_compression_encodings,
                            )
                            .apply_max_message_size_config(
                                max_decoding_message_size,
                                max_encoding_message_size,
                            );
                        let res = grpc.unary(method, req).await;
                        Ok(res)
                    };
                    Box::pin(fut)
                }
                "/finance.v1.FinanceService/SetInterestTerms" => {
                    #[allow(non_camel_case_types)]
                    struct SetInterestTermsSvc<T: FinanceService>(pub Arc<T>);
                    impl<
                        T: FinanceService,
                    > tonic::server::UnaryService<super::SetInterestTermsRequest>
                    for SetInterestTermsSvc<T> {
                        type Response = super::SetInterestTermsResponse;
                        type Future = BoxFuture<
                            tonic::Response<Self::Response>,
                            tonic::Status,
                        >;
                        fn call(
                            &mut self,
                            request: tonic::Request<super::SetInterestTermsRequest>,
                        ) -> Self::Future {
                            let inner = Arc::clone(&self.0);
                            let fut = async move {
                                <T as FinanceService>::set_interest_terms(&inner, request)
                                    .await
                            };
                            Box::pin(fut)
                        }
                    }
                    let accept_compression_encodings = self.accept_compression_encodings;
                    let send_compression_encodings = self.send_compression_encodings;
                    let max_decoding_message_size = self.max_decoding_message_size;
                    let max_encoding_message_size = self.max_encoding_message_size;
                    let inner = self.inner.clone();
                    let fut = async move {
                        let method = SetInterestTermsSvc(inner);
                        let codec = tonic::codec::ProstCodec::default();
                        let mut grpc = tonic::server::Grpc::new(codec)
                            .apply_compression_config(
                                accept_compression_encodings,
                                send_compression_encodings,
                            )
                            .apply_max_message_size_config(
                                max_decoding_message_size,
                                max_encoding_message_size,
                            );
                        let res = grpc.unary(method, req).await;
                        Ok(res)
                    };
                    Box::pin(fut)
                }
                "/finance.v1.FinanceService/ListInterestTerms" => {
                    #[allow(non_camel_case_types)]
                    struct ListInterestTermsSvc<T: FinanceService>(pub Arc<T>);
                    impl<
                        T: FinanceService,
                    > tonic::server::UnaryService<super::ListInterestTermsRequest>
                    for ListInterestTermsSvc<T> {
                        type Response = super::ListInterestTermsResponse;
                        type Future = BoxFuture<
                            tonic::Response<Self::Response>,
                            tonic::Status,
                        >;
                        fn call(
                            &mut self,
                            request: tonic::Request<super::ListInterestTermsRequest>,
                        ) -> Self::Future {
                            let inner = Arc::clone(&self.0);
                            let fut = async move {
                                <T as FinanceService>::list_interest_terms(&inner, request)
                                    .await
                            };
                            Box::pin(fut)
                        }
                    }
                    let accept_compression_encodings = self.accept_compression_encodings;
                    let send_compression_encodings = self.send_compression_encodings;
                    let max_decoding_message_size = self.max_decoding_message_size;
                    let max_encoding_message_size = self.max_encoding_message_size;
                    let inner = self.inner.clone();
                    let fut = async move {
                        let method = ListInterestTermsSvc(inner);
                        let codec = tonic::codec::ProstCodec::default();
                        let mut grpc = tonic::server::Grpc::new(codec)
                            .apply_compression_config(
                                accept_compression_encodings,
                                send_compression_encodings,
                            )
                            .apply_max_message_size_config(
                                max_decoding_message_size,
                                max_encoding_message_size,
                            );
                        let res = grpc.unary(method, req).await;
                        Ok(res)
                    };
                    Box::pin(fut)
                }
                "/finance.v1.FinanceService/CancelScheduledInterestTerms" => {
                    #[allow(non_camel_case_types)]
                    struct CancelScheduledInterestTermsSvc<T: FinanceService>(
                        pub Arc<T>,
                    );
                    impl<
                        T: FinanceService,
                    > tonic::server::UnaryService<
                        super::CancelScheduledInterestTermsRequest,
                    > for CancelScheduledInterestTermsSvc<T> {
                        type Response = super::CancelScheduledInterestTermsResponse;
                        type Future = BoxFuture<
                            tonic::Response<Self::Response>,
                            tonic::Status,
                        >;
                        fn call(
                            &mut self,
                            request: tonic::Request<
                                super::CancelScheduledInterestTermsRequest,
                            >,
                        ) -> Self::Future {
                            let inner = Arc::clone(&self.0);
                            let fut = async move {
                                <T as FinanceService>::cancel_scheduled_interest_terms(
                                        &inner,
                                        request,
                                    )
                                    .await
                            };
                            Box::pin(fut)
                        }
                    }
                    let accept_compression_encodings = self.accept_compression_encodings;
                    let send_compression_encodings = self.send_compression_encodings;
                    let max_decoding_message_size = self.max_decoding_message_size;
                    let max_encoding_message_size = self.max_encoding_message_size;
                    let inner = self.inner.clone();
                    let fut = async move {
                        let method = CancelScheduledInterestTermsSvc(inner);
                        let codec = tonic::codec::ProstCodec::default();
                        let mut grpc = tonic::server::Grpc::new(codec)
                            .apply_compression_config(
                                accept_compression_encodings,
                                send_compression_encodings,
                            )
                            .apply_max_message_size_config(
                                max_decoding_message_size,
                                max_encoding_message_size,
                            );
                        let res = grpc.unary(method, req).await;
                        Ok(res)
                    };
                    Box::pin(fut)
                }
                "/finance.v1.FinanceService/RecordInterestPayment" => {
                    #[allow(non_camel_case_types)]
                    struct RecordInterestPaymentSvc<T: FinanceService>(pub Arc<T>);
                    impl<
                        T: FinanceService,
                    > tonic::server::UnaryService<super::RecordInterestPaymentRequest>
                    for RecordInterestPaymentSvc<T> {
                        type Response = super::RecordInterestPaymentResponse;
                        type Future = BoxFuture<
                            tonic::Response<Self::Response>,
                            tonic::Status,
                        >;
                        fn call(
                            &mut self,
                            request: tonic::Request<super::RecordInterestPaymentRequest>,
                        ) -> Self::Future {
                            let inner = Arc::clone(&self.0);
                            let fut = async move {
                                <T as FinanceService>::record_interest_payment(
                                        &inner,
                                        request,
                                    )
                                    .await
                            };
                            Box::pin(fut)
                        }
                    }
                    let accept_compression_encodings = self.accept_compression_encodings;
                    let send_compression_encodings = self.send_compression_encodings;
                    let max_decoding_message_size = self.max_decoding_message_size;
                    let max_encoding_message_size = self.max_encoding_message_size;
                    let inner = self.inner.clone();
                    let fut = async move {
                        let method = RecordInterestPaymentSvc(inner);
                        let codec = tonic::codec::ProstCodec::default();
                        let mut grpc = tonic::server::Grpc::new(codec)
                            .apply_compression_config(
                                accept_compression_encodings,
                                send_compression_encodings,
                            )
                            .apply_max_message_size_config(
                                max_decoding_message_size,
                                max_encoding_message_size,
                            );
                        let res = grpc.unary(method, req).await;
                        Ok(res)
                    };
                    Box::pin(fut)
                }
                "/finance.v1.FinanceService/GetInterestProjection" => {
                    #[allow(non_camel_case_types)]
                    struct GetInterestProjectionSvc<T: FinanceService>(pub Arc<T>);
                    impl<
                        T: FinanceService,
                    > tonic::server::UnaryService<super::GetInterestProjectionRequest>
                    for GetInterestProjectionSvc<T> {
                        type Response = super::GetInterestProjectionResponse;
                        type Future = BoxFuture<
                            tonic::Response<Self::Response>,
                            tonic::Status,
                        >;
                        fn call(
                            &mut self,
                            request: tonic::Request<super::GetInterestProjectionRequest>,
                        ) -> Self::Future {
                            let inner = Arc::clone(&self.0);
                            let fut = async move {
                                <T as FinanceService>::get_interest_projection(
                                        &inner,
                                        request,
                                    )
                                    .await
                            };
                            Box::pin(fut)
                        }
                    }
                    let accept_compression_encodings = self.accept_compression_encodings;
                    let send_compression_encodings = self.send_compression_encodings;
                    let max_decoding_message_size = self.max_decoding_message_size;
                    let max_encoding_message_size = self.max_encoding_message_size;
                    let inner = self.inner.clone();
                    let fut = async move {
                        let method = GetInterestProjectionSvc(inner);
                        let codec = tonic::codec::ProstCodec::default();
                        let mut grpc = tonic::server::Grpc::new(codec)
                            .apply_compression_config(
                                accept_compression_encodings,
                                send_compression_encodings,
                            )
                            .apply_max_message_size_config(
                                max_decoding_message_size,
                                max_encoding_message_size,
                            );
                        let res = grpc.unary(method, req).await;
                        Ok(res)
                    };
                    Box::pin(fut)
                }
                "/finance.v1.FinanceService/GetInterestProjections" => {
                    #[allow(non_camel_case_types)]
                    struct GetInterestProjectionsSvc<T: FinanceService>(pub Arc<T>);
                    impl<
                        T: FinanceService,
                    > tonic::server::UnaryService<super::GetInterestProjectionsRequest>
                    for GetInterestProjectionsSvc<T> {
                        type Response = super::GetInterestProjectionsResponse;
                        type Future = BoxFuture<
                            tonic::Response<Self::Response>,
                            tonic::Status,
                        >;
                        fn call(
                            &mut self,
                            request: tonic::Request<super::GetInterestProjectionsRequest>,
                        ) -> Self::Future {
                            let inner = Arc::clone(&self.0);
                            let fut = async move {
                                <T as FinanceService>::get_interest_projections(
                                        &inner,
                                        request,
                                    )
                                    .await
                            };
                            Box::pin(fut)
                        }
                    }
                    let accept_compression_encodings = self.accept_compression_encodings;
                    let send_compression_encodings = self.send_compression_encodings;
                    let max_decoding_message_size = self.max_decoding_message_size;
                    let max_encoding_message_size = self.max_encoding_message_size;
                    let inner = self.inner.clone();
                    let fut = async move {
                        let method = GetInterestProjectionsSvc(inner);
                        let codec = tonic::codec::ProstCodec::default();
                        let mut grpc = tonic::server::Grpc::new(codec)
                            .apply_compression_config(
                                accept_compression_encodings,
                                send_compression_encodings,
                            )
                            .apply_max_message_size_config(
                                max_decoding_message_size,
                                max_encoding_message_size,
                            );
                        let res = grpc.unary(method, req).await;
                        Ok(res)
                    };
                    Box::pin(fut)
                }
                "/finance.v1.FinanceService/OpenTermDeposit" => {
                    #[allow(non_camel_case_types)]
                    struct OpenTermDepositSvc<T: FinanceService>(pub Arc<T>);
                    impl<
                        T: FinanceService,
                    > tonic::server::UnaryService<super::OpenTermDepositRequest>
                    for OpenTermDepositSvc<T> {
                        type Response = super::OpenTermDepositResponse;
                        type Future = BoxFuture<
                            tonic::Response<Self::Response>,
                            tonic::Status,
                        >;
                        fn call(
                            &mut self,
                            request: tonic::Request<super::OpenTermDepositRequest>,
                        ) -> Self::Future {
                            let inner = Arc::clone(&self.0);
                            let fut = async move {
                                <T as FinanceService>::open_term_deposit(&inner, request)
                                    .await
                            };
                            Box::pin(fut)
                        }
                    }
                    let accept_compression_encodings = self.accept_compression_encodings;
                    let send_compression_encodings = self.send_compression_encodings;
                    let max_decoding_message_size = self.max_decoding_message_size;
                    let max_encoding_message_size = self.max_encoding_message_size;
                    let inner = self.inner.clone();
                    let fut = async move {
                        let method = OpenTermDepositSvc(inner);
                        let codec = tonic::codec::ProstCodec::default();
                        let mut grpc = tonic::server::Grpc::new(codec)
                            .apply_compression_config(
                                accept_compression_encodings,
                                send_compression_encodings,
                            )
                            .apply_max_message_size_config(
                                max_decoding_message_size,
                                max_encoding_message_size,
                            );
                        let res = grpc.unary(method, req).await;
                        Ok(res)
                    };
                    Box::pin(fut)
                }
                "/finance.v1.FinanceService/GetDepositContract" => {
                    #[allow(non_camel_case_types)]
                    struct GetDepositContractSvc<T: FinanceService>(pub Arc<T>);
                    impl<
                        T: FinanceService,
                    > tonic::server::UnaryService<super::GetDepositContractRequest>
                    for GetDepositContractSvc<T> {
                        type Response = super::GetDepositContractResponse;
                        type Future = BoxFuture<
                            tonic::Response<Self::Response>,
                            tonic::Status,
                        >;
                        fn call(
                            &mut self,
                            request: tonic::Request<super::GetDepositContractRequest>,
                        ) -> Self::Future {
                            let inner = Arc::clone(&self.0);
                            let fut = async move {
                                <T as FinanceService>::get_deposit_contract(&inner, request)
                                    .await
                            };
                            Box::pin(fut)
                        }
                    }
                    let accept_compression_encodings = self.accept_compression_encodings;
                    let send_compression_encodings = self.send_compression_encodings;
                    let max_decoding_message_size = self.max_decoding_message_size;
                    let max_encoding_message_size = self.max_encoding_message_size;
                    let inner = self.inner.clone();
                    let fut = async move {
                        let method = GetDepositContractSvc(inner);
                        let codec = tonic::codec::ProstCodec::default();
                        let mut grpc = tonic::server::Grpc::new(codec)
                            .apply_compression_config(
                                accept_compression_encodings,
                                send_compression_encodings,
                            )
                            .apply_max_message_size_config(
                                max_decoding_message_size,
                                max_encoding_message_size,
                            );
                        let res = grpc.unary(method, req).await;
                        Ok(res)
                    };
                    Box::pin(fut)
                }
                "/finance.v1.FinanceService/ListDepositContracts" => {
                    #[allow(non_camel_case_types)]
                    struct ListDepositContractsSvc<T: FinanceService>(pub Arc<T>);
                    impl<
                        T: FinanceService,
                    > tonic::server::UnaryService<super::ListDepositContractsRequest>
                    for ListDepositContractsSvc<T> {
                        type Response = super::ListDepositContractsResponse;
                        type Future = BoxFuture<
                            tonic::Response<Self::Response>,
                            tonic::Status,
                        >;
                        fn call(
                            &mut self,
                            request: tonic::Request<super::ListDepositContractsRequest>,
                        ) -> Self::Future {
                            let inner = Arc::clone(&self.0);
                            let fut = async move {
                                <T as FinanceService>::list_deposit_contracts(
                                        &inner,
                                        request,
                                    )
                                    .await
                            };
                            Box::pin(fut)
                        }
                    }
                    let accept_compression_encodings = self.accept_compression_encodings;
                    let send_compression_encodings = self.send_compression_encodings;
                    let max_decoding_message_size = self.max_decoding_message_size;
                    let max_encoding_message_size = self.max_encoding_message_size;
                    let inner = self.inner.clone();
                    let fut = async move {
                        let method = ListDepositContractsSvc(inner);
                        let codec = tonic::codec::ProstCodec::default();
                        let mut grpc = tonic::server::Grpc::new(codec)
                            .apply_compression_config(
                                accept_compression_encodings,
                                send_compression_encodings,
                            )
                            .apply_max_message_size_config(
                                max_decoding_message_size,
                                max_encoding_message_size,
                            );
                        let res = grpc.unary(method, req).await;
                        Ok(res)
                    };
                    Box::pin(fut)
                }
                "/finance.v1.FinanceService/CorrectDepositTerms" => {
                    #[allow(non_camel_case_types)]
                    struct CorrectDepositTermsSvc<T: FinanceService>(pub Arc<T>);
                    impl<
                        T: FinanceService,
                    > tonic::server::UnaryService<super::CorrectDepositTermsRequest>
                    for CorrectDepositTermsSvc<T> {
                        type Response = super::CorrectDepositTermsResponse;
                        type Future = BoxFuture<
                            tonic::Response<Self::Response>,
                            tonic::Status,
                        >;
                        fn call(
                            &mut self,
                            request: tonic::Request<super::CorrectDepositTermsRequest>,
                        ) -> Self::Future {
                            let inner = Arc::clone(&self.0);
                            let fut = async move {
                                <T as FinanceService>::correct_deposit_terms(
                                        &inner,
                                        request,
                                    )
                                    .await
                            };
                            Box::pin(fut)
                        }
                    }
                    let accept_compression_encodings = self.accept_compression_encodings;
                    let send_compression_encodings = self.send_compression_encodings;
                    let max_decoding_message_size = self.max_decoding_message_size;
                    let max_encoding_message_size = self.max_encoding_message_size;
                    let inner = self.inner.clone();
                    let fut = async move {
                        let method = CorrectDepositTermsSvc(inner);
                        let codec = tonic::codec::ProstCodec::default();
                        let mut grpc = tonic::server::Grpc::new(codec)
                            .apply_compression_config(
                                accept_compression_encodings,
                                send_compression_encodings,
                            )
                            .apply_max_message_size_config(
                                max_decoding_message_size,
                                max_encoding_message_size,
                            );
                        let res = grpc.unary(method, req).await;
                        Ok(res)
                    };
                    Box::pin(fut)
                }
                "/finance.v1.FinanceService/SetDepositAutoRenew" => {
                    #[allow(non_camel_case_types)]
                    struct SetDepositAutoRenewSvc<T: FinanceService>(pub Arc<T>);
                    impl<
                        T: FinanceService,
                    > tonic::server::UnaryService<super::SetDepositAutoRenewRequest>
                    for SetDepositAutoRenewSvc<T> {
                        type Response = super::SetDepositAutoRenewResponse;
                        type Future = BoxFuture<
                            tonic::Response<Self::Response>,
                            tonic::Status,
                        >;
                        fn call(
                            &mut self,
                            request: tonic::Request<super::SetDepositAutoRenewRequest>,
                        ) -> Self::Future {
                            let inner = Arc::clone(&self.0);
                            let fut = async move {
                                <T as FinanceService>::set_deposit_auto_renew(
                                        &inner,
                                        request,
                                    )
                                    .await
                            };
                            Box::pin(fut)
                        }
                    }
                    let accept_compression_encodings = self.accept_compression_encodings;
                    let send_compression_encodings = self.send_compression_encodings;
                    let max_decoding_message_size = self.max_decoding_message_size;
                    let max_encoding_message_size = self.max_encoding_message_size;
                    let inner = self.inner.clone();
                    let fut = async move {
                        let method = SetDepositAutoRenewSvc(inner);
                        let codec = tonic::codec::ProstCodec::default();
                        let mut grpc = tonic::server::Grpc::new(codec)
                            .apply_compression_config(
                                accept_compression_encodings,
                                send_compression_encodings,
                            )
                            .apply_max_message_size_config(
                                max_decoding_message_size,
                                max_encoding_message_size,
                            );
                        let res = grpc.unary(method, req).await;
                        Ok(res)
                    };
                    Box::pin(fut)
                }
                "/finance.v1.FinanceService/SettleDepositMaturity" => {
                    #[allow(non_camel_case_types)]
                    struct SettleDepositMaturitySvc<T: FinanceService>(pub Arc<T>);
                    impl<
                        T: FinanceService,
                    > tonic::server::UnaryService<super::SettleDepositMaturityRequest>
                    for SettleDepositMaturitySvc<T> {
                        type Response = super::SettleDepositMaturityResponse;
                        type Future = BoxFuture<
                            tonic::Response<Self::Response>,
                            tonic::Status,
                        >;
                        fn call(
                            &mut self,
                            request: tonic::Request<super::SettleDepositMaturityRequest>,
                        ) -> Self::Future {
                            let inner = Arc::clone(&self.0);
                            let fut = async move {
                                <T as FinanceService>::settle_deposit_maturity(
                                        &inner,
                                        request,
                                    )
                                    .await
                            };
                            Box::pin(fut)
                        }
                    }
                    let accept_compression_encodings = self.accept_compression_encodings;
                    let send_compression_encodings = self.send_compression_encodings;
                    let max_decoding_message_size = self.max_decoding_message_size;
                    let max_encoding_message_size = self.max_encoding_message_size;
                    let inner = self.inner.clone();
                    let fut = async move {
                        let method = SettleDepositMaturitySvc(inner);
                        let codec = tonic::codec::ProstCodec::default();
                        let mut grpc = tonic::server::Grpc::new(codec)
                            .apply_compression_config(
                                accept_compression_encodings,
                                send_compression_encodings,
                            )
                            .apply_max_message_size_config(
                                max_decoding_message_size,
                                max_encoding_message_size,
                            );
                        let res = grpc.unary(method, req).await;
                        Ok(res)
                    };
                    Box::pin(fut)
                }
                "/finance.v1.FinanceService/EarlyWithdrawTermDeposit" => {
                    #[allow(non_camel_case_types)]
                    struct EarlyWithdrawTermDepositSvc<T: FinanceService>(pub Arc<T>);
                    impl<
                        T: FinanceService,
                    > tonic::server::UnaryService<super::EarlyWithdrawTermDepositRequest>
                    for EarlyWithdrawTermDepositSvc<T> {
                        type Response = super::EarlyWithdrawTermDepositResponse;
                        type Future = BoxFuture<
                            tonic::Response<Self::Response>,
                            tonic::Status,
                        >;
                        fn call(
                            &mut self,
                            request: tonic::Request<
                                super::EarlyWithdrawTermDepositRequest,
                            >,
                        ) -> Self::Future {
                            let inner = Arc::clone(&self.0);
                            let fut = async move {
                                <T as FinanceService>::early_withdraw_term_deposit(
                                        &inner,
                                        request,
                                    )
                                    .await
                            };
                            Box::pin(fut)
                        }
                    }
                    let accept_compression_encodings = self.accept_compression_encodings;
                    let send_compression_encodings = self.send_compression_encodings;
                    let max_decoding_message_size = self.max_decoding_message_size;
                    let max_encoding_message_size = self.max_encoding_message_size;
                    let inner = self.inner.clone();
                    let fut = async move {
                        let method = EarlyWithdrawTermDepositSvc(inner);
                        let codec = tonic::codec::ProstCodec::default();
                        let mut grpc = tonic::server::Grpc::new(codec)
                            .apply_compression_config(
                                accept_compression_encodings,
                                send_compression_encodings,
                            )
                            .apply_max_message_size_config(
                                max_decoding_message_size,
                                max_encoding_message_size,
                            );
                        let res = grpc.unary(method, req).await;
                        Ok(res)
                    };
                    Box::pin(fut)
                }
                "/finance.v1.FinanceService/CancelDepositContract" => {
                    #[allow(non_camel_case_types)]
                    struct CancelDepositContractSvc<T: FinanceService>(pub Arc<T>);
                    impl<
                        T: FinanceService,
                    > tonic::server::UnaryService<super::CancelDepositContractRequest>
                    for CancelDepositContractSvc<T> {
                        type Response = super::CancelDepositContractResponse;
                        type Future = BoxFuture<
                            tonic::Response<Self::Response>,
                            tonic::Status,
                        >;
                        fn call(
                            &mut self,
                            request: tonic::Request<super::CancelDepositContractRequest>,
                        ) -> Self::Future {
                            let inner = Arc::clone(&self.0);
                            let fut = async move {
                                <T as FinanceService>::cancel_deposit_contract(
                                        &inner,
                                        request,
                                    )
                                    .await
                            };
                            Box::pin(fut)
                        }
                    }
                    let accept_compression_encodings = self.accept_compression_encodings;
                    let send_compression_encodings = self.send_compression_encodings;
                    let max_decoding_message_size = self.max_decoding_message_size;
                    let max_encoding_message_size = self.max_encoding_message_size;
                    let inner = self.inner.clone();
                    let fut = async move {
                        let method = CancelDepositContractSvc(inner);
                        let codec = tonic::codec::ProstCodec::default();
                        let mut grpc = tonic::server::Grpc::new(codec)
                            .apply_compression_config(
                                accept_compression_encodings,
                                send_compression_encodings,
                            )
                            .apply_max_message_size_config(
                                max_decoding_message_size,
                                max_encoding_message_size,
                            );
                        let res = grpc.unary(method, req).await;
                        Ok(res)
                    };
                    Box::pin(fut)
                }
                "/finance.v1.FinanceService/ListRenewalProposals" => {
                    #[allow(non_camel_case_types)]
                    struct ListRenewalProposalsSvc<T: FinanceService>(pub Arc<T>);
                    impl<
                        T: FinanceService,
                    > tonic::server::UnaryService<super::ListRenewalProposalsRequest>
                    for ListRenewalProposalsSvc<T> {
                        type Response = super::ListRenewalProposalsResponse;
                        type Future = BoxFuture<
                            tonic::Response<Self::Response>,
                            tonic::Status,
                        >;
                        fn call(
                            &mut self,
                            request: tonic::Request<super::ListRenewalProposalsRequest>,
                        ) -> Self::Future {
                            let inner = Arc::clone(&self.0);
                            let fut = async move {
                                <T as FinanceService>::list_renewal_proposals(
                                        &inner,
                                        request,
                                    )
                                    .await
                            };
                            Box::pin(fut)
                        }
                    }
                    let accept_compression_encodings = self.accept_compression_encodings;
                    let send_compression_encodings = self.send_compression_encodings;
                    let max_decoding_message_size = self.max_decoding_message_size;
                    let max_encoding_message_size = self.max_encoding_message_size;
                    let inner = self.inner.clone();
                    let fut = async move {
                        let method = ListRenewalProposalsSvc(inner);
                        let codec = tonic::codec::ProstCodec::default();
                        let mut grpc = tonic::server::Grpc::new(codec)
                            .apply_compression_config(
                                accept_compression_encodings,
                                send_compression_encodings,
                            )
                            .apply_max_message_size_config(
                                max_decoding_message_size,
                                max_encoding_message_size,
                            );
                        let res = grpc.unary(method, req).await;
                        Ok(res)
                    };
                    Box::pin(fut)
                }
                "/finance.v1.FinanceService/DismissRenewalProposal" => {
                    #[allow(non_camel_case_types)]
                    struct DismissRenewalProposalSvc<T: FinanceService>(pub Arc<T>);
                    impl<
                        T: FinanceService,
                    > tonic::server::UnaryService<super::DismissRenewalProposalRequest>
                    for DismissRenewalProposalSvc<T> {
                        type Response = super::DismissRenewalProposalResponse;
                        type Future = BoxFuture<
                            tonic::Response<Self::Response>,
                            tonic::Status,
                        >;
                        fn call(
                            &mut self,
                            request: tonic::Request<super::DismissRenewalProposalRequest>,
                        ) -> Self::Future {
                            let inner = Arc::clone(&self.0);
                            let fut = async move {
                                <T as FinanceService>::dismiss_renewal_proposal(
                                        &inner,
                                        request,
                                    )
                                    .await
                            };
                            Box::pin(fut)
                        }
                    }
                    let accept_compression_encodings = self.accept_compression_encodings;
                    let send_compression_encodings = self.send_compression_encodings;
                    let max_decoding_message_size = self.max_decoding_message_size;
                    let max_encoding_message_size = self.max_encoding_message_size;
                    let inner = self.inner.clone();
                    let fut = async move {
                        let method = DismissRenewalProposalSvc(inner);
                        let codec = tonic::codec::ProstCodec::default();
                        let mut grpc = tonic::server::Grpc::new(codec)
                            .apply_compression_config(
                                accept_compression_encodings,
                                send_compression_encodings,
                            )
                            .apply_max_message_size_config(
                                max_decoding_message_size,
                                max_encoding_message_size,
                            );
                        let res = grpc.unary(method, req).await;
                        Ok(res)
                    };
                    Box::pin(fut)
                }
                _ => {
                    Box::pin(async move {
                        Ok(
                            http::Response::builder()
                                .status(200)
                                .header("grpc-status", tonic::Code::Unimplemented as i32)
                                .header(
                                    http::header::CONTENT_TYPE,
                                    tonic::metadata::GRPC_CONTENT_TYPE,
                                )
                                .body(empty_body())
                                .unwrap(),
                        )
                    })
                }
            }
        }
    }
    impl<T: FinanceService> Clone for FinanceServiceServer<T> {
        fn clone(&self) -> Self {
            let inner = self.inner.clone();
            Self {
                inner,
                accept_compression_encodings: self.accept_compression_encodings,
                send_compression_encodings: self.send_compression_encodings,
                max_decoding_message_size: self.max_decoding_message_size,
                max_encoding_message_size: self.max_encoding_message_size,
            }
        }
    }
    impl<T: FinanceService> tonic::server::NamedService for FinanceServiceServer<T> {
        const NAME: &'static str = "finance.v1.FinanceService";
    }
}
