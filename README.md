# StockAI Screener - AI-Powered Long-Term Investment Advisor

## 🎯 Project Vision
An intelligent stock screening tool that provides **pre-digested investment advice** for long-term investors. Instead of overwhelming users with data, AI analyzes fundamentals, news, and market conditions to deliver simple recommendations: **BUY MORE**, **HOLD**, **PLAN SELLING**, or **AVOID**.

## 📚 What You're Learning in This Project

### 🚀 Modern Development Skills Being Built
- **AI-First Development** - Building applications where AI is core, not an add-on
- **Reactive Programming** - Handling high-concurrency with Spring WebFlux
- **Event-Driven Architecture** - Services that respond to real-world events
- **Cloud-Native Patterns** - Containerization, serverless, and scalable design
- **Full-Stack Integration** - Modern React + Spring Boot patterns

### 🛠️ Technologies & Why We Chose Them

#### Backend Stack
- **Spring Boot 4.0** - Latest enterprise Java framework
- **Spring WebFlux** - Reactive programming for handling many concurrent API calls
  - *Why?* Stock data APIs, AI calls, and user requests happen simultaneously
  - *Learn More:* Reactive Streams, backpressure, non-blocking I/O
- **Spring Cloud Function** - Serverless-ready function deployment
  - *Why?* AI analysis can be expensive - run only when needed
  - *Learn More:* Function-as-a-Service (FaaS) patterns

#### AI Integration (Planned)
- **AWS Bedrock** - Managed AI service for analysis and recommendations
  - *Why?* No need to manage AI infrastructure, focus on business logic
  - *Learn More:* Prompt engineering, AI cost optimization
- **Caching Strategy** - Smart caching to avoid expensive re-analysis
  - *Why?* AI calls cost money - cache results until fundamentals change
  - *Learn More:* Cache invalidation patterns, event-driven updates

#### Data Architecture (Planned)
- **Event-Driven Updates** - Trigger re-analysis only when needed
  - *Why?* Efficient resource usage, real-time responsiveness
  - *Learn More:* Event sourcing, CQRS patterns

### 🎓 Key Concepts You'll Master

#### 1. **AI-Aware System Design**
- When to use AI vs traditional algorithms
- How to structure prompts for consistent results
- Cost-effective AI integration patterns
- Fallback strategies when AI fails

#### 2. **Modern API Design**
- RESTful services with reactive streams
- API versioning and backward compatibility
- Error handling and resilience patterns
- Rate limiting and throttling

#### 3. **Intelligent Caching**
- Cache invalidation based on business events
- Multi-layer caching strategies
- Performance vs freshness trade-offs

#### 4. **Event-Driven Architecture**
- Decoupling services through events
- Handling eventual consistency
- Designing for scalability

## 🏗️ Application Architecture

### Current Structure
```
stockai-screener/
├── src/main/java/com/stockai/screener/
│   ├── controller/     # REST API endpoints
│   ├── service/        # Business logic & AI integration
│   ├── model/          # Data structures
│   └── config/         # Application configuration
├── src/main/resources/
│   ├── static/         # Frontend assets (React build)
│   └── application.yml # Configuration
└── pom.xml            # Dependencies & build config
```

### Planned Features & Learning Opportunities

#### Phase 1: Foundation (Current)
- [ ] **Basic REST API** - Learn Spring WebFlux patterns
- [ ] **Mock AI Service** - Understand service abstraction
- [ ] **Simple Frontend** - React integration with Spring Boot
- [ ] **Docker Setup** - Containerization basics

#### Phase 2: AI Integration
- [ ] **AWS Bedrock Integration** - Real AI service calls
- [ ] **Prompt Engineering** - Crafting effective AI prompts
- [ ] **Caching Layer** - Redis for performance
- [ ] **Event System** - Trigger-based updates

#### Phase 3: Production Ready
- [ ] **CI/CD Pipeline** - GitHub Actions or AWS CodePipeline
- [ ] **Monitoring** - CloudWatch, application metrics
- [ ] **Security** - API authentication, rate limiting
- [ ] **Scalability** - Load balancing, auto-scaling

## 🎯 Business Logic: Investment Recommendation Engine

### Stock Selection Criteria
1. **Blue Chip Stocks** - Always 10 most stable companies (AAPL, MSFT, JNJ, etc.)
2. **Sector Leaders** - Top 3-5 performers per S&P 500 sector
3. **Total Universe** - ~50-60 carefully curated stocks

### AI Analysis Priority (Your Investment Philosophy)
1. **Valuation** (Primary) - P/E, P/B, PEG ratios
2. **Financial Health** (Secondary) - Debt levels, cash flow
3. **Growth Quality** (Tertiary) - Revenue/earnings trends
4. **Dividend Strength** (Bonus) - Yield and consistency

### Recommendation Output
```
AAPL - Apple Inc.
🟢 BUY MORE - Strong dip opportunity
Current: $185 | Target: $220
AI Summary: "Temporary iPhone sales concern overblown. Services growth solid."
```

## 🔄 Update Strategy: Smart Re-Analysis

### Daily Triggers
- Significant price movements (>10% drops/gains)
- Management changes or major announcements
- Sector rotation signals

### Monthly Triggers
- Quarterly earnings releases
- Fundamental data updates
- M&A activity in sector
- Regulatory changes

### Event-Driven Triggers
- Breaking news affecting company/sector
- Analyst upgrades/downgrades
- Competitive threats or opportunities

## 📖 Learning Resources & Next Steps

### Recommended Study Areas
1. **Reactive Programming**
   - Spring WebFlux documentation
   - "Reactive Spring" by Josh Long
   - Project Reactor concepts

2. **AI Integration Patterns**
   - AWS Bedrock documentation
   - Prompt engineering best practices
   - AI cost optimization strategies

3. **Modern Java Development**
   - Java 17+ features
   - Spring Boot 3.x/4.x patterns
   - Microservices architecture

4. **Cloud-Native Development**
   - Docker containerization
   - AWS services integration
   - CI/CD pipeline design

### Skills This Project Develops
- **System Thinking** - Breaking complex problems into manageable services
- **AI Integration** - Practical experience with LLM APIs and prompt engineering
- **Modern DevOps** - Container deployment, cloud services, automation
- **Full-Stack Development** - End-to-end application development
- **Financial Domain Knowledge** - Understanding investment fundamentals

## 🚀 Getting Started
1. Ensure Java 17+ is installed
2. Run `mvn spring-boot:run` to start the application
3. Access the application at `http://localhost:8080`

---

*This README will be updated as we add new features and technologies. Each addition will include explanations of what you're learning and why it matters for modern development.*