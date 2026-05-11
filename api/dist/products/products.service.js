"use strict";
var __decorate = (this && this.__decorate) || function (decorators, target, key, desc) {
    var c = arguments.length, r = c < 3 ? target : desc === null ? desc = Object.getOwnPropertyDescriptor(target, key) : desc, d;
    if (typeof Reflect === "object" && typeof Reflect.decorate === "function") r = Reflect.decorate(decorators, target, key, desc);
    else for (var i = decorators.length - 1; i >= 0; i--) if (d = decorators[i]) r = (c < 3 ? d(r) : c > 3 ? d(target, key, r) : d(target, key)) || r;
    return c > 3 && r && Object.defineProperty(target, key, r), r;
};
var __metadata = (this && this.__metadata) || function (k, v) {
    if (typeof Reflect === "object" && typeof Reflect.metadata === "function") return Reflect.metadata(k, v);
};
var __param = (this && this.__param) || function (paramIndex, decorator) {
    return function (target, key) { decorator(target, key, paramIndex); }
};
Object.defineProperty(exports, "__esModule", { value: true });
exports.ProductsService = void 0;
const common_1 = require("@nestjs/common");
const mongoose_1 = require("@nestjs/mongoose");
const mongoose_2 = require("mongoose");
const faker_1 = require("@faker-js/faker");
const product_schema_1 = require("./schemas/product.schema");
let ProductsService = class ProductsService {
    productModel;
    constructor(productModel) {
        this.productModel = productModel;
    }
    async onModuleInit() {
        const count = await this.productModel.countDocuments().exec();
        if (count === 0) {
            await this.seedProducts(1000);
        }
    }
    async seedProducts(count) {
        const now = new Date();
        const localISO = now.toLocaleString('sv-SE', { timeZone: 'America/Sao_Paulo', year: 'numeric', month: '2-digit', day: '2-digit', hour: '2-digit', minute: '2-digit', second: '2-digit', fractionalSecondDigits: 3 }).replace(' ', 'T') + '-03:00';
        const products = Array.from({ length: count }, (_, i) => ({
            id: i + 1,
            enabled: faker_1.faker.datatype.boolean(),
            code: (i + 1).toString().padStart(6, '0'),
            description: faker_1.faker.commerce.productDescription().toUpperCase().substring(0, 120),
            shortDescription: faker_1.faker.commerce.productDescription().toUpperCase().substring(0, 60),
            reference: faker_1.faker.string.alphanumeric(8).toUpperCase().substring(0, 12),
            mainProductCode: faker_1.faker.string.alphanumeric(6).toUpperCase(),
            barCode: faker_1.faker.string.numeric(12),
            factoryCode: faker_1.faker.string.alphanumeric(5).toUpperCase().substring(0, 12),
            brandCode: faker_1.faker.company.name().substring(0, 10).toUpperCase(),
            packaging: faker_1.faker.commerce.productMaterial().toUpperCase().substring(0, 2),
            packagingQuantity: faker_1.faker.number.int({ min: 1, max: 100 }),
            createdAt: localISO,
            updatedAt: localISO,
        }));
        await this.productModel.insertMany(products);
    }
    async findAll() {
        return this.productModel.find().exec();
    }
    async findOne(id) {
        return this.productModel.findOne({ id }).exec();
    }
};
exports.ProductsService = ProductsService;
exports.ProductsService = ProductsService = __decorate([
    (0, common_1.Injectable)(),
    __param(0, (0, mongoose_1.InjectModel)(product_schema_1.Product.name)),
    __metadata("design:paramtypes", [mongoose_2.Model])
], ProductsService);
//# sourceMappingURL=products.service.js.map