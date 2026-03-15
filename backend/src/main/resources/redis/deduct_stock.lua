-- Redis Lua Script: 원자적 재고 차감
-- KEYS[1] = deal:stock:{dealId}    (재고 수량)
-- KEYS[2] = deal:purchased:{dealId} (구매 완료 Set)
-- ARGV[1] = memberId
-- ARGV[2] = 차감 수량
-- Return: 1 = 성공, -1 = 재고 부족, -2 = 중복 구매

local stockKey = KEYS[1]
local purchasedKey = KEYS[2]
local memberId = ARGV[1]
local quantity = tonumber(ARGV[2])

if redis.call('SISMEMBER', purchasedKey, memberId) == 1 then
    return -2
end

local stock = tonumber(redis.call('GET', stockKey) or "0")
if stock < quantity then
    return -1
end

redis.call('DECRBY', stockKey, quantity)
redis.call('SADD', purchasedKey, memberId)
return 1
