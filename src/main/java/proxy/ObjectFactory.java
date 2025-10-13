
package proxy;

import javax.xml.namespace.QName;
import jakarta.xml.bind.JAXBElement;
import jakarta.xml.bind.annotation.XmlElementDecl;
import jakarta.xml.bind.annotation.XmlRegistry;


/**
 * This object contains factory methods for each 
 * Java content interface and Java element interface 
 * generated in the proxy package. 
 * <p>An ObjectFactory allows you to programmatically 
 * construct new instances of the Java representation 
 * for XML content. The Java representation of XML 
 * content can consist of schema derived interfaces 
 * and classes representing the binding of schema 
 * type definitions, element declarations and model 
 * groups.  Factory methods for each of these are 
 * provided in this class.
 * 
 */
@XmlRegistry
public class ObjectFactory {

    private static final QName _GetProduct_QNAME = new QName("http://webservre.example.org/", "getProduct");
    private static final QName _GetProductResponse_QNAME = new QName("http://webservre.example.org/", "getProductResponse");
    private static final QName _PorductList_QNAME = new QName("http://webservre.example.org/", "porductList");
    private static final QName _PorductListResponse_QNAME = new QName("http://webservre.example.org/", "porductListResponse");
    private static final QName _Product_QNAME = new QName("http://webservre.example.org/", "product");
    private static final QName _SellingPrice_QNAME = new QName("http://webservre.example.org/", "sellingPrice");
    private static final QName _SellingPriceResponse_QNAME = new QName("http://webservre.example.org/", "sellingPriceResponse");

    /**
     * Create a new ObjectFactory that can be used to create new instances of schema derived classes for package: proxy
     * 
     */
    public ObjectFactory() {
    }

    /**
     * Create an instance of {@link GetProduct }
     * 
     * @return
     *     the new instance of {@link GetProduct }
     */
    public GetProduct createGetProduct() {
        return new GetProduct();
    }

    /**
     * Create an instance of {@link GetProductResponse }
     * 
     * @return
     *     the new instance of {@link GetProductResponse }
     */
    public GetProductResponse createGetProductResponse() {
        return new GetProductResponse();
    }

    /**
     * Create an instance of {@link PorductList }
     * 
     * @return
     *     the new instance of {@link PorductList }
     */
    public PorductList createPorductList() {
        return new PorductList();
    }

    /**
     * Create an instance of {@link PorductListResponse }
     * 
     * @return
     *     the new instance of {@link PorductListResponse }
     */
    public PorductListResponse createPorductListResponse() {
        return new PorductListResponse();
    }

    /**
     * Create an instance of {@link Porduct }
     * 
     * @return
     *     the new instance of {@link Porduct }
     */
    public Porduct createPorduct() {
        return new Porduct();
    }

    /**
     * Create an instance of {@link SellingPrice }
     * 
     * @return
     *     the new instance of {@link SellingPrice }
     */
    public SellingPrice createSellingPrice() {
        return new SellingPrice();
    }

    /**
     * Create an instance of {@link SellingPriceResponse }
     * 
     * @return
     *     the new instance of {@link SellingPriceResponse }
     */
    public SellingPriceResponse createSellingPriceResponse() {
        return new SellingPriceResponse();
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link GetProduct }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link GetProduct }{@code >}
     */
    @XmlElementDecl(namespace = "http://webservre.example.org/", name = "getProduct")
    public JAXBElement<GetProduct> createGetProduct(GetProduct value) {
        return new JAXBElement<>(_GetProduct_QNAME, GetProduct.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link GetProductResponse }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link GetProductResponse }{@code >}
     */
    @XmlElementDecl(namespace = "http://webservre.example.org/", name = "getProductResponse")
    public JAXBElement<GetProductResponse> createGetProductResponse(GetProductResponse value) {
        return new JAXBElement<>(_GetProductResponse_QNAME, GetProductResponse.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link PorductList }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link PorductList }{@code >}
     */
    @XmlElementDecl(namespace = "http://webservre.example.org/", name = "porductList")
    public JAXBElement<PorductList> createPorductList(PorductList value) {
        return new JAXBElement<>(_PorductList_QNAME, PorductList.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link PorductListResponse }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link PorductListResponse }{@code >}
     */
    @XmlElementDecl(namespace = "http://webservre.example.org/", name = "porductListResponse")
    public JAXBElement<PorductListResponse> createPorductListResponse(PorductListResponse value) {
        return new JAXBElement<>(_PorductListResponse_QNAME, PorductListResponse.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Porduct }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link Porduct }{@code >}
     */
    @XmlElementDecl(namespace = "http://webservre.example.org/", name = "product")
    public JAXBElement<Porduct> createProduct(Porduct value) {
        return new JAXBElement<>(_Product_QNAME, Porduct.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link SellingPrice }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link SellingPrice }{@code >}
     */
    @XmlElementDecl(namespace = "http://webservre.example.org/", name = "sellingPrice")
    public JAXBElement<SellingPrice> createSellingPrice(SellingPrice value) {
        return new JAXBElement<>(_SellingPrice_QNAME, SellingPrice.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link SellingPriceResponse }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link SellingPriceResponse }{@code >}
     */
    @XmlElementDecl(namespace = "http://webservre.example.org/", name = "sellingPriceResponse")
    public JAXBElement<SellingPriceResponse> createSellingPriceResponse(SellingPriceResponse value) {
        return new JAXBElement<>(_SellingPriceResponse_QNAME, SellingPriceResponse.class, null, value);
    }

}
