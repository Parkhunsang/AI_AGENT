package com.aiautomation.demo.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.aiautomation.demo.dto.AgentStep;
import com.aiautomation.demo.dto.GenerateRequest;
import com.aiautomation.demo.dto.GenerateResponse;
import com.aiautomation.demo.dto.GeneratedFile;

@Service
public class MockGenerationService {

    public GenerateResponse generateMock(GenerateRequest request) {
        List<AgentStep> steps = List.of(
                new AgentStep(
                        "\uC694\uAD6C\uC0AC\uD56D \uBD84\uC11D",
                        "\uC785\uB825\uB41C \uC694\uAD6C\uC0AC\uD56D\uC744 \uBD84\uC11D\uD558\uACE0 " + request.getFramework()
                                + " \uAE30\uBC18 \uC0DD\uC131 \uD750\uB984\uC744 \uC900\uBE44\uD588\uC2B5\uB2C8\uB2E4."
                ),
                new AgentStep(
                        "UI \uAD6C\uC870 \uC124\uACC4",
                        "\uB9AC\uC2A4\uD2B8 \uCEE8\uD14C\uC774\uB108\uC640 \uC7AC\uC0AC\uC6A9 \uAC00\uB2A5\uD55C \uCE74\uB4DC \uC544\uC774\uD15C \uAD6C\uC870\uB97C \uC120\uD0DD\uD588\uC2B5\uB2C8\uB2E4."
                ),
                new AgentStep(
                        "\uCEF4\uD3EC\uB10C\uD2B8 \uBD84\uB9AC",
                        "ProductCard\uC640 ProductCardList\uB85C \uC5ED\uD560\uC744 \uBD84\uB9AC\uD588\uC2B5\uB2C8\uB2E4."
                ),
                new AgentStep(
                        "\uCF54\uB4DC \uC0DD\uC131",
                        "\uC694\uCCAD\uD55C " + request.getStyling()
                                + " \uC2A4\uD0C0\uC77C \uBC29\uC2DD\uC744 \uBC18\uC601\uD574 JSX \uCF54\uB4DC\uB97C \uC0DD\uC131\uD588\uC2B5\uB2C8\uB2E4."
                ),
                new AgentStep(
                        "\uCF54\uB4DC \uC815\uB9AC",
                        "prop \uC774\uB984\uACFC \uC0D8\uD50C \uB370\uC774\uD130\uB97C \uC815\uB9AC\uD574 \uBC14\uB85C \uD14C\uC2A4\uD2B8\uD560 \uC218 \uC788\uB3C4\uB85D \uB9C8\uBB34\uB9AC\uD588\uC2B5\uB2C8\uB2E4."
                )
        );

        String componentCode;
        List<GeneratedFile> files;

        if ("css".equalsIgnoreCase(request.getStyling())) {
            componentCode = """
                    import "./ProductCardList.css";

                    const items = [
                      { id: 1, image: "https://via.placeholder.com/320x200", title: "Minimal Chair", price: "$120" },
                      { id: 2, image: "https://via.placeholder.com/320x200", title: "Wood Lamp", price: "$89" },
                      { id: 3, image: "https://via.placeholder.com/320x200", title: "Side Table", price: "$149" },
                    ];

                    function ProductCard({ image, title, price }) {
                      return (
                        <article className="product-card">
                          <img className="product-card__image" src={image} alt={title} />
                          <div className="product-card__body">
                            <h2>{title}</h2>
                            <p>{price}</p>
                          </div>
                        </article>
                      );
                    }

                    export default function ProductCardList() {
                      return (
                        <section className="product-grid">
                          {items.map((item) => (
                            <ProductCard key={item.id} {...item} />
                          ))}
                        </section>
                      );
                    }
                    """;

            String cssCode = """
                    .product-grid {
                      display: grid;
                      gap: 24px;
                      grid-template-columns: repeat(auto-fit, minmax(220px, 1fr));
                    }

                    .product-card {
                      overflow: hidden;
                      border: 1px solid #e7e5e4;
                      border-radius: 24px;
                      background: #ffffff;
                      box-shadow: 0 10px 30px rgba(0, 0, 0, 0.08);
                    }

                    .product-card__image {
                      width: 100%;
                      height: 192px;
                      object-fit: cover;
                    }

                    .product-card__body {
                      padding: 16px;
                    }

                    .product-card__body h2 {
                      margin: 0;
                      font-size: 1.125rem;
                      color: #1c1917;
                    }

                    .product-card__body p {
                      margin: 8px 0 0;
                      color: #57534e;
                    }
                    """;

            files = List.of(
                    new GeneratedFile("ProductCardList.jsx", componentCode, "jsx"),
                    new GeneratedFile("ProductCardList.css", cssCode, "css")
            );
        } else {
            componentCode = """
                    const items = [
                      { id: 1, image: "https://via.placeholder.com/320x200", title: "Minimal Chair", price: "$120" },
                      { id: 2, image: "https://via.placeholder.com/320x200", title: "Wood Lamp", price: "$89" },
                      { id: 3, image: "https://via.placeholder.com/320x200", title: "Side Table", price: "$149" },
                    ];

                    function ProductCard({ image, title, price }) {
                      return (
                        <article className="overflow-hidden rounded-2xl border border-slate-200 bg-white shadow-sm">
                          <img className="h-48 w-full object-cover" src={image} alt={title} />
                          <div className="space-y-2 p-4">
                            <h2 className="text-lg font-semibold text-slate-900">{title}</h2>
                            <p className="text-sm text-slate-600">{price}</p>
                          </div>
                        </article>
                      );
                    }

                    export default function ProductCardList() {
                      return (
                        <section className="grid gap-6 md:grid-cols-3">
                          {items.map((item) => (
                            <ProductCard key={item.id} {...item} />
                          ))}
                        </section>
                      );
                    }
                    """;

            files = List.of(new GeneratedFile("ProductCardList.jsx", componentCode, "jsx"));
        }

        GenerateResponse response = new GenerateResponse();
        response.setSummary(
                "\uBC18\uBCF5\uB418\uB294 UI \uC694\uCCAD\uC744 \uC7AC\uC0AC\uC6A9 \uAC00\uB2A5\uD55C \uCEF4\uD3EC\uB10C\uD2B8\uB85C \uBC14\uAFD4\uC8FC\uB294 MVP \uACB0\uACFC\uC785\uB2C8\uB2E4."
        );
        response.setSteps(steps);
        response.setComponentName("ProductCardList");
        response.setCode(componentCode);
        response.setFiles(files);
        response.setMock(true);
        response.setNotice("\uD604\uC7AC\uB294 mock \uC751\uB2F5\uC744 \uD45C\uC2DC \uC911\uC785\uB2C8\uB2E4.");
        return response;
    }
}
